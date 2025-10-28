import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../audit-info.test-samples';

import { AuditInfoFormService } from './audit-info-form.service';

describe('AuditInfo Form Service', () => {
  let service: AuditInfoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AuditInfoFormService);
  });

  describe('Service methods', () => {
    describe('createAuditInfoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAuditInfoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
          }),
        );
      });

      it('passing IAuditInfo should create a new form with FormGroup', () => {
        const formGroup = service.createAuditInfoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getAuditInfo', () => {
      it('should return NewAuditInfo for default AuditInfo initial value', () => {
        const formGroup = service.createAuditInfoFormGroup(sampleWithNewData);

        const auditInfo = service.getAuditInfo(formGroup) as any;

        expect(auditInfo).toMatchObject(sampleWithNewData);
      });

      it('should return NewAuditInfo for empty AuditInfo initial value', () => {
        const formGroup = service.createAuditInfoFormGroup();

        const auditInfo = service.getAuditInfo(formGroup) as any;

        expect(auditInfo).toMatchObject({});
      });

      it('should return IAuditInfo', () => {
        const formGroup = service.createAuditInfoFormGroup(sampleWithRequiredData);

        const auditInfo = service.getAuditInfo(formGroup) as any;

        expect(auditInfo).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAuditInfo should not enable id FormControl', () => {
        const formGroup = service.createAuditInfoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAuditInfo should disable id FormControl', () => {
        const formGroup = service.createAuditInfoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
