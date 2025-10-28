import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../trip-stop-list.test-samples';

import { TripStopListFormService } from './trip-stop-list-form.service';

describe('TripStopList Form Service', () => {
  let service: TripStopListFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(TripStopListFormService);
  });

  describe('Service methods', () => {
    describe('createTripStopListFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTripStopListFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
          }),
        );
      });

      it('passing ITripStopList should create a new form with FormGroup', () => {
        const formGroup = service.createTripStopListFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
          }),
        );
      });
    });

    describe('getTripStopList', () => {
      it('should return NewTripStopList for default TripStopList initial value', () => {
        const formGroup = service.createTripStopListFormGroup(sampleWithNewData);

        const tripStopList = service.getTripStopList(formGroup) as any;

        expect(tripStopList).toMatchObject(sampleWithNewData);
      });

      it('should return NewTripStopList for empty TripStopList initial value', () => {
        const formGroup = service.createTripStopListFormGroup();

        const tripStopList = service.getTripStopList(formGroup) as any;

        expect(tripStopList).toMatchObject({});
      });

      it('should return ITripStopList', () => {
        const formGroup = service.createTripStopListFormGroup(sampleWithRequiredData);

        const tripStopList = service.getTripStopList(formGroup) as any;

        expect(tripStopList).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITripStopList should not enable id FormControl', () => {
        const formGroup = service.createTripStopListFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTripStopList should disable id FormControl', () => {
        const formGroup = service.createTripStopListFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
