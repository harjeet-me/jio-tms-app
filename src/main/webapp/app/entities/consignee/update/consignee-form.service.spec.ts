import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../consignee.test-samples';

import { ConsigneeFormService } from './consignee-form.service';

describe('Consignee Form Service', () => {
  let service: ConsigneeFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ConsigneeFormService);
  });

  describe('Service methods', () => {
    describe('createConsigneeFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createConsigneeFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            company: expect.any(Object),
            address: expect.any(Object),
            streetAddress: expect.any(Object),
            city: expect.any(Object),
            stateProvince: expect.any(Object),
            country: expect.any(Object),
            postalCode: expect.any(Object),
            email: expect.any(Object),
            phoneNumber: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            taxId: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
          }),
        );
      });

      it('passing IConsignee should create a new form with FormGroup', () => {
        const formGroup = service.createConsigneeFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            company: expect.any(Object),
            address: expect.any(Object),
            streetAddress: expect.any(Object),
            city: expect.any(Object),
            stateProvince: expect.any(Object),
            country: expect.any(Object),
            postalCode: expect.any(Object),
            email: expect.any(Object),
            phoneNumber: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            taxId: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
          }),
        );
      });
    });

    describe('getConsignee', () => {
      it('should return NewConsignee for default Consignee initial value', () => {
        const formGroup = service.createConsigneeFormGroup(sampleWithNewData);

        const consignee = service.getConsignee(formGroup) as any;

        expect(consignee).toMatchObject(sampleWithNewData);
      });

      it('should return NewConsignee for empty Consignee initial value', () => {
        const formGroup = service.createConsigneeFormGroup();

        const consignee = service.getConsignee(formGroup) as any;

        expect(consignee).toMatchObject({});
      });

      it('should return IConsignee', () => {
        const formGroup = service.createConsigneeFormGroup(sampleWithRequiredData);

        const consignee = service.getConsignee(formGroup) as any;

        expect(consignee).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IConsignee should not enable id FormControl', () => {
        const formGroup = service.createConsigneeFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewConsignee should disable id FormControl', () => {
        const formGroup = service.createConsigneeFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
