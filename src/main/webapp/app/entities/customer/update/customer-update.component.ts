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
import { IConversation } from 'app/entities/conversation/conversation.model';
import { ConversationService } from 'app/entities/conversation/service/conversation.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IProductItem } from 'app/entities/product-item/product-item.model';
import { ProductItemService } from 'app/entities/product-item/service/product-item.service';
import { Designation } from 'app/entities/enumerations/designation.model';
import { PreffredContactType } from 'app/entities/enumerations/preffred-contact-type.model';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';
import { CURRENCY } from 'app/entities/enumerations/currency.model';
import { CustomerService } from '../service/customer.service';
import { ICustomer } from '../customer.model';
import { CustomerFormGroup, CustomerFormService } from './customer-form.service';

@Component({
  selector: 'jhi-customer-update',
  templateUrl: './customer-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class CustomerUpdateComponent implements OnInit {
  isSaving = false;
  customer: ICustomer | null = null;
  designationValues = Object.keys(Designation);
  preffredContactTypeValues = Object.keys(PreffredContactType);
  countryEnumValues = Object.keys(CountryEnum);
  toggleStatusValues = Object.keys(ToggleStatus);
  cURRENCYValues = Object.keys(CURRENCY);

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  addressListsCollection: IAddressList[] = [];
  contactListsCollection: IContactList[] = [];
  conversationsCollection: IConversation[] = [];
  filesCollection: IFileEnvelope[] = [];
  discrimsSharedCollection: IDiscrim[] = [];
  productItemsSharedCollection: IProductItem[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected customerService = inject(CustomerService);
  protected customerFormService = inject(CustomerFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected addressListService = inject(AddressListService);
  protected contactListService = inject(ContactListService);
  protected conversationService = inject(ConversationService);
  protected fileEnvelopeService = inject(FileEnvelopeService);
  protected discrimService = inject(DiscrimService);
  protected productItemService = inject(ProductItemService);
  protected elementRef = inject(ElementRef);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CustomerFormGroup = this.customerFormService.createCustomerFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareAddressList = (o1: IAddressList | null, o2: IAddressList | null): boolean => this.addressListService.compareAddressList(o1, o2);

  compareContactList = (o1: IContactList | null, o2: IContactList | null): boolean => this.contactListService.compareContactList(o1, o2);

  compareConversation = (o1: IConversation | null, o2: IConversation | null): boolean =>
    this.conversationService.compareConversation(o1, o2);

  compareFileEnvelope = (o1: IFileEnvelope | null, o2: IFileEnvelope | null): boolean =>
    this.fileEnvelopeService.compareFileEnvelope(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  compareProductItem = (o1: IProductItem | null, o2: IProductItem | null): boolean => this.productItemService.compareProductItem(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ customer }) => {
      this.customer = customer;
      if (customer) {
        this.updateForm(customer);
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
    const customer = this.customerFormService.getCustomer(this.editForm);
    if (customer.id !== null) {
      this.subscribeToSaveResponse(this.customerService.update(customer));
    } else {
      this.subscribeToSaveResponse(this.customerService.create(customer));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ICustomer>>): void {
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

  protected updateForm(customer: ICustomer): void {
    this.customer = customer;
    this.customerFormService.resetForm(this.editForm, customer);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      customer.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      customer.auditInfo,
    );
    this.addressListsCollection = this.addressListService.addAddressListToCollectionIfMissing<IAddressList>(
      this.addressListsCollection,
      customer.addressList,
    );
    this.contactListsCollection = this.contactListService.addContactListToCollectionIfMissing<IContactList>(
      this.contactListsCollection,
      customer.contactList,
    );
    this.conversationsCollection = this.conversationService.addConversationToCollectionIfMissing<IConversation>(
      this.conversationsCollection,
      customer.conversation,
    );
    this.filesCollection = this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(
      this.filesCollection,
      customer.files,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      customer.discrim,
    );
    this.productItemsSharedCollection = this.productItemService.addProductItemToCollectionIfMissing<IProductItem>(
      this.productItemsSharedCollection,
      ...(customer.charges ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'customer-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.customer?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'customer-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.customer?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.addressListService
      .query({ filter: 'customer-is-null' })
      .pipe(map((res: HttpResponse<IAddressList[]>) => res.body ?? []))
      .pipe(
        map((addressLists: IAddressList[]) =>
          this.addressListService.addAddressListToCollectionIfMissing<IAddressList>(addressLists, this.customer?.addressList),
        ),
      )
      .subscribe((addressLists: IAddressList[]) => (this.addressListsCollection = addressLists));

    this.contactListService
      .query({ filter: 'customer-is-null' })
      .pipe(map((res: HttpResponse<IContactList[]>) => res.body ?? []))
      .pipe(
        map((contactLists: IContactList[]) =>
          this.contactListService.addContactListToCollectionIfMissing<IContactList>(contactLists, this.customer?.contactList),
        ),
      )
      .subscribe((contactLists: IContactList[]) => (this.contactListsCollection = contactLists));

    this.conversationService
      .query({ filter: 'customer-is-null' })
      .pipe(map((res: HttpResponse<IConversation[]>) => res.body ?? []))
      .pipe(
        map((conversations: IConversation[]) =>
          this.conversationService.addConversationToCollectionIfMissing<IConversation>(conversations, this.customer?.conversation),
        ),
      )
      .subscribe((conversations: IConversation[]) => (this.conversationsCollection = conversations));

    this.fileEnvelopeService
      .query({ filter: 'customer-is-null' })
      .pipe(map((res: HttpResponse<IFileEnvelope[]>) => res.body ?? []))
      .pipe(
        map((fileEnvelopes: IFileEnvelope[]) =>
          this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(fileEnvelopes, this.customer?.files),
        ),
      )
      .subscribe((fileEnvelopes: IFileEnvelope[]) => (this.filesCollection = fileEnvelopes));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.customer?.discrim)))
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));

    this.productItemService
      .query()
      .pipe(map((res: HttpResponse<IProductItem[]>) => res.body ?? []))
      .pipe(
        map((productItems: IProductItem[]) =>
          this.productItemService.addProductItemToCollectionIfMissing<IProductItem>(productItems, ...(this.customer?.charges ?? [])),
        ),
      )
      .subscribe((productItems: IProductItem[]) => (this.productItemsSharedCollection = productItems));
  }
}
