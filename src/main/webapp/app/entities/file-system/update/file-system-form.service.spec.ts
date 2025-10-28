import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../file-system.test-samples';

import { FileSystemFormService } from './file-system-form.service';

describe('FileSystem Form Service', () => {
  let service: FileSystemFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FileSystemFormService);
  });

  describe('Service methods', () => {
    describe('createFileSystemFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createFileSystemFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            data: expect.any(Object),
            ext: expect.any(Object),
            extDirctory: expect.any(Object),
            url: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            fileEnvelope: expect.any(Object),
          }),
        );
      });

      it('passing IFileSystem should create a new form with FormGroup', () => {
        const formGroup = service.createFileSystemFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            data: expect.any(Object),
            ext: expect.any(Object),
            extDirctory: expect.any(Object),
            url: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
            fileEnvelope: expect.any(Object),
          }),
        );
      });
    });

    describe('getFileSystem', () => {
      it('should return NewFileSystem for default FileSystem initial value', () => {
        const formGroup = service.createFileSystemFormGroup(sampleWithNewData);

        const fileSystem = service.getFileSystem(formGroup) as any;

        expect(fileSystem).toMatchObject(sampleWithNewData);
      });

      it('should return NewFileSystem for empty FileSystem initial value', () => {
        const formGroup = service.createFileSystemFormGroup();

        const fileSystem = service.getFileSystem(formGroup) as any;

        expect(fileSystem).toMatchObject({});
      });

      it('should return IFileSystem', () => {
        const formGroup = service.createFileSystemFormGroup(sampleWithRequiredData);

        const fileSystem = service.getFileSystem(formGroup) as any;

        expect(fileSystem).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IFileSystem should not enable id FormControl', () => {
        const formGroup = service.createFileSystemFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewFileSystem should disable id FormControl', () => {
        const formGroup = service.createFileSystemFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
