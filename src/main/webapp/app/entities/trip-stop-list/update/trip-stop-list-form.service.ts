import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ITripStopList, NewTripStopList } from '../trip-stop-list.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITripStopList for edit and NewTripStopListFormGroupInput for create.
 */
type TripStopListFormGroupInput = ITripStopList | PartialWithRequiredKeyOf<NewTripStopList>;

type TripStopListFormDefaults = Pick<NewTripStopList, 'id'>;

type TripStopListFormGroupContent = {
  id: FormControl<ITripStopList['id'] | NewTripStopList['id']>;
};

export type TripStopListFormGroup = FormGroup<TripStopListFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class TripStopListFormService {
  createTripStopListFormGroup(tripStopList: TripStopListFormGroupInput = { id: null }): TripStopListFormGroup {
    const tripStopListRawValue = {
      ...this.getFormDefaults(),
      ...tripStopList,
    };
    return new FormGroup<TripStopListFormGroupContent>({
      id: new FormControl(
        { value: tripStopListRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
    });
  }

  getTripStopList(form: TripStopListFormGroup): NewTripStopList {
    return form.getRawValue() as NewTripStopList;
  }

  resetForm(form: TripStopListFormGroup, tripStopList: TripStopListFormGroupInput): void {
    const tripStopListRawValue = { ...this.getFormDefaults(), ...tripStopList };
    form.reset(
      {
        ...tripStopListRawValue,
        id: { value: tripStopListRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): TripStopListFormDefaults {
    return {
      id: null,
    };
  }
}
