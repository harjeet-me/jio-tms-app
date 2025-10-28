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
import { DynamicDataService } from '../service/dynamic-data.service';
import { IDynamicData } from '../dynamic-data.model';
import { DynamicDataFormGroup, DynamicDataFormService } from './dynamic-data-form.service';

@Component({
  selector: 'jhi-dynamic-data-update',
  templateUrl: './dynamic-data-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DynamicDataUpdateComponent implements OnInit {
  isSaving = false;
  dynamicData: IDynamicData | null = null;

  auditInfosCollection: IAuditInfo[] = [];
  discrimsSharedCollection: IDiscrim[] = [];

  protected dynamicDataService = inject(DynamicDataService);
  protected dynamicDataFormService = inject(DynamicDataFormService);
  protected auditInfoService = inject(AuditInfoService);
  protected discrimService = inject(DiscrimService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DynamicDataFormGroup = this.dynamicDataFormService.createDynamicDataFormGroup();

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ dynamicData }) => {
      this.dynamicData = dynamicData;
      if (dynamicData) {
        this.updateForm(dynamicData);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const dynamicData = this.dynamicDataFormService.getDynamicData(this.editForm);
    if (dynamicData.id !== null) {
      this.subscribeToSaveResponse(this.dynamicDataService.update(dynamicData));
    } else {
      this.subscribeToSaveResponse(this.dynamicDataService.create(dynamicData));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDynamicData>>): void {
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

  protected updateForm(dynamicData: IDynamicData): void {
    this.dynamicData = dynamicData;
    this.dynamicDataFormService.resetForm(this.editForm, dynamicData);

    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      dynamicData.auditInfo,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      dynamicData.discrim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.auditInfoService
      .query({ filter: 'dynamicdata-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.dynamicData?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(
        map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.dynamicData?.discrim)),
      )
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));
  }
}
