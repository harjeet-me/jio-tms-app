import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../trip-stop.test-samples';

import { TripStopFormService } from './trip-stop-form.service';

describe('TripStop Form Service', () => {
  let service: TripStopFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(TripStopFormService);
  });

  describe('Service methods', () => {
    describe('createTripStopFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTripStopFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            equipmentNo: expect.any(Object),
            tripType: expect.any(Object),
            pickupDate: expect.any(Object),
            dropDate: expect.any(Object),
            driverInstruction: expect.any(Object),
            driverCharge: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
            driver: expect.any(Object),
            pickupLocation: expect.any(Object),
            dropLocation: expect.any(Object),
          }),
        );
      });

      it('passing ITripStop should create a new form with FormGroup', () => {
        const formGroup = service.createTripStopFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            equipmentNo: expect.any(Object),
            tripType: expect.any(Object),
            pickupDate: expect.any(Object),
            dropDate: expect.any(Object),
            driverInstruction: expect.any(Object),
            driverCharge: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
            driver: expect.any(Object),
            pickupLocation: expect.any(Object),
            dropLocation: expect.any(Object),
          }),
        );
      });
    });

    describe('getTripStop', () => {
      it('should return NewTripStop for default TripStop initial value', () => {
        const formGroup = service.createTripStopFormGroup(sampleWithNewData);

        const tripStop = service.getTripStop(formGroup) as any;

        expect(tripStop).toMatchObject(sampleWithNewData);
      });

      it('should return NewTripStop for empty TripStop initial value', () => {
        const formGroup = service.createTripStopFormGroup();

        const tripStop = service.getTripStop(formGroup) as any;

        expect(tripStop).toMatchObject({});
      });

      it('should return ITripStop', () => {
        const formGroup = service.createTripStopFormGroup(sampleWithRequiredData);

        const tripStop = service.getTripStop(formGroup) as any;

        expect(tripStop).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITripStop should not enable id FormControl', () => {
        const formGroup = service.createTripStopFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTripStop should disable id FormControl', () => {
        const formGroup = service.createTripStopFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
