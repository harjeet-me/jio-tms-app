import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ITripStop, NewTripStop } from '../trip-stop.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITripStop for edit and NewTripStopFormGroupInput for create.
 */
type TripStopFormGroupInput = ITripStop | PartialWithRequiredKeyOf<NewTripStop>;

type TripStopFormDefaults = Pick<NewTripStop, 'id'>;

type TripStopFormGroupContent = {
  id: FormControl<ITripStop['id'] | NewTripStop['id']>;
  equipmentNo: FormControl<ITripStop['equipmentNo']>;
  tripType: FormControl<ITripStop['tripType']>;
  pickupDate: FormControl<ITripStop['pickupDate']>;
  dropDate: FormControl<ITripStop['dropDate']>;
  driverInstruction: FormControl<ITripStop['driverInstruction']>;
  driverCharge: FormControl<ITripStop['driverCharge']>;
  dynamicData: FormControl<ITripStop['dynamicData']>;
  auditInfo: FormControl<ITripStop['auditInfo']>;
  discrim: FormControl<ITripStop['discrim']>;
  trip: FormControl<ITripStop['trip']>;
  driver: FormControl<ITripStop['driver']>;
  pickupLocation: FormControl<ITripStop['pickupLocation']>;
  dropLocation: FormControl<ITripStop['dropLocation']>;
};

export type TripStopFormGroup = FormGroup<TripStopFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class TripStopFormService {
  createTripStopFormGroup(tripStop: TripStopFormGroupInput = { id: null }): TripStopFormGroup {
    const tripStopRawValue = {
      ...this.getFormDefaults(),
      ...tripStop,
    };
    return new FormGroup<TripStopFormGroupContent>({
      id: new FormControl(
        { value: tripStopRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      equipmentNo: new FormControl(tripStopRawValue.equipmentNo),
      tripType: new FormControl(tripStopRawValue.tripType),
      pickupDate: new FormControl(tripStopRawValue.pickupDate),
      dropDate: new FormControl(tripStopRawValue.dropDate),
      driverInstruction: new FormControl(tripStopRawValue.driverInstruction),
      driverCharge: new FormControl(tripStopRawValue.driverCharge),
      dynamicData: new FormControl(tripStopRawValue.dynamicData),
      auditInfo: new FormControl(tripStopRawValue.auditInfo),
      discrim: new FormControl(tripStopRawValue.discrim),
      trip: new FormControl(tripStopRawValue.trip),
      driver: new FormControl(tripStopRawValue.driver),
      pickupLocation: new FormControl(tripStopRawValue.pickupLocation),
      dropLocation: new FormControl(tripStopRawValue.dropLocation),
    });
  }

  getTripStop(form: TripStopFormGroup): ITripStop | NewTripStop {
    return form.getRawValue() as ITripStop | NewTripStop;
  }

  resetForm(form: TripStopFormGroup, tripStop: TripStopFormGroupInput): void {
    const tripStopRawValue = { ...this.getFormDefaults(), ...tripStop };
    form.reset(
      {
        ...tripStopRawValue,
        id: { value: tripStopRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): TripStopFormDefaults {
    return {
      id: null,
    };
  }
}
