import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../company-profile.test-samples';

import { CompanyProfileFormService } from './company-profile-form.service';

describe('CompanyProfile Form Service', () => {
  let service: CompanyProfileFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CompanyProfileFormService);
  });

  describe('Service methods', () => {
    describe('createCompanyProfileFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCompanyProfileFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            active: expect.any(Object),
            company: expect.any(Object),
            address: expect.any(Object),
            streetAddress: expect.any(Object),
            city: expect.any(Object),
            stateProvince: expect.any(Object),
            country: expect.any(Object),
            postalCode: expect.any(Object),
            email: expect.any(Object),
            website: expect.any(Object),
            phoneNumber: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            companyLogo: expect.any(Object),
            profileStatus: expect.any(Object),
            preffredCurrency: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });

      it('passing ICompanyProfile should create a new form with FormGroup', () => {
        const formGroup = service.createCompanyProfileFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            active: expect.any(Object),
            company: expect.any(Object),
            address: expect.any(Object),
            streetAddress: expect.any(Object),
            city: expect.any(Object),
            stateProvince: expect.any(Object),
            country: expect.any(Object),
            postalCode: expect.any(Object),
            email: expect.any(Object),
            website: expect.any(Object),
            phoneNumber: expect.any(Object),
            dot: expect.any(Object),
            mc: expect.any(Object),
            companyLogo: expect.any(Object),
            profileStatus: expect.any(Object),
            preffredCurrency: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });
    });

    describe('getCompanyProfile', () => {
      it('should return NewCompanyProfile for default CompanyProfile initial value', () => {
        const formGroup = service.createCompanyProfileFormGroup(sampleWithNewData);

        const companyProfile = service.getCompanyProfile(formGroup) as any;

        expect(companyProfile).toMatchObject(sampleWithNewData);
      });

      it('should return NewCompanyProfile for empty CompanyProfile initial value', () => {
        const formGroup = service.createCompanyProfileFormGroup();

        const companyProfile = service.getCompanyProfile(formGroup) as any;

        expect(companyProfile).toMatchObject({});
      });

      it('should return ICompanyProfile', () => {
        const formGroup = service.createCompanyProfileFormGroup(sampleWithRequiredData);

        const companyProfile = service.getCompanyProfile(formGroup) as any;

        expect(companyProfile).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICompanyProfile should not enable id FormControl', () => {
        const formGroup = service.createCompanyProfileFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCompanyProfile should disable id FormControl', () => {
        const formGroup = service.createCompanyProfileFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
