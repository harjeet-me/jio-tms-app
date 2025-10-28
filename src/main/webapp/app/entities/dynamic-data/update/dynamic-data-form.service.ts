import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDynamicData, NewDynamicData } from '../dynamic-data.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDynamicData for edit and NewDynamicDataFormGroupInput for create.
 */
type DynamicDataFormGroupInput = IDynamicData | PartialWithRequiredKeyOf<NewDynamicData>;

type DynamicDataFormDefaults = Pick<NewDynamicData, 'id'>;

type DynamicDataFormGroupContent = {
  id: FormControl<IDynamicData['id'] | NewDynamicData['id']>;
  desc: FormControl<IDynamicData['desc']>;
  auditInfo: FormControl<IDynamicData['auditInfo']>;
  discrim: FormControl<IDynamicData['discrim']>;
};

export type DynamicDataFormGroup = FormGroup<DynamicDataFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DynamicDataFormService {
  createDynamicDataFormGroup(dynamicData: DynamicDataFormGroupInput = { id: null }): DynamicDataFormGroup {
    const dynamicDataRawValue = {
      ...this.getFormDefaults(),
      ...dynamicData,
    };
    return new FormGroup<DynamicDataFormGroupContent>({
      id: new FormControl(
        { value: dynamicDataRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      desc: new FormControl(dynamicDataRawValue.desc),
      auditInfo: new FormControl(dynamicDataRawValue.auditInfo),
      discrim: new FormControl(dynamicDataRawValue.discrim),
    });
  }

  getDynamicData(form: DynamicDataFormGroup): IDynamicData | NewDynamicData {
    return form.getRawValue() as IDynamicData | NewDynamicData;
  }

  resetForm(form: DynamicDataFormGroup, dynamicData: DynamicDataFormGroupInput): void {
    const dynamicDataRawValue = { ...this.getFormDefaults(), ...dynamicData };
    form.reset(
      {
        ...dynamicDataRawValue,
        id: { value: dynamicDataRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DynamicDataFormDefaults {
    return {
      id: null,
    };
  }
}
