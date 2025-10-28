import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../shipper.test-samples';

import { ShipperFormService } from './shipper-form.service';

describe('Shipper Form Service', () => {
  let service: ShipperFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ShipperFormService);
  });

  describe('Service methods', () => {
    describe('createShipperFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createShipperFormGroup();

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
            phone: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            taxId: expect.any(Object),
            shippingNotes: expect.any(Object),
            appointment: expect.any(Object),
            status: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
          }),
        );
      });

      it('passing IShipper should create a new form with FormGroup', () => {
        const formGroup = service.createShipperFormGroup(sampleWithRequiredData);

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
            phone: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            taxId: expect.any(Object),
            shippingNotes: expect.any(Object),
            appointment: expect.any(Object),
            status: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            trip: expect.any(Object),
          }),
        );
      });
    });

    describe('getShipper', () => {
      it('should return NewShipper for default Shipper initial value', () => {
        const formGroup = service.createShipperFormGroup(sampleWithNewData);

        const shipper = service.getShipper(formGroup) as any;

        expect(shipper).toMatchObject(sampleWithNewData);
      });

      it('should return NewShipper for empty Shipper initial value', () => {
        const formGroup = service.createShipperFormGroup();

        const shipper = service.getShipper(formGroup) as any;

        expect(shipper).toMatchObject({});
      });

      it('should return IShipper', () => {
        const formGroup = service.createShipperFormGroup(sampleWithRequiredData);

        const shipper = service.getShipper(formGroup) as any;

        expect(shipper).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IShipper should not enable id FormControl', () => {
        const formGroup = service.createShipperFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewShipper should disable id FormControl', () => {
        const formGroup = service.createShipperFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
