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
import { IInsurance } from 'app/entities/insurance/insurance.model';
import { InsuranceService } from 'app/entities/insurance/service/insurance.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { ICarrier } from '../carrier.model';
import { CarrierService } from '../service/carrier.service';
import { CarrierFormService } from './carrier-form.service';

import { CarrierUpdateComponent } from './carrier-update.component';

describe('Carrier Management Update Component', () => {
  let comp: CarrierUpdateComponent;
  let fixture: ComponentFixture<CarrierUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let carrierFormService: CarrierFormService;
  let carrierService: CarrierService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let addressListService: AddressListService;
  let contactListService: ContactListService;
  let insuranceService: InsuranceService;
  let discrimService: DiscrimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [CarrierUpdateComponent],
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
      .overrideTemplate(CarrierUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(CarrierUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    carrierFormService = TestBed.inject(CarrierFormService);
    carrierService = TestBed.inject(CarrierService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    addressListService = TestBed.inject(AddressListService);
    contactListService = TestBed.inject(ContactListService);
    insuranceService = TestBed.inject(InsuranceService);
    discrimService = TestBed.inject(DiscrimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const carrier: ICarrier = { id: 3409 };
      const dynamicData: IDynamicData = { id: 18156 };
      carrier.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const carrier: ICarrier = { id: 3409 };
      const auditInfo: IAuditInfo = { id: 28074 };
      carrier.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call addressList query and add missing value', () => {
      const carrier: ICarrier = { id: 3409 };
      const addressList: IAddressList = { id: 8123 };
      carrier.addressList = addressList;

      const addressListCollection: IAddressList[] = [{ id: 8123 }];
      jest.spyOn(addressListService, 'query').mockReturnValue(of(new HttpResponse({ body: addressListCollection })));
      const expectedCollection: IAddressList[] = [addressList, ...addressListCollection];
      jest.spyOn(addressListService, 'addAddressListToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(addressListService.query).toHaveBeenCalled();
      expect(addressListService.addAddressListToCollectionIfMissing).toHaveBeenCalledWith(addressListCollection, addressList);
      expect(comp.addressListsCollection).toEqual(expectedCollection);
    });

    it('should call contactList query and add missing value', () => {
      const carrier: ICarrier = { id: 3409 };
      const contactList: IContactList = { id: 20225 };
      carrier.contactList = contactList;

      const contactListCollection: IContactList[] = [{ id: 20225 }];
      jest.spyOn(contactListService, 'query').mockReturnValue(of(new HttpResponse({ body: contactListCollection })));
      const expectedCollection: IContactList[] = [contactList, ...contactListCollection];
      jest.spyOn(contactListService, 'addContactListToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(contactListService.query).toHaveBeenCalled();
      expect(contactListService.addContactListToCollectionIfMissing).toHaveBeenCalledWith(contactListCollection, contactList);
      expect(comp.contactListsCollection).toEqual(expectedCollection);
    });

    it('should call operInsurance query and add missing value', () => {
      const carrier: ICarrier = { id: 3409 };
      const operInsurance: IInsurance = { id: 10155 };
      carrier.operInsurance = operInsurance;

      const operInsuranceCollection: IInsurance[] = [{ id: 10155 }];
      jest.spyOn(insuranceService, 'query').mockReturnValue(of(new HttpResponse({ body: operInsuranceCollection })));
      const expectedCollection: IInsurance[] = [operInsurance, ...operInsuranceCollection];
      jest.spyOn(insuranceService, 'addInsuranceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(insuranceService.query).toHaveBeenCalled();
      expect(insuranceService.addInsuranceToCollectionIfMissing).toHaveBeenCalledWith(operInsuranceCollection, operInsurance);
      expect(comp.operInsurancesCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const carrier: ICarrier = { id: 3409 };
      const discrim: IDiscrim = { id: 683 };
      carrier.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const carrier: ICarrier = { id: 3409 };
      const dynamicData: IDynamicData = { id: 18156 };
      carrier.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      carrier.auditInfo = auditInfo;
      const addressList: IAddressList = { id: 8123 };
      carrier.addressList = addressList;
      const contactList: IContactList = { id: 20225 };
      carrier.contactList = contactList;
      const operInsurance: IInsurance = { id: 10155 };
      carrier.operInsurance = operInsurance;
      const discrim: IDiscrim = { id: 683 };
      carrier.discrim = discrim;

      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.addressListsCollection).toContainEqual(addressList);
      expect(comp.contactListsCollection).toContainEqual(contactList);
      expect(comp.operInsurancesCollection).toContainEqual(operInsurance);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.carrier).toEqual(carrier);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICarrier>>();
      const carrier = { id: 24449 };
      jest.spyOn(carrierFormService, 'getCarrier').mockReturnValue(carrier);
      jest.spyOn(carrierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: carrier }));
      saveSubject.complete();

      // THEN
      expect(carrierFormService.getCarrier).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(carrierService.update).toHaveBeenCalledWith(expect.objectContaining(carrier));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICarrier>>();
      const carrier = { id: 24449 };
      jest.spyOn(carrierFormService, 'getCarrier').mockReturnValue({ id: null });
      jest.spyOn(carrierService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ carrier: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: carrier }));
      saveSubject.complete();

      // THEN
      expect(carrierFormService.getCarrier).toHaveBeenCalled();
      expect(carrierService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICarrier>>();
      const carrier = { id: 24449 };
      jest.spyOn(carrierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ carrier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(carrierService.update).toHaveBeenCalled();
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

    describe('compareInsurance', () => {
      it('should forward to insuranceService', () => {
        const entity = { id: 10155 };
        const entity2 = { id: 13270 };
        jest.spyOn(insuranceService, 'compareInsurance');
        comp.compareInsurance(entity, entity2);
        expect(insuranceService.compareInsurance).toHaveBeenCalledWith(entity, entity2);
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
  });
});
