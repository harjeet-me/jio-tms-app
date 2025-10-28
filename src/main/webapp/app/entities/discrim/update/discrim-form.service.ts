import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDiscrim, NewDiscrim } from '../discrim.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDiscrim for edit and NewDiscrimFormGroupInput for create.
 */
type DiscrimFormGroupInput = IDiscrim | PartialWithRequiredKeyOf<NewDiscrim>;

type DiscrimFormDefaults = Pick<NewDiscrim, 'id'>;

type DiscrimFormGroupContent = {
  id: FormControl<IDiscrim['id'] | NewDiscrim['id']>;
  name: FormControl<IDiscrim['name']>;
};

export type DiscrimFormGroup = FormGroup<DiscrimFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DiscrimFormService {
  createDiscrimFormGroup(discrim: DiscrimFormGroupInput = { id: null }): DiscrimFormGroup {
    const discrimRawValue = {
      ...this.getFormDefaults(),
      ...discrim,
    };
    return new FormGroup<DiscrimFormGroupContent>({
      id: new FormControl(
        { value: discrimRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(discrimRawValue.name),
    });
  }

  getDiscrim(form: DiscrimFormGroup): IDiscrim | NewDiscrim {
    return form.getRawValue() as IDiscrim | NewDiscrim;
  }

  resetForm(form: DiscrimFormGroup, discrim: DiscrimFormGroupInput): void {
    const discrimRawValue = { ...this.getFormDefaults(), ...discrim };
    form.reset(
      {
        ...discrimRawValue,
        id: { value: discrimRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DiscrimFormDefaults {
    return {
      id: null,
    };
  }
}
