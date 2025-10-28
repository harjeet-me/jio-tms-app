import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../invoice-report.test-samples';

import { InvoiceReportFormService } from './invoice-report-form.service';

describe('InvoiceReport Form Service', () => {
  let service: InvoiceReportFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(InvoiceReportFormService);
  });

  describe('Service methods', () => {
    describe('createInvoiceReportFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createInvoiceReportFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            customer: expect.any(Object),
            fromDate: expect.any(Object),
            toDate: expect.any(Object),
            remarks: expect.any(Object),
            invoiceReport: expect.any(Object),
            invoices: expect.any(Object),
          }),
        );
      });

      it('passing IInvoiceReport should create a new form with FormGroup', () => {
        const formGroup = service.createInvoiceReportFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            customer: expect.any(Object),
            fromDate: expect.any(Object),
            toDate: expect.any(Object),
            remarks: expect.any(Object),
            invoiceReport: expect.any(Object),
            invoices: expect.any(Object),
          }),
        );
      });
    });

    describe('getInvoiceReport', () => {
      it('should return NewInvoiceReport for default InvoiceReport initial value', () => {
        const formGroup = service.createInvoiceReportFormGroup(sampleWithNewData);

        const invoiceReport = service.getInvoiceReport(formGroup) as any;

        expect(invoiceReport).toMatchObject(sampleWithNewData);
      });

      it('should return NewInvoiceReport for empty InvoiceReport initial value', () => {
        const formGroup = service.createInvoiceReportFormGroup();

        const invoiceReport = service.getInvoiceReport(formGroup) as any;

        expect(invoiceReport).toMatchObject({});
      });

      it('should return IInvoiceReport', () => {
        const formGroup = service.createInvoiceReportFormGroup(sampleWithRequiredData);

        const invoiceReport = service.getInvoiceReport(formGroup) as any;

        expect(invoiceReport).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IInvoiceReport should not enable id FormControl', () => {
        const formGroup = service.createInvoiceReportFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewInvoiceReport should disable id FormControl', () => {
        const formGroup = service.createInvoiceReportFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
