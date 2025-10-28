import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IConversation } from 'app/entities/conversation/conversation.model';
import { ConversationService } from 'app/entities/conversation/service/conversation.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { ITrip } from 'app/entities/trip/trip.model';
import { TripService } from 'app/entities/trip/service/trip.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IInvoiceReport } from 'app/entities/invoice-report/invoice-report.model';
import { InvoiceReportService } from 'app/entities/invoice-report/service/invoice-report.service';
import { IInvoice } from '../invoice.model';
import { InvoiceService } from '../service/invoice.service';
import { InvoiceFormService } from './invoice-form.service';

import { InvoiceUpdateComponent } from './invoice-update.component';

describe('Invoice Management Update Component', () => {
  let comp: InvoiceUpdateComponent;
  let fixture: ComponentFixture<InvoiceUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let invoiceFormService: InvoiceFormService;
  let invoiceService: InvoiceService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let conversationService: ConversationService;
  let fileEnvelopeService: FileEnvelopeService;
  let discrimService: DiscrimService;
  let tripService: TripService;
  let customerService: CustomerService;
  let invoiceReportService: InvoiceReportService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [InvoiceUpdateComponent],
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
      .overrideTemplate(InvoiceUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(InvoiceUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    invoiceFormService = TestBed.inject(InvoiceFormService);
    invoiceService = TestBed.inject(InvoiceService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    conversationService = TestBed.inject(ConversationService);
    fileEnvelopeService = TestBed.inject(FileEnvelopeService);
    discrimService = TestBed.inject(DiscrimService);
    tripService = TestBed.inject(TripService);
    customerService = TestBed.inject(CustomerService);
    invoiceReportService = TestBed.inject(InvoiceReportService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const dynamicData: IDynamicData = { id: 18156 };
      invoice.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const auditInfo: IAuditInfo = { id: 28074 };
      invoice.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call conversation query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const conversation: IConversation = { id: 5450 };
      invoice.conversation = conversation;

      const conversationCollection: IConversation[] = [{ id: 5450 }];
      jest.spyOn(conversationService, 'query').mockReturnValue(of(new HttpResponse({ body: conversationCollection })));
      const expectedCollection: IConversation[] = [conversation, ...conversationCollection];
      jest.spyOn(conversationService, 'addConversationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(conversationService.query).toHaveBeenCalled();
      expect(conversationService.addConversationToCollectionIfMissing).toHaveBeenCalledWith(conversationCollection, conversation);
      expect(comp.conversationsCollection).toEqual(expectedCollection);
    });

    it('should call files query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const files: IFileEnvelope = { id: 25044 };
      invoice.files = files;

      const filesCollection: IFileEnvelope[] = [{ id: 25044 }];
      jest.spyOn(fileEnvelopeService, 'query').mockReturnValue(of(new HttpResponse({ body: filesCollection })));
      const expectedCollection: IFileEnvelope[] = [files, ...filesCollection];
      jest.spyOn(fileEnvelopeService, 'addFileEnvelopeToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(fileEnvelopeService.query).toHaveBeenCalled();
      expect(fileEnvelopeService.addFileEnvelopeToCollectionIfMissing).toHaveBeenCalledWith(filesCollection, files);
      expect(comp.filesCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const discrim: IDiscrim = { id: 683 };
      invoice.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Trip query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const trip: ITrip = { id: 31477 };
      invoice.trip = trip;

      const tripCollection: ITrip[] = [{ id: 31477 }];
      jest.spyOn(tripService, 'query').mockReturnValue(of(new HttpResponse({ body: tripCollection })));
      const additionalTrips = [trip];
      const expectedCollection: ITrip[] = [...additionalTrips, ...tripCollection];
      jest.spyOn(tripService, 'addTripToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(tripService.query).toHaveBeenCalled();
      expect(tripService.addTripToCollectionIfMissing).toHaveBeenCalledWith(
        tripCollection,
        ...additionalTrips.map(expect.objectContaining),
      );
      expect(comp.tripsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Customer query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const customer: ICustomer = { id: 26915 };
      invoice.customer = customer;

      const customerCollection: ICustomer[] = [{ id: 26915 }];
      jest.spyOn(customerService, 'query').mockReturnValue(of(new HttpResponse({ body: customerCollection })));
      const additionalCustomers = [customer];
      const expectedCollection: ICustomer[] = [...additionalCustomers, ...customerCollection];
      jest.spyOn(customerService, 'addCustomerToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(customerService.query).toHaveBeenCalled();
      expect(customerService.addCustomerToCollectionIfMissing).toHaveBeenCalledWith(
        customerCollection,
        ...additionalCustomers.map(expect.objectContaining),
      );
      expect(comp.customersSharedCollection).toEqual(expectedCollection);
    });

    it('should call InvoiceReport query and add missing value', () => {
      const invoice: IInvoice = { id: 1801 };
      const invoiceReports: IInvoiceReport[] = [{ id: 11344 }];
      invoice.invoiceReports = invoiceReports;

      const invoiceReportCollection: IInvoiceReport[] = [{ id: 11344 }];
      jest.spyOn(invoiceReportService, 'query').mockReturnValue(of(new HttpResponse({ body: invoiceReportCollection })));
      const additionalInvoiceReports = [...invoiceReports];
      const expectedCollection: IInvoiceReport[] = [...additionalInvoiceReports, ...invoiceReportCollection];
      jest.spyOn(invoiceReportService, 'addInvoiceReportToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(invoiceReportService.query).toHaveBeenCalled();
      expect(invoiceReportService.addInvoiceReportToCollectionIfMissing).toHaveBeenCalledWith(
        invoiceReportCollection,
        ...additionalInvoiceReports.map(expect.objectContaining),
      );
      expect(comp.invoiceReportsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const invoice: IInvoice = { id: 1801 };
      const dynamicData: IDynamicData = { id: 18156 };
      invoice.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      invoice.auditInfo = auditInfo;
      const conversation: IConversation = { id: 5450 };
      invoice.conversation = conversation;
      const files: IFileEnvelope = { id: 25044 };
      invoice.files = files;
      const discrim: IDiscrim = { id: 683 };
      invoice.discrim = discrim;
      const trip: ITrip = { id: 31477 };
      invoice.trip = trip;
      const customer: ICustomer = { id: 26915 };
      invoice.customer = customer;
      const invoiceReport: IInvoiceReport = { id: 11344 };
      invoice.invoiceReports = [invoiceReport];

      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.conversationsCollection).toContainEqual(conversation);
      expect(comp.filesCollection).toContainEqual(files);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.tripsSharedCollection).toContainEqual(trip);
      expect(comp.customersSharedCollection).toContainEqual(customer);
      expect(comp.invoiceReportsSharedCollection).toContainEqual(invoiceReport);
      expect(comp.invoice).toEqual(invoice);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoice>>();
      const invoice = { id: 1362 };
      jest.spyOn(invoiceFormService, 'getInvoice').mockReturnValue(invoice);
      jest.spyOn(invoiceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoice }));
      saveSubject.complete();

      // THEN
      expect(invoiceFormService.getInvoice).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(invoiceService.update).toHaveBeenCalledWith(expect.objectContaining(invoice));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoice>>();
      const invoice = { id: 1362 };
      jest.spyOn(invoiceFormService, 'getInvoice').mockReturnValue({ id: null });
      jest.spyOn(invoiceService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoice: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoice }));
      saveSubject.complete();

      // THEN
      expect(invoiceFormService.getInvoice).toHaveBeenCalled();
      expect(invoiceService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoice>>();
      const invoice = { id: 1362 };
      jest.spyOn(invoiceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoice });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(invoiceService.update).toHaveBeenCalled();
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

    describe('compareTrip', () => {
      it('should forward to tripService', () => {
        const entity = { id: 31477 };
        const entity2 = { id: 3008 };
        jest.spyOn(tripService, 'compareTrip');
        comp.compareTrip(entity, entity2);
        expect(tripService.compareTrip).toHaveBeenCalledWith(entity, entity2);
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

    describe('compareInvoiceReport', () => {
      it('should forward to invoiceReportService', () => {
        const entity = { id: 11344 };
        const entity2 = { id: 8598 };
        jest.spyOn(invoiceReportService, 'compareInvoiceReport');
        comp.compareInvoiceReport(entity, entity2);
        expect(invoiceReportService.compareInvoiceReport).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
