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
import { IAddressList } from 'app/entities/address-list/address-list.model';
import { AddressListService } from 'app/entities/address-list/service/address-list.service';
import { IContactList } from 'app/entities/contact-list/contact-list.model';
import { ContactListService } from 'app/entities/contact-list/service/contact-list.service';
import { IInsurance } from 'app/entities/insurance/insurance.model';
import { InsuranceService } from 'app/entities/insurance/service/insurance.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { Designation } from 'app/entities/enumerations/designation.model';
import { PreffredContactType } from 'app/entities/enumerations/preffred-contact-type.model';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';
import { CURRENCY } from 'app/entities/enumerations/currency.model';
import { CarrierService } from '../service/carrier.service';
import { ICarrier } from '../carrier.model';
import { CarrierFormGroup, CarrierFormService } from './carrier-form.service';

@Component({
  selector: 'jhi-carrier-update',
  templateUrl: './carrier-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class CarrierUpdateComponent implements OnInit {
  isSaving = false;
  carrier: ICarrier | null = null;
  designationValues = Object.keys(Designation);
  preffredContactTypeValues = Object.keys(PreffredContactType);
  countryEnumValues = Object.keys(CountryEnum);
  toggleStatusValues = Object.keys(ToggleStatus);
  cURRENCYValues = Object.keys(CURRENCY);

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  addressListsCollection: IAddressList[] = [];
  contactListsCollection: IContactList[] = [];
  operInsurancesCollection: IInsurance[] = [];
  discrimsSharedCollection: IDiscrim[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected carrierService = inject(CarrierService);
  protected carrierFormService = inject(CarrierFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected addressListService = inject(AddressListService);
  protected contactListService = inject(ContactListService);
  protected insuranceService = inject(InsuranceService);
  protected discrimService = inject(DiscrimService);
  protected elementRef = inject(ElementRef);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CarrierFormGroup = this.carrierFormService.createCarrierFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareAddressList = (o1: IAddressList | null, o2: IAddressList | null): boolean => this.addressListService.compareAddressList(o1, o2);

  compareContactList = (o1: IContactList | null, o2: IContactList | null): boolean => this.contactListService.compareContactList(o1, o2);

  compareInsurance = (o1: IInsurance | null, o2: IInsurance | null): boolean => this.insuranceService.compareInsurance(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ carrier }) => {
      this.carrier = carrier;
      if (carrier) {
        this.updateForm(carrier);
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
    const carrier = this.carrierFormService.getCarrier(this.editForm);
    if (carrier.id !== null) {
      this.subscribeToSaveResponse(this.carrierService.update(carrier));
    } else {
      this.subscribeToSaveResponse(this.carrierService.create(carrier));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ICarrier>>): void {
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

  protected updateForm(carrier: ICarrier): void {
    this.carrier = carrier;
    this.carrierFormService.resetForm(this.editForm, carrier);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      carrier.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      carrier.auditInfo,
    );
    this.addressListsCollection = this.addressListService.addAddressListToCollectionIfMissing<IAddressList>(
      this.addressListsCollection,
      carrier.addressList,
    );
    this.contactListsCollection = this.contactListService.addContactListToCollectionIfMissing<IContactList>(
      this.contactListsCollection,
      carrier.contactList,
    );
    this.operInsurancesCollection = this.insuranceService.addInsuranceToCollectionIfMissing<IInsurance>(
      this.operInsurancesCollection,
      carrier.operInsurance,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      carrier.discrim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'carrier-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.carrier?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'carrier-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.carrier?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.addressListService
      .query({ filter: 'carrier-is-null' })
      .pipe(map((res: HttpResponse<IAddressList[]>) => res.body ?? []))
      .pipe(
        map((addressLists: IAddressList[]) =>
          this.addressListService.addAddressListToCollectionIfMissing<IAddressList>(addressLists, this.carrier?.addressList),
        ),
      )
      .subscribe((addressLists: IAddressList[]) => (this.addressListsCollection = addressLists));

    this.contactListService
      .query({ filter: 'carrier-is-null' })
      .pipe(map((res: HttpResponse<IContactList[]>) => res.body ?? []))
      .pipe(
        map((contactLists: IContactList[]) =>
          this.contactListService.addContactListToCollectionIfMissing<IContactList>(contactLists, this.carrier?.contactList),
        ),
      )
      .subscribe((contactLists: IContactList[]) => (this.contactListsCollection = contactLists));

    this.insuranceService
      .query({ filter: 'carrier-is-null' })
      .pipe(map((res: HttpResponse<IInsurance[]>) => res.body ?? []))
      .pipe(
        map((insurances: IInsurance[]) =>
          this.insuranceService.addInsuranceToCollectionIfMissing<IInsurance>(insurances, this.carrier?.operInsurance),
        ),
      )
      .subscribe((insurances: IInsurance[]) => (this.operInsurancesCollection = insurances));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.carrier?.discrim)))
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));
  }
}
