import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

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
import { ICustomer } from '../customer.model';
import { CustomerService } from '../service/customer.service';
import { CustomerFormService } from './customer-form.service';

import { CustomerUpdateComponent } from './customer-update.component';

describe('Customer Management Update Component', () => {
  let comp: CustomerUpdateComponent;
  let fixture: ComponentFixture<CustomerUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let customerFormService: CustomerFormService;
  let customerService: CustomerService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let addressListService: AddressListService;
  let contactListService: ContactListService;
  let conversationService: ConversationService;
  let fileEnvelopeService: FileEnvelopeService;
  let discrimService: DiscrimService;
  let productItemService: ProductItemService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [CustomerUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(CustomerUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(CustomerUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    customerFormService = TestBed.inject(CustomerFormService);
    customerService = TestBed.inject(CustomerService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    addressListService = TestBed.inject(AddressListService);
    contactListService = TestBed.inject(ContactListService);
    conversationService = TestBed.inject(ConversationService);
    fileEnvelopeService = TestBed.inject(FileEnvelopeService);
    discrimService = TestBed.inject(DiscrimService);
    productItemService = TestBed.inject(ProductItemService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const dynamicData: IDynamicData = { id: 18156 };
      customer.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const auditInfo: IAuditInfo = { id: 28074 };
      customer.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call addressList query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const addressList: IAddressList = { id: 8123 };
      customer.addressList = addressList;

      const addressListCollection: IAddressList[] = [{ id: 8123 }];
      jest.spyOn(addressListService, 'query').mockReturnValue(of(new HttpResponse({ body: addressListCollection })));
      const expectedCollection: IAddressList[] = [addressList, ...addressListCollection];
      jest.spyOn(addressListService, 'addAddressListToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(addressListService.query).toHaveBeenCalled();
      expect(addressListService.addAddressListToCollectionIfMissing).toHaveBeenCalledWith(addressListCollection, addressList);
      expect(comp.addressListsCollection).toEqual(expectedCollection);
    });

    it('should call contactList query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const contactList: IContactList = { id: 20225 };
      customer.contactList = contactList;

      const contactListCollection: IContactList[] = [{ id: 20225 }];
      jest.spyOn(contactListService, 'query').mockReturnValue(of(new HttpResponse({ body: contactListCollection })));
      const expectedCollection: IContactList[] = [contactList, ...contactListCollection];
      jest.spyOn(contactListService, 'addContactListToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(contactListService.query).toHaveBeenCalled();
      expect(contactListService.addContactListToCollectionIfMissing).toHaveBeenCalledWith(contactListCollection, contactList);
      expect(comp.contactListsCollection).toEqual(expectedCollection);
    });

    it('should call conversation query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const conversation: IConversation = { id: 5450 };
      customer.conversation = conversation;

      const conversationCollection: IConversation[] = [{ id: 5450 }];
      jest.spyOn(conversationService, 'query').mockReturnValue(of(new HttpResponse({ body: conversationCollection })));
      const expectedCollection: IConversation[] = [conversation, ...conversationCollection];
      jest.spyOn(conversationService, 'addConversationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(conversationService.query).toHaveBeenCalled();
      expect(conversationService.addConversationToCollectionIfMissing).toHaveBeenCalledWith(conversationCollection, conversation);
      expect(comp.conversationsCollection).toEqual(expectedCollection);
    });

    it('should call files query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const files: IFileEnvelope = { id: 25044 };
      customer.files = files;

      const filesCollection: IFileEnvelope[] = [{ id: 25044 }];
      jest.spyOn(fileEnvelopeService, 'query').mockReturnValue(of(new HttpResponse({ body: filesCollection })));
      const expectedCollection: IFileEnvelope[] = [files, ...filesCollection];
      jest.spyOn(fileEnvelopeService, 'addFileEnvelopeToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(fileEnvelopeService.query).toHaveBeenCalled();
      expect(fileEnvelopeService.addFileEnvelopeToCollectionIfMissing).toHaveBeenCalledWith(filesCollection, files);
      expect(comp.filesCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const discrim: IDiscrim = { id: 683 };
      customer.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call ProductItem query and add missing value', () => {
      const customer: ICustomer = { id: 21032 };
      const charges: IProductItem[] = [{ id: 4452 }];
      customer.charges = charges;

      const productItemCollection: IProductItem[] = [{ id: 4452 }];
      jest.spyOn(productItemService, 'query').mockReturnValue(of(new HttpResponse({ body: productItemCollection })));
      const additionalProductItems = [...charges];
      const expectedCollection: IProductItem[] = [...additionalProductItems, ...productItemCollection];
      jest.spyOn(productItemService, 'addProductItemToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(productItemService.query).toHaveBeenCalled();
      expect(productItemService.addProductItemToCollectionIfMissing).toHaveBeenCalledWith(
        productItemCollection,
        ...additionalProductItems.map(expect.objectContaining),
      );
      expect(comp.productItemsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const customer: ICustomer = { id: 21032 };
      const dynamicData: IDynamicData = { id: 18156 };
      customer.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      customer.auditInfo = auditInfo;
      const addressList: IAddressList = { id: 8123 };
      customer.addressList = addressList;
      const contactList: IContactList = { id: 20225 };
      customer.contactList = contactList;
      const conversation: IConversation = { id: 5450 };
      customer.conversation = conversation;
      const files: IFileEnvelope = { id: 25044 };
      customer.files = files;
      const discrim: IDiscrim = { id: 683 };
      customer.discrim = discrim;
      const charge: IProductItem = { id: 4452 };
      customer.charges = [charge];

      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.addressListsCollection).toContainEqual(addressList);
      expect(comp.contactListsCollection).toContainEqual(contactList);
      expect(comp.conversationsCollection).toContainEqual(conversation);
      expect(comp.filesCollection).toContainEqual(files);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.productItemsSharedCollection).toContainEqual(charge);
      expect(comp.customer).toEqual(customer);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICustomer>>();
      const customer = { id: 26915 };
      jest.spyOn(customerFormService, 'getCustomer').mockReturnValue(customer);
      jest.spyOn(customerService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: customer }));
      saveSubject.complete();

      // THEN
      expect(customerFormService.getCustomer).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(customerService.update).toHaveBeenCalledWith(expect.objectContaining(customer));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICustomer>>();
      const customer = { id: 26915 };
      jest.spyOn(customerFormService, 'getCustomer').mockReturnValue({ id: null });
      jest.spyOn(customerService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ customer: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: customer }));
      saveSubject.complete();

      // THEN
      expect(customerFormService.getCustomer).toHaveBeenCalled();
      expect(customerService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICustomer>>();
      const customer = { id: 26915 };
      jest.spyOn(customerService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ customer });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(customerService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareDynamicData', () => {
      it('should forward to dynamicDataService', () => {
        const entity = { id: 18156 };
        const entity2 = { id: 11390 };
        jest.spyOn(dynamicDataService, 'compareDynamicData');
        comp.compareDynamicData(entity, entity2);
        expect(dynamicDataService.compareDynamicData).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAuditInfo', () => {
      it('should forward to auditInfoService', () => {
        const entity = { id: 28074 };
        const entity2 = { id: 6043 };
        jest.spyOn(auditInfoService, 'compareAuditInfo');
        comp.compareAuditInfo(entity, entity2);
        expect(auditInfoService.compareAuditInfo).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAddressList', () => {
      it('should forward to addressListService', () => {
        const entity = { id: 8123 };
        const entity2 = { id: 17277 };
        jest.spyOn(addressListService, 'compareAddressList');
        comp.compareAddressList(entity, entity2);
        expect(addressListService.compareAddressList).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareContactList', () => {
      it('should forward to contactListService', () => {
        const entity = { id: 20225 };
        const entity2 = { id: 16708 };
        jest.spyOn(contactListService, 'compareContactList');
        comp.compareContactList(entity, entity2);
        expect(contactListService.compareContactList).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareConversation', () => {
      it('should forward to conversationService', () => {
        const entity = { id: 5450 };
        const entity2 = { id: 10029 };
        jest.spyOn(conversationService, 'compareConversation');
        comp.compareConversation(entity, entity2);
        expect(conversationService.compareConversation).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareFileEnvelope', () => {
      it('should forward to fileEnvelopeService', () => {
        const entity = { id: 25044 };
        const entity2 = { id: 15320 };
        jest.spyOn(fileEnvelopeService, 'compareFileEnvelope');
        comp.compareFileEnvelope(entity, entity2);
        expect(fileEnvelopeService.compareFileEnvelope).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareDiscrim', () => {
      it('should forward to discrimService', () => {
        const entity = { id: 683 };
        const entity2 = { id: 32388 };
        jest.spyOn(discrimService, 'compareDiscrim');
        comp.compareDiscrim(entity, entity2);
        expect(discrimService.compareDiscrim).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareProductItem', () => {
      it('should forward to productItemService', () => {
        const entity = { id: 4452 };
        const entity2 = { id: 28752 };
        jest.spyOn(productItemService, 'compareProductItem');
        comp.compareProductItem(entity, entity2);
        expect(productItemService.compareProductItem).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
