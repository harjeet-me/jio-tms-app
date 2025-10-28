import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../dynamic-object.test-samples';

import { DynamicObjectFormService } from './dynamic-object-form.service';

describe('DynamicObject Form Service', () => {
  let service: DynamicObjectFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DynamicObjectFormService);
  });

  describe('Service methods', () => {
    describe('createDynamicObjectFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDynamicObjectFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dataKey: expect.any(Object),
            dataValue: expect.any(Object),
            valueDataType: expect.any(Object),
            discrim: expect.any(Object),
            dynamicData: expect.any(Object),
          }),
        );
      });

      it('passing IDynamicObject should create a new form with FormGroup', () => {
        const formGroup = service.createDynamicObjectFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dataKey: expect.any(Object),
            dataValue: expect.any(Object),
            valueDataType: expect.any(Object),
            discrim: expect.any(Object),
            dynamicData: expect.any(Object),
          }),
        );
      });
    });

    describe('getDynamicObject', () => {
      it('should return NewDynamicObject for default DynamicObject initial value', () => {
        const formGroup = service.createDynamicObjectFormGroup(sampleWithNewData);

        const dynamicObject = service.getDynamicObject(formGroup) as any;

        expect(dynamicObject).toMatchObject(sampleWithNewData);
      });

      it('should return NewDynamicObject for empty DynamicObject initial value', () => {
        const formGroup = service.createDynamicObjectFormGroup();

        const dynamicObject = service.getDynamicObject(formGroup) as any;

        expect(dynamicObject).toMatchObject({});
      });

      it('should return IDynamicObject', () => {
        const formGroup = service.createDynamicObjectFormGroup(sampleWithRequiredData);

        const dynamicObject = service.getDynamicObject(formGroup) as any;

        expect(dynamicObject).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDynamicObject should not enable id FormControl', () => {
        const formGroup = service.createDynamicObjectFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDynamicObject should disable id FormControl', () => {
        const formGroup = service.createDynamicObjectFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
