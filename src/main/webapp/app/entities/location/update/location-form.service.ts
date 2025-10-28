import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ILocation, NewLocation } from '../location.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ILocation for edit and NewLocationFormGroupInput for create.
 */
type LocationFormGroupInput = ILocation | PartialWithRequiredKeyOf<NewLocation>;

type LocationFormDefaults = Pick<NewLocation, 'id'>;

type LocationFormGroupContent = {
  id: FormControl<ILocation['id'] | NewLocation['id']>;
  company: FormControl<ILocation['company']>;
  address: FormControl<ILocation['address']>;
  streetAddress: FormControl<ILocation['streetAddress']>;
  city: FormControl<ILocation['city']>;
  stateProvince: FormControl<ILocation['stateProvince']>;
  country: FormControl<ILocation['country']>;
  postalCode: FormControl<ILocation['postalCode']>;
  latitude: FormControl<ILocation['latitude']>;
  longitude: FormControl<ILocation['longitude']>;
  addressType: FormControl<ILocation['addressType']>;
  validFor: FormControl<ILocation['validFor']>;
  dynamicData: FormControl<ILocation['dynamicData']>;
  auditInfo: FormControl<ILocation['auditInfo']>;
  discrim: FormControl<ILocation['discrim']>;
  addressList: FormControl<ILocation['addressList']>;
};

export type LocationFormGroup = FormGroup<LocationFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class LocationFormService {
  createLocationFormGroup(location: LocationFormGroupInput = { id: null }): LocationFormGroup {
    const locationRawValue = {
      ...this.getFormDefaults(),
      ...location,
    };
    return new FormGroup<LocationFormGroupContent>({
      id: new FormControl(
        { value: locationRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      company: new FormControl(locationRawValue.company),
      address: new FormControl(locationRawValue.address),
      streetAddress: new FormControl(locationRawValue.streetAddress),
      city: new FormControl(locationRawValue.city),
      stateProvince: new FormControl(locationRawValue.stateProvince),
      country: new FormControl(locationRawValue.country),
      postalCode: new FormControl(locationRawValue.postalCode),
      latitude: new FormControl(locationRawValue.latitude),
      longitude: new FormControl(locationRawValue.longitude),
      addressType: new FormControl(locationRawValue.addressType),
      validFor: new FormControl(locationRawValue.validFor),
      dynamicData: new FormControl(locationRawValue.dynamicData),
      auditInfo: new FormControl(locationRawValue.auditInfo),
      discrim: new FormControl(locationRawValue.discrim),
      addressList: new FormControl(locationRawValue.addressList),
    });
  }

  getLocation(form: LocationFormGroup): ILocation | NewLocation {
    return form.getRawValue() as ILocation | NewLocation;
  }

  resetForm(form: LocationFormGroup, location: LocationFormGroupInput): void {
    const locationRawValue = { ...this.getFormDefaults(), ...location };
    form.reset(
      {
        ...locationRawValue,
        id: { value: locationRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): LocationFormDefaults {
    return {
      id: null,
    };
  }
}
