import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IInvoice } from 'app/entities/invoice/invoice.model';
import { InvoiceService } from 'app/entities/invoice/service/invoice.service';
import { InvoiceHistoryService } from '../service/invoice-history.service';
import { IInvoiceHistory } from '../invoice-history.model';
import { InvoiceHistoryFormService } from './invoice-history-form.service';

import { InvoiceHistoryUpdateComponent } from './invoice-history-update.component';

describe('InvoiceHistory Management Update Component', () => {
  let comp: InvoiceHistoryUpdateComponent;
  let fixture: ComponentFixture<InvoiceHistoryUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let invoiceHistoryFormService: InvoiceHistoryFormService;
  let invoiceHistoryService: InvoiceHistoryService;
  let invoiceService: InvoiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [InvoiceHistoryUpdateComponent],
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
      .overrideTemplate(InvoiceHistoryUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(InvoiceHistoryUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    invoiceHistoryFormService = TestBed.inject(InvoiceHistoryFormService);
    invoiceHistoryService = TestBed.inject(InvoiceHistoryService);
    invoiceService = TestBed.inject(InvoiceService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Invoice query and add missing value', () => {
      const invoiceHistory: IInvoiceHistory = { id: 11483 };
      const invoice: IInvoice = { id: 1362 };
      invoiceHistory.invoice = invoice;

      const invoiceCollection: IInvoice[] = [{ id: 1362 }];
      jest.spyOn(invoiceService, 'query').mockReturnValue(of(new HttpResponse({ body: invoiceCollection })));
      const additionalInvoices = [invoice];
      const expectedCollection: IInvoice[] = [...additionalInvoices, ...invoiceCollection];
      jest.spyOn(invoiceService, 'addInvoiceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoiceHistory });
      comp.ngOnInit();

      expect(invoiceService.query).toHaveBeenCalled();
      expect(invoiceService.addInvoiceToCollectionIfMissing).toHaveBeenCalledWith(
        invoiceCollection,
        ...additionalInvoices.map(expect.objectContaining),
      );
      expect(comp.invoicesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const invoiceHistory: IInvoiceHistory = { id: 11483 };
      const invoice: IInvoice = { id: 1362 };
      invoiceHistory.invoice = invoice;

      activatedRoute.data = of({ invoiceHistory });
      comp.ngOnInit();

      expect(comp.invoicesSharedCollection).toContainEqual(invoice);
      expect(comp.invoiceHistory).toEqual(invoiceHistory);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceHistory>>();
      const invoiceHistory = { id: 8108 };
      jest.spyOn(invoiceHistoryFormService, 'getInvoiceHistory').mockReturnValue(invoiceHistory);
      jest.spyOn(invoiceHistoryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceHistory });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoiceHistory }));
      saveSubject.complete();

      // THEN
      expect(invoiceHistoryFormService.getInvoiceHistory).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(invoiceHistoryService.update).toHaveBeenCalledWith(expect.objectContaining(invoiceHistory));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceHistory>>();
      const invoiceHistory = { id: 8108 };
      jest.spyOn(invoiceHistoryFormService, 'getInvoiceHistory').mockReturnValue({ id: null });
      jest.spyOn(invoiceHistoryService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceHistory: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoiceHistory }));
      saveSubject.complete();

      // THEN
      expect(invoiceHistoryFormService.getInvoiceHistory).toHaveBeenCalled();
      expect(invoiceHistoryService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceHistory>>();
      const invoiceHistory = { id: 8108 };
      jest.spyOn(invoiceHistoryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceHistory });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(invoiceHistoryService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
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
