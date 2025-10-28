import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../invoice.test-samples';

import { InvoiceFormService } from './invoice-form.service';

describe('Invoice Form Service', () => {
  let service: InvoiceFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(InvoiceFormService);
  });

  describe('Service methods', () => {
    describe('createInvoiceFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createInvoiceFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            orderNo: expect.any(Object),
            invoiceNo: expect.any(Object),
            taxRate: expect.any(Object),
            taxType: expect.any(Object),
            currency: expect.any(Object),
            invoiceTaxTotal: expect.any(Object),
            invoiceSubTotal: expect.any(Object),
            invoiceTotal: expect.any(Object),
            invoiceDate: expect.any(Object),
            invoicePaidDate: expect.any(Object),
            refOption1: expect.any(Object),
            refValue1: expect.any(Object),
            refOption2: expect.any(Object),
            refValue2: expect.any(Object),
            refOption3: expect.any(Object),
            refValue3: expect.any(Object),
            payRefNo: expect.any(Object),
            invoiceDueDate: expect.any(Object),
            status: expect.any(Object),
            invoicePdf: expect.any(Object),
            remarks: expect.any(Object),
            customerInfo: expect.any(Object),
            payterm: expect.any(Object),
            balance: expect.any(Object),
            advance: expect.any(Object),
            discount: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            conversation: expect.any(Object),
            files: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
            customer: expect.any(Object),
            invoiceReports: expect.any(Object),
          }),
        );
      });

      it('passing IInvoice should create a new form with FormGroup', () => {
        const formGroup = service.createInvoiceFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            orderNo: expect.any(Object),
            invoiceNo: expect.any(Object),
            taxRate: expect.any(Object),
            taxType: expect.any(Object),
            currency: expect.any(Object),
            invoiceTaxTotal: expect.any(Object),
            invoiceSubTotal: expect.any(Object),
            invoiceTotal: expect.any(Object),
            invoiceDate: expect.any(Object),
            invoicePaidDate: expect.any(Object),
            refOption1: expect.any(Object),
            refValue1: expect.any(Object),
            refOption2: expect.any(Object),
            refValue2: expect.any(Object),
            refOption3: expect.any(Object),
            refValue3: expect.any(Object),
            payRefNo: expect.any(Object),
            invoiceDueDate: expect.any(Object),
            status: expect.any(Object),
            invoicePdf: expect.any(Object),
            remarks: expect.any(Object),
            customerInfo: expect.any(Object),
            payterm: expect.any(Object),
            balance: expect.any(Object),
            advance: expect.any(Object),
            discount: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            conversation: expect.any(Object),
            files: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
            customer: expect.any(Object),
            invoiceReports: expect.any(Object),
          }),
        );
      });
    });

    describe('getInvoice', () => {
      it('should return NewInvoice for default Invoice initial value', () => {
        const formGroup = service.createInvoiceFormGroup(sampleWithNewData);

        const invoice = service.getInvoice(formGroup) as any;

        expect(invoice).toMatchObject(sampleWithNewData);
      });

      it('should return NewInvoice for empty Invoice initial value', () => {
        const formGroup = service.createInvoiceFormGroup();

        const invoice = service.getInvoice(formGroup) as any;

        expect(invoice).toMatchObject({});
      });

      it('should return IInvoice', () => {
        const formGroup = service.createInvoiceFormGroup(sampleWithRequiredData);

        const invoice = service.getInvoice(formGroup) as any;

        expect(invoice).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IInvoice should not enable id FormControl', () => {
        const formGroup = service.createInvoiceFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewInvoice should disable id FormControl', () => {
        const formGroup = service.createInvoiceFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
