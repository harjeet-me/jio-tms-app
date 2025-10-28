import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../address-list.test-samples';

import { AddressListFormService } from './address-list-form.service';

describe('AddressList Form Service', () => {
  let service: AddressListFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AddressListFormService);
  });

  describe('Service methods', () => {
    describe('createAddressListFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAddressListFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
          }),
        );
      });

      it('passing IAddressList should create a new form with FormGroup', () => {
        const formGroup = service.createAddressListFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
          }),
        );
      });
    });

    describe('getAddressList', () => {
      it('should return NewAddressList for default AddressList initial value', () => {
        const formGroup = service.createAddressListFormGroup(sampleWithNewData);

        const addressList = service.getAddressList(formGroup) as any;

        expect(addressList).toMatchObject(sampleWithNewData);
      });

      it('should return NewAddressList for empty AddressList initial value', () => {
        const formGroup = service.createAddressListFormGroup();

        const addressList = service.getAddressList(formGroup) as any;

        expect(addressList).toMatchObject({});
      });

      it('should return IAddressList', () => {
        const formGroup = service.createAddressListFormGroup(sampleWithRequiredData);

        const addressList = service.getAddressList(formGroup) as any;

        expect(addressList).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAddressList should not enable id FormControl', () => {
        const formGroup = service.createAddressListFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAddressList should disable id FormControl', () => {
        const formGroup = service.createAddressListFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
