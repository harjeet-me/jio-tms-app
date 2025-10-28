import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../discrim.test-samples';

import { DiscrimFormService } from './discrim-form.service';

describe('Discrim Form Service', () => {
  let service: DiscrimFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DiscrimFormService);
  });

  describe('Service methods', () => {
    describe('createDiscrimFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDiscrimFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
          }),
        );
      });

      it('passing IDiscrim should create a new form with FormGroup', () => {
        const formGroup = service.createDiscrimFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
          }),
        );
      });
    });

    describe('getDiscrim', () => {
      it('should return NewDiscrim for default Discrim initial value', () => {
        const formGroup = service.createDiscrimFormGroup(sampleWithNewData);

        const discrim = service.getDiscrim(formGroup) as any;

        expect(discrim).toMatchObject(sampleWithNewData);
      });

      it('should return NewDiscrim for empty Discrim initial value', () => {
        const formGroup = service.createDiscrimFormGroup();

        const discrim = service.getDiscrim(formGroup) as any;

        expect(discrim).toMatchObject({});
      });

      it('should return IDiscrim', () => {
        const formGroup = service.createDiscrimFormGroup(sampleWithRequiredData);

        const discrim = service.getDiscrim(formGroup) as any;

        expect(discrim).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDiscrim should not enable id FormControl', () => {
        const formGroup = service.createDiscrimFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDiscrim should disable id FormControl', () => {
        const formGroup = service.createDiscrimFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
