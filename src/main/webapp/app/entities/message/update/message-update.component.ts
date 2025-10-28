import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { MessageService } from '../service/message.service';
import { IMessage } from '../message.model';
import { MessageFormGroup, MessageFormService } from './message-form.service';

@Component({
  selector: 'jhi-message-update',
  templateUrl: './message-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class MessageUpdateComponent implements OnInit {
  isSaving = false;
  message: IMessage | null = null;

  auditInfosCollection: IAuditInfo[] = [];
  discrimsSharedCollection: IDiscrim[] = [];

  protected messageService = inject(MessageService);
  protected messageFormService = inject(MessageFormService);
  protected auditInfoService = inject(AuditInfoService);
  protected discrimService = inject(DiscrimService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MessageFormGroup = this.messageFormService.createMessageFormGroup();

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ message }) => {
      this.message = message;
      if (message) {
        this.updateForm(message);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const message = this.messageFormService.getMessage(this.editForm);
    if (message.id !== null) {
      this.subscribeToSaveResponse(this.messageService.update(message));
    } else {
      this.subscribeToSaveResponse(this.messageService.create(message));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IMessage>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(message: IMessage): void {
    this.message = message;
    this.messageFormService.resetForm(this.editForm, message);

    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      message.auditInfo,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      message.discrim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.auditInfoService
      .query({ filter: 'message-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.message?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.message?.discrim)))
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));
  }
}
