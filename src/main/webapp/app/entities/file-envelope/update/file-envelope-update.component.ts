import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { FileEnvelopeService } from '../service/file-envelope.service';
import { IFileEnvelope } from '../file-envelope.model';
import { FileEnvelopeFormGroup, FileEnvelopeFormService } from './file-envelope-form.service';

@Component({
  selector: 'jhi-file-envelope-update',
  templateUrl: './file-envelope-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class FileEnvelopeUpdateComponent implements OnInit {
  isSaving = false;
  fileEnvelope: IFileEnvelope | null = null;

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  fileEnvelopesSharedCollection: IFileEnvelope[] = [];
  discrimsSharedCollection: IDiscrim[] = [];

  protected fileEnvelopeService = inject(FileEnvelopeService);
  protected fileEnvelopeFormService = inject(FileEnvelopeFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected discrimService = inject(DiscrimService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: FileEnvelopeFormGroup = this.fileEnvelopeFormService.createFileEnvelopeFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareFileEnvelope = (o1: IFileEnvelope | null, o2: IFileEnvelope | null): boolean =>
    this.fileEnvelopeService.compareFileEnvelope(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ fileEnvelope }) => {
      this.fileEnvelope = fileEnvelope;
      if (fileEnvelope) {
        this.updateForm(fileEnvelope);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const fileEnvelope = this.fileEnvelopeFormService.getFileEnvelope(this.editForm);
    if (fileEnvelope.id !== null) {
      this.subscribeToSaveResponse(this.fileEnvelopeService.update(fileEnvelope));
    } else {
      this.subscribeToSaveResponse(this.fileEnvelopeService.create(fileEnvelope));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IFileEnvelope>>): void {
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

  protected updateForm(fileEnvelope: IFileEnvelope): void {
    this.fileEnvelope = fileEnvelope;
    this.fileEnvelopeFormService.resetForm(this.editForm, fileEnvelope);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      fileEnvelope.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      fileEnvelope.auditInfo,
    );
    this.fileEnvelopesSharedCollection = this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(
      this.fileEnvelopesSharedCollection,
      fileEnvelope.owner,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      fileEnvelope.discrim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'fileenvelope-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.fileEnvelope?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'fileenvelope-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.fileEnvelope?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.fileEnvelopeService
      .query()
      .pipe(map((res: HttpResponse<IFileEnvelope[]>) => res.body ?? []))
      .pipe(
        map((fileEnvelopes: IFileEnvelope[]) =>
          this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(fileEnvelopes, this.fileEnvelope?.owner),
        ),
      )
      .subscribe((fileEnvelopes: IFileEnvelope[]) => (this.fileEnvelopesSharedCollection = fileEnvelopes));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(
        map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.fileEnvelope?.discrim)),
      )
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));
  }
}
