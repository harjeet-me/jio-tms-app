import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAddressList, NewAddressList } from '../address-list.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAddressList for edit and NewAddressListFormGroupInput for create.
 */
type AddressListFormGroupInput = IAddressList | PartialWithRequiredKeyOf<NewAddressList>;

type AddressListFormDefaults = Pick<NewAddressList, 'id'>;

type AddressListFormGroupContent = {
  id: FormControl<IAddressList['id'] | NewAddressList['id']>;
};

export type AddressListFormGroup = FormGroup<AddressListFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AddressListFormService {
  createAddressListFormGroup(addressList: AddressListFormGroupInput = { id: null }): AddressListFormGroup {
    const addressListRawValue = {
      ...this.getFormDefaults(),
      ...addressList,
    };
    return new FormGroup<AddressListFormGroupContent>({
      id: new FormControl(
        { value: addressListRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
    });
  }

  getAddressList(form: AddressListFormGroup): NewAddressList {
    return form.getRawValue() as NewAddressList;
  }

  resetForm(form: AddressListFormGroup, addressList: AddressListFormGroupInput): void {
    const addressListRawValue = { ...this.getFormDefaults(), ...addressList };
    form.reset(
      {
        ...addressListRawValue,
        id: { value: addressListRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AddressListFormDefaults {
    return {
      id: null,
    };
  }
}
