import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../payment-list.test-samples';

import { PaymentListFormService } from './payment-list-form.service';

describe('PaymentList Form Service', () => {
  let service: PaymentListFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(PaymentListFormService);
  });

  describe('Service methods', () => {
    describe('createPaymentListFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPaymentListFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
          }),
        );
      });

      it('passing IPaymentList should create a new form with FormGroup', () => {
        const formGroup = service.createPaymentListFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
          }),
        );
      });
    });

    describe('getPaymentList', () => {
      it('should return NewPaymentList for default PaymentList initial value', () => {
        const formGroup = service.createPaymentListFormGroup(sampleWithNewData);

        const paymentList = service.getPaymentList(formGroup) as any;

        expect(paymentList).toMatchObject(sampleWithNewData);
      });

      it('should return NewPaymentList for empty PaymentList initial value', () => {
        const formGroup = service.createPaymentListFormGroup();

        const paymentList = service.getPaymentList(formGroup) as any;

        expect(paymentList).toMatchObject({});
      });

      it('should return IPaymentList', () => {
        const formGroup = service.createPaymentListFormGroup(sampleWithRequiredData);

        const paymentList = service.getPaymentList(formGroup) as any;

        expect(paymentList).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPaymentList should not enable id FormControl', () => {
        const formGroup = service.createPaymentListFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPaymentList should disable id FormControl', () => {
        const formGroup = service.createPaymentListFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
