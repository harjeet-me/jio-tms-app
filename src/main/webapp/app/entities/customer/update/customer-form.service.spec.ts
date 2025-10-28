import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../customer.test-samples';

import { CustomerFormService } from './customer-form.service';

describe('Customer Form Service', () => {
  let service: CustomerFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CustomerFormService);
  });

  describe('Service methods', () => {
    describe('createCustomerFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCustomerFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            company: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            designation: expect.any(Object),
            email: expect.any(Object),
            website: expect.any(Object),
            phoneNumber: expect.any(Object),
            phoneNumberExt: expect.any(Object),
            preffredContactType: expect.any(Object),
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
            conversation: expect.any(Object),
            files: expect.any(Object),
            discrim: expect.any(Object),
            charges: expect.any(Object),
          }),
        );
      });

      it('passing ICustomer should create a new form with FormGroup', () => {
        const formGroup = service.createCustomerFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            company: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            designation: expect.any(Object),
            email: expect.any(Object),
            website: expect.any(Object),
            phoneNumber: expect.any(Object),
            phoneNumberExt: expect.any(Object),
            preffredContactType: expect.any(Object),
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
            conversation: expect.any(Object),
            files: expect.any(Object),
            discrim: expect.any(Object),
            charges: expect.any(Object),
          }),
        );
      });
    });

    describe('getCustomer', () => {
      it('should return NewCustomer for default Customer initial value', () => {
        const formGroup = service.createCustomerFormGroup(sampleWithNewData);

        const customer = service.getCustomer(formGroup) as any;

        expect(customer).toMatchObject(sampleWithNewData);
      });

      it('should return NewCustomer for empty Customer initial value', () => {
        const formGroup = service.createCustomerFormGroup();

        const customer = service.getCustomer(formGroup) as any;

        expect(customer).toMatchObject({});
      });

      it('should return ICustomer', () => {
        const formGroup = service.createCustomerFormGroup(sampleWithRequiredData);

        const customer = service.getCustomer(formGroup) as any;

        expect(customer).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICustomer should not enable id FormControl', () => {
        const formGroup = service.createCustomerFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCustomer should disable id FormControl', () => {
        const formGroup = service.createCustomerFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
