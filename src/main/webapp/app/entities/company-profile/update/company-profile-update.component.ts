import { Component, ElementRef, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AlertError } from 'app/shared/alert/alert-error.model';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';
import { CURRENCY } from 'app/entities/enumerations/currency.model';
import { CompanyProfileService } from '../service/company-profile.service';
import { ICompanyProfile } from '../company-profile.model';
import { CompanyProfileFormGroup, CompanyProfileFormService } from './company-profile-form.service';

@Component({
  selector: 'jhi-company-profile-update',
  templateUrl: './company-profile-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class CompanyProfileUpdateComponent implements OnInit {
  isSaving = false;
  companyProfile: ICompanyProfile | null = null;
  countryEnumValues = Object.keys(CountryEnum);
  toggleStatusValues = Object.keys(ToggleStatus);
  cURRENCYValues = Object.keys(CURRENCY);

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  discrimsSharedCollection: IDiscrim[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected companyProfileService = inject(CompanyProfileService);
  protected companyProfileFormService = inject(CompanyProfileFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected discrimService = inject(DiscrimService);
  protected elementRef = inject(ElementRef);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CompanyProfileFormGroup = this.companyProfileFormService.createCompanyProfileFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ companyProfile }) => {
      this.companyProfile = companyProfile;
      if (companyProfile) {
        this.updateForm(companyProfile);
      }

      this.loadRelationshipsOptions();
    });
  }

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  setFileData(event: Event, field: string, isImage: boolean): void {
    this.dataUtils.loadFileToForm(event, this.editForm, field, isImage).subscribe({
      error: (err: FileLoadError) =>
        this.eventManager.broadcast(new EventWithContent<AlertError>('jiotmsApp.error', { ...err, key: `error.file.${err.key}` })),
    });
  }

  clearInputImage(field: string, fieldContentType: string, idInput: string): void {
    this.editForm.patchValue({
      [field]: null,
      [fieldContentType]: null,
    });
    if (idInput && this.elementRef.nativeElement.querySelector(`#${idInput}`)) {
      this.elementRef.nativeElement.querySelector(`#${idInput}`).value = null;
    }
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const companyProfile = this.companyProfileFormService.getCompanyProfile(this.editForm);
    if (companyProfile.id !== null) {
      this.subscribeToSaveResponse(this.companyProfileService.update(companyProfile));
    } else {
      this.subscribeToSaveResponse(this.companyProfileService.create(companyProfile));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ICompanyProfile>>): void {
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

  protected updateForm(companyProfile: ICompanyProfile): void {
    this.companyProfile = companyProfile;
    this.companyProfileFormService.resetForm(this.editForm, companyProfile);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      companyProfile.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      companyProfile.auditInfo,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      companyProfile.discrim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'companyprofile-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.companyProfile?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'companyprofile-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.companyProfile?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(
        map((discrims: IDiscrim[]) =>
          this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.companyProfile?.discrim),
        ),
      )
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));
  }
}
