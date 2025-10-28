import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../commodity.test-samples';

import { CommodityFormService } from './commodity-form.service';

describe('Commodity Form Service', () => {
  let service: CommodityFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CommodityFormService);
  });

  describe('Service methods', () => {
    describe('createCommodityFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCommodityFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            weight: expect.any(Object),
            loadValue: expect.any(Object),
          }),
        );
      });

      it('passing ICommodity should create a new form with FormGroup', () => {
        const formGroup = service.createCommodityFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            weight: expect.any(Object),
            loadValue: expect.any(Object),
          }),
        );
      });
    });

    describe('getCommodity', () => {
      it('should return NewCommodity for default Commodity initial value', () => {
        const formGroup = service.createCommodityFormGroup(sampleWithNewData);

        const commodity = service.getCommodity(formGroup) as any;

        expect(commodity).toMatchObject(sampleWithNewData);
      });

      it('should return NewCommodity for empty Commodity initial value', () => {
        const formGroup = service.createCommodityFormGroup();

        const commodity = service.getCommodity(formGroup) as any;

        expect(commodity).toMatchObject({});
      });

      it('should return ICommodity', () => {
        const formGroup = service.createCommodityFormGroup(sampleWithRequiredData);

        const commodity = service.getCommodity(formGroup) as any;

        expect(commodity).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICommodity should not enable id FormControl', () => {
        const formGroup = service.createCommodityFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCommodity should disable id FormControl', () => {
        const formGroup = service.createCommodityFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
