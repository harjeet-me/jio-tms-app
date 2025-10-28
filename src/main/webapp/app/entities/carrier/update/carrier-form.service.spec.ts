import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../carrier.test-samples';

import { CarrierFormService } from './carrier-form.service';

describe('Carrier Form Service', () => {
  let service: CarrierFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CarrierFormService);
  });

  describe('Service methods', () => {
    describe('createCarrierFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCarrierFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            company: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            contactDesignation: expect.any(Object),
            email: expect.any(Object),
            phoneNumber: expect.any(Object),
            phoneNumberExt: expect.any(Object),
            preffredContactType: expect.any(Object),
            website: expect.any(Object),
            alternateContactPerson: expect.any(Object),
            alternateContactNumber: expect.any(Object),
            alternatePhoneNumberExtention: expect.any(Object),
            alternateContactEmail: expect.any(Object),
            preferredContactTime: expect.any(Object),
            fax: expect.any(Object),
            address: expect.any(Object),
            streetAddress: expect.any(Object),
            city: expect.any(Object),
            stateProvince: expect.any(Object),
            country: expect.any(Object),
            postalCode: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            taxId: expect.any(Object),
            companyLogo: expect.any(Object),
            customerSince: expect.any(Object),
            notes: expect.any(Object),
            contract: expect.any(Object),
            status: expect.any(Object),
            preffredCurrency: expect.any(Object),
            payterms: expect.any(Object),
            timeZone: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            addressList: expect.any(Object),
            contactList: expect.any(Object),
            operInsurance: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });

      it('passing ICarrier should create a new form with FormGroup', () => {
        const formGroup = service.createCarrierFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            company: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            contactDesignation: expect.any(Object),
            email: expect.any(Object),
            phoneNumber: expect.any(Object),
            phoneNumberExt: expect.any(Object),
            preffredContactType: expect.any(Object),
            website: expect.any(Object),
            alternateContactPerson: expect.any(Object),
            alternateContactNumber: expect.any(Object),
            alternatePhoneNumberExtention: expect.any(Object),
            alternateContactEmail: expect.any(Object),
            preferredContactTime: expect.any(Object),
            fax: expect.any(Object),
            address: expect.any(Object),
            streetAddress: expect.any(Object),
            city: expect.any(Object),
            stateProvince: expect.any(Object),
            country: expect.any(Object),
            postalCode: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            taxId: expect.any(Object),
            companyLogo: expect.any(Object),
            customerSince: expect.any(Object),
            notes: expect.any(Object),
            contract: expect.any(Object),
            status: expect.any(Object),
            preffredCurrency: expect.any(Object),
            payterms: expect.any(Object),
            timeZone: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            addressList: expect.any(Object),
            contactList: expect.any(Object),
            operInsurance: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });
    });

    describe('getCarrier', () => {
      it('should return NewCarrier for default Carrier initial value', () => {
        const formGroup = service.createCarrierFormGroup(sampleWithNewData);

        const carrier = service.getCarrier(formGroup) as any;

        expect(carrier).toMatchObject(sampleWithNewData);
      });

      it('should return NewCarrier for empty Carrier initial value', () => {
        const formGroup = service.createCarrierFormGroup();

        const carrier = service.getCarrier(formGroup) as any;

        expect(carrier).toMatchObject({});
      });

      it('should return ICarrier', () => {
        const formGroup = service.createCarrierFormGroup(sampleWithRequiredData);

        const carrier = service.getCarrier(formGroup) as any;

        expect(carrier).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICarrier should not enable id FormControl', () => {
        const formGroup = service.createCarrierFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCarrier should disable id FormControl', () => {
        const formGroup = service.createCarrierFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
