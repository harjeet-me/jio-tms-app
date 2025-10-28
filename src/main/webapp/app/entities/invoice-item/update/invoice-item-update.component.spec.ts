import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IInvoice } from 'app/entities/invoice/invoice.model';
import { InvoiceService } from 'app/entities/invoice/service/invoice.service';
import { IInvoiceItem } from '../invoice-item.model';
import { InvoiceItemService } from '../service/invoice-item.service';
import { InvoiceItemFormService } from './invoice-item-form.service';

import { InvoiceItemUpdateComponent } from './invoice-item-update.component';

describe('InvoiceItem Management Update Component', () => {
  let comp: InvoiceItemUpdateComponent;
  let fixture: ComponentFixture<InvoiceItemUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let invoiceItemFormService: InvoiceItemFormService;
  let invoiceItemService: InvoiceItemService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let discrimService: DiscrimService;
  let invoiceService: InvoiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [InvoiceItemUpdateComponent],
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
      .overrideTemplate(InvoiceItemUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(InvoiceItemUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    invoiceItemFormService = TestBed.inject(InvoiceItemFormService);
    invoiceItemService = TestBed.inject(InvoiceItemService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    discrimService = TestBed.inject(DiscrimService);
    invoiceService = TestBed.inject(InvoiceService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const invoiceItem: IInvoiceItem = { id: 28999 };
      const dynamicData: IDynamicData = { id: 18156 };
      invoiceItem.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const invoiceItem: IInvoiceItem = { id: 28999 };
      const auditInfo: IAuditInfo = { id: 28074 };
      invoiceItem.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const invoiceItem: IInvoiceItem = { id: 28999 };
      const discrim: IDiscrim = { id: 683 };
      invoiceItem.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Invoice query and add missing value', () => {
      const invoiceItem: IInvoiceItem = { id: 28999 };
      const invoice: IInvoice = { id: 1362 };
      invoiceItem.invoice = invoice;

      const invoiceCollection: IInvoice[] = [{ id: 1362 }];
      jest.spyOn(invoiceService, 'query').mockReturnValue(of(new HttpResponse({ body: invoiceCollection })));
      const additionalInvoices = [invoice];
      const expectedCollection: IInvoice[] = [...additionalInvoices, ...invoiceCollection];
      jest.spyOn(invoiceService, 'addInvoiceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      expect(invoiceService.query).toHaveBeenCalled();
      expect(invoiceService.addInvoiceToCollectionIfMissing).toHaveBeenCalledWith(
        invoiceCollection,
        ...additionalInvoices.map(expect.objectContaining),
      );
      expect(comp.invoicesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const invoiceItem: IInvoiceItem = { id: 28999 };
      const dynamicData: IDynamicData = { id: 18156 };
      invoiceItem.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      invoiceItem.auditInfo = auditInfo;
      const discrim: IDiscrim = { id: 683 };
      invoiceItem.discrim = discrim;
      const invoice: IInvoice = { id: 1362 };
      invoiceItem.invoice = invoice;

      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.invoicesSharedCollection).toContainEqual(invoice);
      expect(comp.invoiceItem).toEqual(invoiceItem);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceItem>>();
      const invoiceItem = { id: 29231 };
      jest.spyOn(invoiceItemFormService, 'getInvoiceItem').mockReturnValue(invoiceItem);
      jest.spyOn(invoiceItemService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoiceItem }));
      saveSubject.complete();

      // THEN
      expect(invoiceItemFormService.getInvoiceItem).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(invoiceItemService.update).toHaveBeenCalledWith(expect.objectContaining(invoiceItem));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceItem>>();
      const invoiceItem = { id: 29231 };
      jest.spyOn(invoiceItemFormService, 'getInvoiceItem').mockReturnValue({ id: null });
      jest.spyOn(invoiceItemService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceItem: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoiceItem }));
      saveSubject.complete();

      // THEN
      expect(invoiceItemFormService.getInvoiceItem).toHaveBeenCalled();
      expect(invoiceItemService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceItem>>();
      const invoiceItem = { id: 29231 };
      jest.spyOn(invoiceItemService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceItem });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(invoiceItemService.update).toHaveBeenCalled();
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

    describe('compareDiscrim', () => {
      it('should forward to discrimService', () => {
        const entity = { id: 683 };
        const entity2 = { id: 32388 };
        jest.spyOn(discrimService, 'compareDiscrim');
        comp.compareDiscrim(entity, entity2);
        expect(discrimService.compareDiscrim).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareInvoice', () => {
      it('should forward to invoiceService', () => {
        const entity = { id: 1362 };
        const entity2 = { id: 1801 };
        jest.spyOn(invoiceService, 'compareInvoice');
        comp.compareInvoice(entity, entity2);
        expect(invoiceService.compareInvoice).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
