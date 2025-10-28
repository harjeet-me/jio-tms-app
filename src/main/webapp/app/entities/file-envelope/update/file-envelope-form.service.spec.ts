import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../file-envelope.test-samples';

import { FileEnvelopeFormService } from './file-envelope-form.service';

describe('FileEnvelope Form Service', () => {
  let service: FileEnvelopeFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FileEnvelopeFormService);
  });

  describe('Service methods', () => {
    describe('createFileEnvelopeFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createFileEnvelopeFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            desc: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            owner: expect.any(Object),
          }),
        );
      });

      it('passing IFileEnvelope should create a new form with FormGroup', () => {
        const formGroup = service.createFileEnvelopeFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            desc: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            owner: expect.any(Object),
          }),
        );
      });
    });

    describe('getFileEnvelope', () => {
      it('should return NewFileEnvelope for default FileEnvelope initial value', () => {
        const formGroup = service.createFileEnvelopeFormGroup(sampleWithNewData);

        const fileEnvelope = service.getFileEnvelope(formGroup) as any;

        expect(fileEnvelope).toMatchObject(sampleWithNewData);
      });

      it('should return NewFileEnvelope for empty FileEnvelope initial value', () => {
        const formGroup = service.createFileEnvelopeFormGroup();

        const fileEnvelope = service.getFileEnvelope(formGroup) as any;

        expect(fileEnvelope).toMatchObject({});
      });

      it('should return IFileEnvelope', () => {
        const formGroup = service.createFileEnvelopeFormGroup(sampleWithRequiredData);

        const fileEnvelope = service.getFileEnvelope(formGroup) as any;

        expect(fileEnvelope).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IFileEnvelope should not enable id FormControl', () => {
        const formGroup = service.createFileEnvelopeFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewFileEnvelope should disable id FormControl', () => {
        const formGroup = service.createFileEnvelopeFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
