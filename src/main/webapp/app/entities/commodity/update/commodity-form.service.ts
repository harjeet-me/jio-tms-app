import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ICommodity, NewCommodity } from '../commodity.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICommodity for edit and NewCommodityFormGroupInput for create.
 */
type CommodityFormGroupInput = ICommodity | PartialWithRequiredKeyOf<NewCommodity>;

type CommodityFormDefaults = Pick<NewCommodity, 'id'>;

type CommodityFormGroupContent = {
  id: FormControl<ICommodity['id'] | NewCommodity['id']>;
  weight: FormControl<ICommodity['weight']>;
  loadValue: FormControl<ICommodity['loadValue']>;
};

export type CommodityFormGroup = FormGroup<CommodityFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CommodityFormService {
  createCommodityFormGroup(commodity: CommodityFormGroupInput = { id: null }): CommodityFormGroup {
    const commodityRawValue = {
      ...this.getFormDefaults(),
      ...commodity,
    };
    return new FormGroup<CommodityFormGroupContent>({
      id: new FormControl(
        { value: commodityRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      weight: new FormControl(commodityRawValue.weight),
      loadValue: new FormControl(commodityRawValue.loadValue),
    });
  }

  getCommodity(form: CommodityFormGroup): ICommodity | NewCommodity {
    return form.getRawValue() as ICommodity | NewCommodity;
  }

  resetForm(form: CommodityFormGroup, commodity: CommodityFormGroupInput): void {
    const commodityRawValue = { ...this.getFormDefaults(), ...commodity };
    form.reset(
      {
        ...commodityRawValue,
        id: { value: commodityRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): CommodityFormDefaults {
    return {
      id: null,
    };
  }
}
