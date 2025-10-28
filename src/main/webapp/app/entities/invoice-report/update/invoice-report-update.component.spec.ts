import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IInvoice } from 'app/entities/invoice/invoice.model';
import { InvoiceService } from 'app/entities/invoice/service/invoice.service';
import { InvoiceReportService } from '../service/invoice-report.service';
import { IInvoiceReport } from '../invoice-report.model';
import { InvoiceReportFormService } from './invoice-report-form.service';

import { InvoiceReportUpdateComponent } from './invoice-report-update.component';

describe('InvoiceReport Management Update Component', () => {
  let comp: InvoiceReportUpdateComponent;
  let fixture: ComponentFixture<InvoiceReportUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let invoiceReportFormService: InvoiceReportFormService;
  let invoiceReportService: InvoiceReportService;
  let invoiceService: InvoiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [InvoiceReportUpdateComponent],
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
      .overrideTemplate(InvoiceReportUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(InvoiceReportUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    invoiceReportFormService = TestBed.inject(InvoiceReportFormService);
    invoiceReportService = TestBed.inject(InvoiceReportService);
    invoiceService = TestBed.inject(InvoiceService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Invoice query and add missing value', () => {
      const invoiceReport: IInvoiceReport = { id: 8598 };
      const invoices: IInvoice[] = [{ id: 1362 }];
      invoiceReport.invoices = invoices;

      const invoiceCollection: IInvoice[] = [{ id: 1362 }];
      jest.spyOn(invoiceService, 'query').mockReturnValue(of(new HttpResponse({ body: invoiceCollection })));
      const additionalInvoices = [...invoices];
      const expectedCollection: IInvoice[] = [...additionalInvoices, ...invoiceCollection];
      jest.spyOn(invoiceService, 'addInvoiceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ invoiceReport });
      comp.ngOnInit();

      expect(invoiceService.query).toHaveBeenCalled();
      expect(invoiceService.addInvoiceToCollectionIfMissing).toHaveBeenCalledWith(
        invoiceCollection,
        ...additionalInvoices.map(expect.objectContaining),
      );
      expect(comp.invoicesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const invoiceReport: IInvoiceReport = { id: 8598 };
      const invoice: IInvoice = { id: 1362 };
      invoiceReport.invoices = [invoice];

      activatedRoute.data = of({ invoiceReport });
      comp.ngOnInit();

      expect(comp.invoicesSharedCollection).toContainEqual(invoice);
      expect(comp.invoiceReport).toEqual(invoiceReport);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceReport>>();
      const invoiceReport = { id: 11344 };
      jest.spyOn(invoiceReportFormService, 'getInvoiceReport').mockReturnValue(invoiceReport);
      jest.spyOn(invoiceReportService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceReport });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoiceReport }));
      saveSubject.complete();

      // THEN
      expect(invoiceReportFormService.getInvoiceReport).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(invoiceReportService.update).toHaveBeenCalledWith(expect.objectContaining(invoiceReport));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceReport>>();
      const invoiceReport = { id: 11344 };
      jest.spyOn(invoiceReportFormService, 'getInvoiceReport').mockReturnValue({ id: null });
      jest.spyOn(invoiceReportService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceReport: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: invoiceReport }));
      saveSubject.complete();

      // THEN
      expect(invoiceReportFormService.getInvoiceReport).toHaveBeenCalled();
      expect(invoiceReportService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInvoiceReport>>();
      const invoiceReport = { id: 11344 };
      jest.spyOn(invoiceReportService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ invoiceReport });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(invoiceReportService.update).toHaveBeenCalled();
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
