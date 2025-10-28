import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IFileSystem, NewFileSystem } from '../file-system.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IFileSystem for edit and NewFileSystemFormGroupInput for create.
 */
type FileSystemFormGroupInput = IFileSystem | PartialWithRequiredKeyOf<NewFileSystem>;

type FileSystemFormDefaults = Pick<NewFileSystem, 'id' | 'ext'>;

type FileSystemFormGroupContent = {
  id: FormControl<IFileSystem['id'] | NewFileSystem['id']>;
  name: FormControl<IFileSystem['name']>;
  data: FormControl<IFileSystem['data']>;
  dataContentType: FormControl<IFileSystem['dataContentType']>;
  ext: FormControl<IFileSystem['ext']>;
  extDirctory: FormControl<IFileSystem['extDirctory']>;
  url: FormControl<IFileSystem['url']>;
  dynamicData: FormControl<IFileSystem['dynamicData']>;
  auditInfo: FormControl<IFileSystem['auditInfo']>;
  discrim: FormControl<IFileSystem['discrim']>;
  fileEnvelope: FormControl<IFileSystem['fileEnvelope']>;
};

export type FileSystemFormGroup = FormGroup<FileSystemFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class FileSystemFormService {
  createFileSystemFormGroup(fileSystem: FileSystemFormGroupInput = { id: null }): FileSystemFormGroup {
    const fileSystemRawValue = {
      ...this.getFormDefaults(),
      ...fileSystem,
    };
    return new FormGroup<FileSystemFormGroupContent>({
      id: new FormControl(
        { value: fileSystemRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(fileSystemRawValue.name),
      data: new FormControl(fileSystemRawValue.data),
      dataContentType: new FormControl(fileSystemRawValue.dataContentType),
      ext: new FormControl(fileSystemRawValue.ext),
      extDirctory: new FormControl(fileSystemRawValue.extDirctory),
      url: new FormControl(fileSystemRawValue.url),
      dynamicData: new FormControl(fileSystemRawValue.dynamicData),
      auditInfo: new FormControl(fileSystemRawValue.auditInfo),
      discrim: new FormControl(fileSystemRawValue.discrim),
      fileEnvelope: new FormControl(fileSystemRawValue.fileEnvelope),
    });
  }

  getFileSystem(form: FileSystemFormGroup): IFileSystem | NewFileSystem {
    return form.getRawValue() as IFileSystem | NewFileSystem;
  }

  resetForm(form: FileSystemFormGroup, fileSystem: FileSystemFormGroupInput): void {
    const fileSystemRawValue = { ...this.getFormDefaults(), ...fileSystem };
    form.reset(
      {
        ...fileSystemRawValue,
        id: { value: fileSystemRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): FileSystemFormDefaults {
    return {
      id: null,
      ext: false,
    };
  }
}
