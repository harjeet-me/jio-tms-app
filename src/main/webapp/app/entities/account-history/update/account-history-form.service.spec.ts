import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../account-history.test-samples';

import { AccountHistoryFormService } from './account-history-form.service';

describe('AccountHistory Form Service', () => {
  let service: AccountHistoryFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AccountHistoryFormService);
  });

  describe('Service methods', () => {
    describe('createAccountHistoryFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAccountHistoryFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            enityName: expect.any(Object),
            entityLink: expect.any(Object),
            action: expect.any(Object),
          }),
        );
      });

      it('passing IAccountHistory should create a new form with FormGroup', () => {
        const formGroup = service.createAccountHistoryFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            enityName: expect.any(Object),
            entityLink: expect.any(Object),
            action: expect.any(Object),
          }),
        );
      });
    });

    describe('getAccountHistory', () => {
      it('should return NewAccountHistory for default AccountHistory initial value', () => {
        const formGroup = service.createAccountHistoryFormGroup(sampleWithNewData);

        const accountHistory = service.getAccountHistory(formGroup) as any;

        expect(accountHistory).toMatchObject(sampleWithNewData);
      });

      it('should return NewAccountHistory for empty AccountHistory initial value', () => {
        const formGroup = service.createAccountHistoryFormGroup();

        const accountHistory = service.getAccountHistory(formGroup) as any;

        expect(accountHistory).toMatchObject({});
      });

      it('should return IAccountHistory', () => {
        const formGroup = service.createAccountHistoryFormGroup(sampleWithRequiredData);

        const accountHistory = service.getAccountHistory(formGroup) as any;

        expect(accountHistory).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAccountHistory should not enable id FormControl', () => {
        const formGroup = service.createAccountHistoryFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAccountHistory should disable id FormControl', () => {
        const formGroup = service.createAccountHistoryFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
