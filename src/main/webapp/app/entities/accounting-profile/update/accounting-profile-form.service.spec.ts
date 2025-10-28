import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../accounting-profile.test-samples';

import { AccountingProfileFormService } from './accounting-profile-form.service';

describe('AccountingProfile Form Service', () => {
  let service: AccountingProfileFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AccountingProfileFormService);
  });

  describe('Service methods', () => {
    describe('createAccountingProfileFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAccountingProfileFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            type: expect.any(Object),
            name: expect.any(Object),
            company: expect.any(Object),
            address: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            balance: expect.any(Object),
            over30: expect.any(Object),
            over60: expect.any(Object),
            over90: expect.any(Object),
            profile: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });

      it('passing IAccountingProfile should create a new form with FormGroup', () => {
        const formGroup = service.createAccountingProfileFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            type: expect.any(Object),
            name: expect.any(Object),
            company: expect.any(Object),
            address: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            balance: expect.any(Object),
            over30: expect.any(Object),
            over60: expect.any(Object),
            over90: expect.any(Object),
            profile: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });
    });

    describe('getAccountingProfile', () => {
      it('should return NewAccountingProfile for default AccountingProfile initial value', () => {
        const formGroup = service.createAccountingProfileFormGroup(sampleWithNewData);

        const accountingProfile = service.getAccountingProfile(formGroup) as any;

        expect(accountingProfile).toMatchObject(sampleWithNewData);
      });

      it('should return NewAccountingProfile for empty AccountingProfile initial value', () => {
        const formGroup = service.createAccountingProfileFormGroup();

        const accountingProfile = service.getAccountingProfile(formGroup) as any;

        expect(accountingProfile).toMatchObject({});
      });

      it('should return IAccountingProfile', () => {
        const formGroup = service.createAccountingProfileFormGroup(sampleWithRequiredData);

        const accountingProfile = service.getAccountingProfile(formGroup) as any;

        expect(accountingProfile).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAccountingProfile should not enable id FormControl', () => {
        const formGroup = service.createAccountingProfileFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAccountingProfile should disable id FormControl', () => {
        const formGroup = service.createAccountingProfileFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
