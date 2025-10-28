import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ITrip, NewTrip } from '../trip.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITrip for edit and NewTripFormGroupInput for create.
 */
type TripFormGroupInput = ITrip | PartialWithRequiredKeyOf<NewTrip>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ITrip | NewTrip> = Omit<T, 'chasisInTime'> & {
  chasisInTime?: string | null;
};

type TripFormRawValue = FormValueOf<ITrip>;

type NewTripFormRawValue = FormValueOf<NewTrip>;

type TripFormDefaults = Pick<NewTrip, 'id' | 'chasisInTime' | 'hazmat' | 'refrigerated' | 'liftgate' | 'autoGenerateInvoice'>;

type TripFormGroupContent = {
  id: FormControl<TripFormRawValue['id'] | NewTrip['id']>;
  customTripNumber: FormControl<TripFormRawValue['customTripNumber']>;
  description: FormControl<TripFormRawValue['description']>;
  shipmentNumber: FormControl<TripFormRawValue['shipmentNumber']>;
  orderNumber: FormControl<TripFormRawValue['orderNumber']>;
  weight: FormControl<TripFormRawValue['weight']>;
  loadValue: FormControl<TripFormRawValue['loadValue']>;
  bol: FormControl<TripFormRawValue['bol']>;
  currentLocation: FormControl<TripFormRawValue['currentLocation']>;
  status: FormControl<TripFormRawValue['status']>;
  detention: FormControl<TripFormRawValue['detention']>;
  chasisInTime: FormControl<TripFormRawValue['chasisInTime']>;
  hazmat: FormControl<TripFormRawValue['hazmat']>;
  refrigerated: FormControl<TripFormRawValue['refrigerated']>;
  liftgate: FormControl<TripFormRawValue['liftgate']>;
  recievedBy: FormControl<TripFormRawValue['recievedBy']>;
  coveredBy: FormControl<TripFormRawValue['coveredBy']>;
  loadType: FormControl<TripFormRawValue['loadType']>;
  containerSize: FormControl<TripFormRawValue['containerSize']>;
  noOfContainer: FormControl<TripFormRawValue['noOfContainer']>;
  comments: FormControl<TripFormRawValue['comments']>;
  autoGenerateInvoice: FormControl<TripFormRawValue['autoGenerateInvoice']>;
  dynamicData: FormControl<TripFormRawValue['dynamicData']>;
  auditInfo: FormControl<TripFormRawValue['auditInfo']>;
  commodity: FormControl<TripFormRawValue['commodity']>;
  conversation: FormControl<TripFormRawValue['conversation']>;
  files: FormControl<TripFormRawValue['files']>;
  discrim: FormControl<TripFormRawValue['discrim']>;
  carrier: FormControl<TripFormRawValue['carrier']>;
  customer: FormControl<TripFormRawValue['customer']>;
  equipment: FormControl<TripFormRawValue['equipment']>;
};

export type TripFormGroup = FormGroup<TripFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class TripFormService {
  createTripFormGroup(trip: TripFormGroupInput = { id: null }): TripFormGroup {
    const tripRawValue = this.convertTripToTripRawValue({
      ...this.getFormDefaults(),
      ...trip,
    });
    return new FormGroup<TripFormGroupContent>({
      id: new FormControl(
        { value: tripRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      customTripNumber: new FormControl(tripRawValue.customTripNumber),
      description: new FormControl(tripRawValue.description),
      shipmentNumber: new FormControl(tripRawValue.shipmentNumber),
      orderNumber: new FormControl(tripRawValue.orderNumber),
      weight: new FormControl(tripRawValue.weight),
      loadValue: new FormControl(tripRawValue.loadValue),
      bol: new FormControl(tripRawValue.bol),
      currentLocation: new FormControl(tripRawValue.currentLocation),
      status: new FormControl(tripRawValue.status),
      detention: new FormControl(tripRawValue.detention),
      chasisInTime: new FormControl(tripRawValue.chasisInTime),
      hazmat: new FormControl(tripRawValue.hazmat),
      refrigerated: new FormControl(tripRawValue.refrigerated),
      liftgate: new FormControl(tripRawValue.liftgate),
      recievedBy: new FormControl(tripRawValue.recievedBy),
      coveredBy: new FormControl(tripRawValue.coveredBy),
      loadType: new FormControl(tripRawValue.loadType),
      containerSize: new FormControl(tripRawValue.containerSize),
      noOfContainer: new FormControl(tripRawValue.noOfContainer),
      comments: new FormControl(tripRawValue.comments),
      autoGenerateInvoice: new FormControl(tripRawValue.autoGenerateInvoice),
      dynamicData: new FormControl(tripRawValue.dynamicData),
      auditInfo: new FormControl(tripRawValue.auditInfo),
      commodity: new FormControl(tripRawValue.commodity),
      conversation: new FormControl(tripRawValue.conversation),
      files: new FormControl(tripRawValue.files),
      discrim: new FormControl(tripRawValue.discrim),
      carrier: new FormControl(tripRawValue.carrier),
      customer: new FormControl(tripRawValue.customer),
      equipment: new FormControl(tripRawValue.equipment),
    });
  }

  getTrip(form: TripFormGroup): ITrip | NewTrip {
    return this.convertTripRawValueToTrip(form.getRawValue() as TripFormRawValue | NewTripFormRawValue);
  }

  resetForm(form: TripFormGroup, trip: TripFormGroupInput): void {
    const tripRawValue = this.convertTripToTripRawValue({ ...this.getFormDefaults(), ...trip });
    form.reset(
      {
        ...tripRawValue,
        id: { value: tripRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): TripFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      chasisInTime: currentTime,
      hazmat: false,
      refrigerated: false,
      liftgate: false,
      autoGenerateInvoice: false,
    };
  }

  private convertTripRawValueToTrip(rawTrip: TripFormRawValue | NewTripFormRawValue): ITrip | NewTrip {
    return {
      ...rawTrip,
      chasisInTime: dayjs(rawTrip.chasisInTime, DATE_TIME_FORMAT),
    };
  }

  private convertTripToTripRawValue(
    trip: ITrip | (Partial<NewTrip> & TripFormDefaults),
  ): TripFormRawValue | PartialWithRequiredKeyOf<NewTripFormRawValue> {
    return {
      ...trip,
      chasisInTime: trip.chasisInTime ? trip.chasisInTime.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
