import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../dynamic-data.test-samples';

import { DynamicDataFormService } from './dynamic-data-form.service';

describe('DynamicData Form Service', () => {
  let service: DynamicDataFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DynamicDataFormService);
  });

  describe('Service methods', () => {
    describe('createDynamicDataFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDynamicDataFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            desc: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });

      it('passing IDynamicData should create a new form with FormGroup', () => {
        const formGroup = service.createDynamicDataFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            desc: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });
    });

    describe('getDynamicData', () => {
      it('should return NewDynamicData for default DynamicData initial value', () => {
        const formGroup = service.createDynamicDataFormGroup(sampleWithNewData);

        const dynamicData = service.getDynamicData(formGroup) as any;

        expect(dynamicData).toMatchObject(sampleWithNewData);
      });

      it('should return NewDynamicData for empty DynamicData initial value', () => {
        const formGroup = service.createDynamicDataFormGroup();

        const dynamicData = service.getDynamicData(formGroup) as any;

        expect(dynamicData).toMatchObject({});
      });

      it('should return IDynamicData', () => {
        const formGroup = service.createDynamicDataFormGroup(sampleWithRequiredData);

        const dynamicData = service.getDynamicData(formGroup) as any;

        expect(dynamicData).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDynamicData should not enable id FormControl', () => {
        const formGroup = service.createDynamicDataFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDynamicData should disable id FormControl', () => {
        const formGroup = service.createDynamicDataFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
