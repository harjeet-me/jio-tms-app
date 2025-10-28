import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IShipper, NewShipper } from '../shipper.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IShipper for edit and NewShipperFormGroupInput for create.
 */
type ShipperFormGroupInput = IShipper | PartialWithRequiredKeyOf<NewShipper>;

type ShipperFormDefaults = Pick<NewShipper, 'id'>;

type ShipperFormGroupContent = {
  id: FormControl<IShipper['id'] | NewShipper['id']>;
  company: FormControl<IShipper['company']>;
  address: FormControl<IShipper['address']>;
  streetAddress: FormControl<IShipper['streetAddress']>;
  city: FormControl<IShipper['city']>;
  stateProvince: FormControl<IShipper['stateProvince']>;
  country: FormControl<IShipper['country']>;
  postalCode: FormControl<IShipper['postalCode']>;
  email: FormControl<IShipper['email']>;
  phone: FormControl<IShipper['phone']>;
  dot: FormControl<IShipper['dot']>;
  mc: FormControl<IShipper['mc']>;
  taxId: FormControl<IShipper['taxId']>;
  shippingNotes: FormControl<IShipper['shippingNotes']>;
  appointment: FormControl<IShipper['appointment']>;
  status: FormControl<IShipper['status']>;
  dynamicData: FormControl<IShipper['dynamicData']>;
  auditInfo: FormControl<IShipper['auditInfo']>;
  discrim: FormControl<IShipper['discrim']>;
  trip: FormControl<IShipper['trip']>;
};

export type ShipperFormGroup = FormGroup<ShipperFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ShipperFormService {
  createShipperFormGroup(shipper: ShipperFormGroupInput = { id: null }): ShipperFormGroup {
    const shipperRawValue = {
      ...this.getFormDefaults(),
      ...shipper,
    };
    return new FormGroup<ShipperFormGroupContent>({
      id: new FormControl(
        { value: shipperRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      company: new FormControl(shipperRawValue.company),
      address: new FormControl(shipperRawValue.address),
      streetAddress: new FormControl(shipperRawValue.streetAddress),
      city: new FormControl(shipperRawValue.city),
      stateProvince: new FormControl(shipperRawValue.stateProvince),
      country: new FormControl(shipperRawValue.country),
      postalCode: new FormControl(shipperRawValue.postalCode),
      email: new FormControl(shipperRawValue.email),
      phone: new FormControl(shipperRawValue.phone),
      dot: new FormControl(shipperRawValue.dot),
      mc: new FormControl(shipperRawValue.mc),
      taxId: new FormControl(shipperRawValue.taxId),
      shippingNotes: new FormControl(shipperRawValue.shippingNotes),
      appointment: new FormControl(shipperRawValue.appointment),
      status: new FormControl(shipperRawValue.status),
      dynamicData: new FormControl(shipperRawValue.dynamicData),
      auditInfo: new FormControl(shipperRawValue.auditInfo),
      discrim: new FormControl(shipperRawValue.discrim),
      trip: new FormControl(shipperRawValue.trip),
    });
  }

  getShipper(form: ShipperFormGroup): IShipper | NewShipper {
    return form.getRawValue() as IShipper | NewShipper;
  }

  resetForm(form: ShipperFormGroup, shipper: ShipperFormGroupInput): void {
    const shipperRawValue = { ...this.getFormDefaults(), ...shipper };
    form.reset(
      {
        ...shipperRawValue,
        id: { value: shipperRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ShipperFormDefaults {
    return {
      id: null,
    };
  }
}
