import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IFileEnvelope, NewFileEnvelope } from '../file-envelope.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IFileEnvelope for edit and NewFileEnvelopeFormGroupInput for create.
 */
type FileEnvelopeFormGroupInput = IFileEnvelope | PartialWithRequiredKeyOf<NewFileEnvelope>;

type FileEnvelopeFormDefaults = Pick<NewFileEnvelope, 'id'>;

type FileEnvelopeFormGroupContent = {
  id: FormControl<IFileEnvelope['id'] | NewFileEnvelope['id']>;
  name: FormControl<IFileEnvelope['name']>;
  desc: FormControl<IFileEnvelope['desc']>;
  dynamicData: FormControl<IFileEnvelope['dynamicData']>;
  auditInfo: FormControl<IFileEnvelope['auditInfo']>;
  discrim: FormControl<IFileEnvelope['discrim']>;
  owner: FormControl<IFileEnvelope['owner']>;
};

export type FileEnvelopeFormGroup = FormGroup<FileEnvelopeFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class FileEnvelopeFormService {
  createFileEnvelopeFormGroup(fileEnvelope: FileEnvelopeFormGroupInput = { id: null }): FileEnvelopeFormGroup {
    const fileEnvelopeRawValue = {
      ...this.getFormDefaults(),
      ...fileEnvelope,
    };
    return new FormGroup<FileEnvelopeFormGroupContent>({
      id: new FormControl(
        { value: fileEnvelopeRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(fileEnvelopeRawValue.name),
      desc: new FormControl(fileEnvelopeRawValue.desc),
      dynamicData: new FormControl(fileEnvelopeRawValue.dynamicData),
      auditInfo: new FormControl(fileEnvelopeRawValue.auditInfo),
      discrim: new FormControl(fileEnvelopeRawValue.discrim),
      owner: new FormControl(fileEnvelopeRawValue.owner),
    });
  }

  getFileEnvelope(form: FileEnvelopeFormGroup): IFileEnvelope | NewFileEnvelope {
    return form.getRawValue() as IFileEnvelope | NewFileEnvelope;
  }

  resetForm(form: FileEnvelopeFormGroup, fileEnvelope: FileEnvelopeFormGroupInput): void {
    const fileEnvelopeRawValue = { ...this.getFormDefaults(), ...fileEnvelope };
    form.reset(
      {
        ...fileEnvelopeRawValue,
        id: { value: fileEnvelopeRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): FileEnvelopeFormDefaults {
    return {
      id: null,
    };
  }
}
