import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { ICommodity } from 'app/entities/commodity/commodity.model';
import { CommodityService } from 'app/entities/commodity/service/commodity.service';
import { IConversation } from 'app/entities/conversation/conversation.model';
import { ConversationService } from 'app/entities/conversation/service/conversation.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { ICarrier } from 'app/entities/carrier/carrier.model';
import { CarrierService } from 'app/entities/carrier/service/carrier.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IEquipment } from 'app/entities/equipment/equipment.model';
import { EquipmentService } from 'app/entities/equipment/service/equipment.service';
import { ITrip } from '../trip.model';
import { TripService } from '../service/trip.service';
import { TripFormService } from './trip-form.service';

import { TripUpdateComponent } from './trip-update.component';

describe('Trip Management Update Component', () => {
  let comp: TripUpdateComponent;
  let fixture: ComponentFixture<TripUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let tripFormService: TripFormService;
  let tripService: TripService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let commodityService: CommodityService;
  let conversationService: ConversationService;
  let fileEnvelopeService: FileEnvelopeService;
  let discrimService: DiscrimService;
  let carrierService: CarrierService;
  let customerService: CustomerService;
  let equipmentService: EquipmentService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TripUpdateComponent],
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
      .overrideTemplate(TripUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(TripUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    tripFormService = TestBed.inject(TripFormService);
    tripService = TestBed.inject(TripService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    commodityService = TestBed.inject(CommodityService);
    conversationService = TestBed.inject(ConversationService);
    fileEnvelopeService = TestBed.inject(FileEnvelopeService);
    discrimService = TestBed.inject(DiscrimService);
    carrierService = TestBed.inject(CarrierService);
    customerService = TestBed.inject(CustomerService);
    equipmentService = TestBed.inject(EquipmentService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const dynamicData: IDynamicData = { id: 18156 };
      trip.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const auditInfo: IAuditInfo = { id: 28074 };
      trip.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call commodity query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const commodity: ICommodity = { id: 5861 };
      trip.commodity = commodity;

      const commodityCollection: ICommodity[] = [{ id: 5861 }];
      jest.spyOn(commodityService, 'query').mockReturnValue(of(new HttpResponse({ body: commodityCollection })));
      const expectedCollection: ICommodity[] = [commodity, ...commodityCollection];
      jest.spyOn(commodityService, 'addCommodityToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(commodityService.query).toHaveBeenCalled();
      expect(commodityService.addCommodityToCollectionIfMissing).toHaveBeenCalledWith(commodityCollection, commodity);
      expect(comp.commoditiesCollection).toEqual(expectedCollection);
    });

    it('should call conversation query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const conversation: IConversation = { id: 5450 };
      trip.conversation = conversation;

      const conversationCollection: IConversation[] = [{ id: 5450 }];
      jest.spyOn(conversationService, 'query').mockReturnValue(of(new HttpResponse({ body: conversationCollection })));
      const expectedCollection: IConversation[] = [conversation, ...conversationCollection];
      jest.spyOn(conversationService, 'addConversationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(conversationService.query).toHaveBeenCalled();
      expect(conversationService.addConversationToCollectionIfMissing).toHaveBeenCalledWith(conversationCollection, conversation);
      expect(comp.conversationsCollection).toEqual(expectedCollection);
    });

    it('should call files query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const files: IFileEnvelope = { id: 25044 };
      trip.files = files;

      const filesCollection: IFileEnvelope[] = [{ id: 25044 }];
      jest.spyOn(fileEnvelopeService, 'query').mockReturnValue(of(new HttpResponse({ body: filesCollection })));
      const expectedCollection: IFileEnvelope[] = [files, ...filesCollection];
      jest.spyOn(fileEnvelopeService, 'addFileEnvelopeToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(fileEnvelopeService.query).toHaveBeenCalled();
      expect(fileEnvelopeService.addFileEnvelopeToCollectionIfMissing).toHaveBeenCalledWith(filesCollection, files);
      expect(comp.filesCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const discrim: IDiscrim = { id: 683 };
      trip.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Carrier query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const carrier: ICarrier = { id: 24449 };
      trip.carrier = carrier;

      const carrierCollection: ICarrier[] = [{ id: 24449 }];
      jest.spyOn(carrierService, 'query').mockReturnValue(of(new HttpResponse({ body: carrierCollection })));
      const additionalCarriers = [carrier];
      const expectedCollection: ICarrier[] = [...additionalCarriers, ...carrierCollection];
      jest.spyOn(carrierService, 'addCarrierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(carrierService.query).toHaveBeenCalled();
      expect(carrierService.addCarrierToCollectionIfMissing).toHaveBeenCalledWith(
        carrierCollection,
        ...additionalCarriers.map(expect.objectContaining),
      );
      expect(comp.carriersSharedCollection).toEqual(expectedCollection);
    });

    it('should call Customer query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const customer: ICustomer = { id: 26915 };
      trip.customer = customer;

      const customerCollection: ICustomer[] = [{ id: 26915 }];
      jest.spyOn(customerService, 'query').mockReturnValue(of(new HttpResponse({ body: customerCollection })));
      const additionalCustomers = [customer];
      const expectedCollection: ICustomer[] = [...additionalCustomers, ...customerCollection];
      jest.spyOn(customerService, 'addCustomerToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(customerService.query).toHaveBeenCalled();
      expect(customerService.addCustomerToCollectionIfMissing).toHaveBeenCalledWith(
        customerCollection,
        ...additionalCustomers.map(expect.objectContaining),
      );
      expect(comp.customersSharedCollection).toEqual(expectedCollection);
    });

    it('should call Equipment query and add missing value', () => {
      const trip: ITrip = { id: 3008 };
      const equipment: IEquipment = { id: 169 };
      trip.equipment = equipment;

      const equipmentCollection: IEquipment[] = [{ id: 169 }];
      jest.spyOn(equipmentService, 'query').mockReturnValue(of(new HttpResponse({ body: equipmentCollection })));
      const additionalEquipment = [equipment];
      const expectedCollection: IEquipment[] = [...additionalEquipment, ...equipmentCollection];
      jest.spyOn(equipmentService, 'addEquipmentToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(equipmentService.query).toHaveBeenCalled();
      expect(equipmentService.addEquipmentToCollectionIfMissing).toHaveBeenCalledWith(
        equipmentCollection,
        ...additionalEquipment.map(expect.objectContaining),
      );
      expect(comp.equipmentSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const trip: ITrip = { id: 3008 };
      const dynamicData: IDynamicData = { id: 18156 };
      trip.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      trip.auditInfo = auditInfo;
      const commodity: ICommodity = { id: 5861 };
      trip.commodity = commodity;
      const conversation: IConversation = { id: 5450 };
      trip.conversation = conversation;
      const files: IFileEnvelope = { id: 25044 };
      trip.files = files;
      const discrim: IDiscrim = { id: 683 };
      trip.discrim = discrim;
      const carrier: ICarrier = { id: 24449 };
      trip.carrier = carrier;
      const customer: ICustomer = { id: 26915 };
      trip.customer = customer;
      const equipment: IEquipment = { id: 169 };
      trip.equipment = equipment;

      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.commoditiesCollection).toContainEqual(commodity);
      expect(comp.conversationsCollection).toContainEqual(conversation);
      expect(comp.filesCollection).toContainEqual(files);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.carriersSharedCollection).toContainEqual(carrier);
      expect(comp.customersSharedCollection).toContainEqual(customer);
      expect(comp.equipmentSharedCollection).toContainEqual(equipment);
      expect(comp.trip).toEqual(trip);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITrip>>();
      const trip = { id: 31477 };
      jest.spyOn(tripFormService, 'getTrip').mockReturnValue(trip);
      jest.spyOn(tripService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: trip }));
      saveSubject.complete();

      // THEN
      expect(tripFormService.getTrip).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(tripService.update).toHaveBeenCalledWith(expect.objectContaining(trip));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITrip>>();
      const trip = { id: 31477 };
      jest.spyOn(tripFormService, 'getTrip').mockReturnValue({ id: null });
      jest.spyOn(tripService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ trip: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: trip }));
      saveSubject.complete();

      // THEN
      expect(tripFormService.getTrip).toHaveBeenCalled();
      expect(tripService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITrip>>();
      const trip = { id: 31477 };
      jest.spyOn(tripService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ trip });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(tripService.update).toHaveBeenCalled();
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

    describe('compareCommodity', () => {
      it('should forward to commodityService', () => {
        const entity = { id: 5861 };
        const entity2 = { id: 25592 };
        jest.spyOn(commodityService, 'compareCommodity');
        comp.compareCommodity(entity, entity2);
        expect(commodityService.compareCommodity).toHaveBeenCalledWith(entity, entity2);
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

    describe('compareCarrier', () => {
      it('should forward to carrierService', () => {
        const entity = { id: 24449 };
        const entity2 = { id: 3409 };
        jest.spyOn(carrierService, 'compareCarrier');
        comp.compareCarrier(entity, entity2);
        expect(carrierService.compareCarrier).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareCustomer', () => {
      it('should forward to customerService', () => {
        const entity = { id: 26915 };
        const entity2 = { id: 21032 };
        jest.spyOn(customerService, 'compareCustomer');
        comp.compareCustomer(entity, entity2);
        expect(customerService.compareCustomer).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareEquipment', () => {
      it('should forward to equipmentService', () => {
        const entity = { id: 169 };
        const entity2 = { id: 27075 };
        jest.spyOn(equipmentService, 'compareEquipment');
        comp.compareEquipment(entity, entity2);
        expect(equipmentService.compareEquipment).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
