import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IConsignee, NewConsignee } from '../consignee.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IConsignee for edit and NewConsigneeFormGroupInput for create.
 */
type ConsigneeFormGroupInput = IConsignee | PartialWithRequiredKeyOf<NewConsignee>;

type ConsigneeFormDefaults = Pick<NewConsignee, 'id'>;

type ConsigneeFormGroupContent = {
  id: FormControl<IConsignee['id'] | NewConsignee['id']>;
  company: FormControl<IConsignee['company']>;
  address: FormControl<IConsignee['address']>;
  streetAddress: FormControl<IConsignee['streetAddress']>;
  city: FormControl<IConsignee['city']>;
  stateProvince: FormControl<IConsignee['stateProvince']>;
  country: FormControl<IConsignee['country']>;
  postalCode: FormControl<IConsignee['postalCode']>;
  email: FormControl<IConsignee['email']>;
  phoneNumber: FormControl<IConsignee['phoneNumber']>;
  dot: FormControl<IConsignee['dot']>;
  mc: FormControl<IConsignee['mc']>;
  taxId: FormControl<IConsignee['taxId']>;
  dynamicData: FormControl<IConsignee['dynamicData']>;
  auditInfo: FormControl<IConsignee['auditInfo']>;
  discrim: FormControl<IConsignee['discrim']>;
  trip: FormControl<IConsignee['trip']>;
};

export type ConsigneeFormGroup = FormGroup<ConsigneeFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ConsigneeFormService {
  createConsigneeFormGroup(consignee: ConsigneeFormGroupInput = { id: null }): ConsigneeFormGroup {
    const consigneeRawValue = {
      ...this.getFormDefaults(),
      ...consignee,
    };
    return new FormGroup<ConsigneeFormGroupContent>({
      id: new FormControl(
        { value: consigneeRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      company: new FormControl(consigneeRawValue.company),
      address: new FormControl(consigneeRawValue.address),
      streetAddress: new FormControl(consigneeRawValue.streetAddress),
      city: new FormControl(consigneeRawValue.city),
      stateProvince: new FormControl(consigneeRawValue.stateProvince),
      country: new FormControl(consigneeRawValue.country),
      postalCode: new FormControl(consigneeRawValue.postalCode),
      email: new FormControl(consigneeRawValue.email),
      phoneNumber: new FormControl(consigneeRawValue.phoneNumber),
      dot: new FormControl(consigneeRawValue.dot),
      mc: new FormControl(consigneeRawValue.mc),
      taxId: new FormControl(consigneeRawValue.taxId),
      dynamicData: new FormControl(consigneeRawValue.dynamicData),
      auditInfo: new FormControl(consigneeRawValue.auditInfo),
      discrim: new FormControl(consigneeRawValue.discrim),
      trip: new FormControl(consigneeRawValue.trip),
    });
  }

  getConsignee(form: ConsigneeFormGroup): IConsignee | NewConsignee {
    return form.getRawValue() as IConsignee | NewConsignee;
  }

  resetForm(form: ConsigneeFormGroup, consignee: ConsigneeFormGroupInput): void {
    const consigneeRawValue = { ...this.getFormDefaults(), ...consignee };
    form.reset(
      {
        ...consigneeRawValue,
        id: { value: consigneeRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ConsigneeFormDefaults {
    return {
      id: null,
    };
  }
}
