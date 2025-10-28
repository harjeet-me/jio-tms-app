import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDynamicObject, NewDynamicObject } from '../dynamic-object.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDynamicObject for edit and NewDynamicObjectFormGroupInput for create.
 */
type DynamicObjectFormGroupInput = IDynamicObject | PartialWithRequiredKeyOf<NewDynamicObject>;

type DynamicObjectFormDefaults = Pick<NewDynamicObject, 'id'>;

type DynamicObjectFormGroupContent = {
  id: FormControl<IDynamicObject['id'] | NewDynamicObject['id']>;
  dataKey: FormControl<IDynamicObject['dataKey']>;
  dataValue: FormControl<IDynamicObject['dataValue']>;
  valueDataType: FormControl<IDynamicObject['valueDataType']>;
  discrim: FormControl<IDynamicObject['discrim']>;
  dynamicData: FormControl<IDynamicObject['dynamicData']>;
};

export type DynamicObjectFormGroup = FormGroup<DynamicObjectFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DynamicObjectFormService {
  createDynamicObjectFormGroup(dynamicObject: DynamicObjectFormGroupInput = { id: null }): DynamicObjectFormGroup {
    const dynamicObjectRawValue = {
      ...this.getFormDefaults(),
      ...dynamicObject,
    };
    return new FormGroup<DynamicObjectFormGroupContent>({
      id: new FormControl(
        { value: dynamicObjectRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      dataKey: new FormControl(dynamicObjectRawValue.dataKey),
      dataValue: new FormControl(dynamicObjectRawValue.dataValue),
      valueDataType: new FormControl(dynamicObjectRawValue.valueDataType),
      discrim: new FormControl(dynamicObjectRawValue.discrim),
      dynamicData: new FormControl(dynamicObjectRawValue.dynamicData),
    });
  }

  getDynamicObject(form: DynamicObjectFormGroup): IDynamicObject | NewDynamicObject {
    return form.getRawValue() as IDynamicObject | NewDynamicObject;
  }

  resetForm(form: DynamicObjectFormGroup, dynamicObject: DynamicObjectFormGroupInput): void {
    const dynamicObjectRawValue = { ...this.getFormDefaults(), ...dynamicObject };
    form.reset(
      {
        ...dynamicObjectRawValue,
        id: { value: dynamicObjectRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DynamicObjectFormDefaults {
    return {
      id: null,
    };
  }
}
