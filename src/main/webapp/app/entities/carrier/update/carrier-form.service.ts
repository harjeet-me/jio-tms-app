import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ICarrier, NewCarrier } from '../carrier.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICarrier for edit and NewCarrierFormGroupInput for create.
 */
type CarrierFormGroupInput = ICarrier | PartialWithRequiredKeyOf<NewCarrier>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICarrier | NewCarrier> = Omit<T, 'timeZone'> & {
  timeZone?: string | null;
};

type CarrierFormRawValue = FormValueOf<ICarrier>;

type NewCarrierFormRawValue = FormValueOf<NewCarrier>;

type CarrierFormDefaults = Pick<NewCarrier, 'id' | 'timeZone'>;

type CarrierFormGroupContent = {
  id: FormControl<CarrierFormRawValue['id'] | NewCarrier['id']>;
  company: FormControl<CarrierFormRawValue['company']>;
  firstName: FormControl<CarrierFormRawValue['firstName']>;
  lastName: FormControl<CarrierFormRawValue['lastName']>;
  contactDesignation: FormControl<CarrierFormRawValue['contactDesignation']>;
  email: FormControl<CarrierFormRawValue['email']>;
  phoneNumber: FormControl<CarrierFormRawValue['phoneNumber']>;
  phoneNumberExt: FormControl<CarrierFormRawValue['phoneNumberExt']>;
  preffredContactType: FormControl<CarrierFormRawValue['preffredContactType']>;
  website: FormControl<CarrierFormRawValue['website']>;
  alternateContactPerson: FormControl<CarrierFormRawValue['alternateContactPerson']>;
  alternateContactNumber: FormControl<CarrierFormRawValue['alternateContactNumber']>;
  alternatePhoneNumberExtention: FormControl<CarrierFormRawValue['alternatePhoneNumberExtention']>;
  alternateContactEmail: FormControl<CarrierFormRawValue['alternateContactEmail']>;
  preferredContactTime: FormControl<CarrierFormRawValue['preferredContactTime']>;
  fax: FormControl<CarrierFormRawValue['fax']>;
  address: FormControl<CarrierFormRawValue['address']>;
  streetAddress: FormControl<CarrierFormRawValue['streetAddress']>;
  city: FormControl<CarrierFormRawValue['city']>;
  stateProvince: FormControl<CarrierFormRawValue['stateProvince']>;
  country: FormControl<CarrierFormRawValue['country']>;
  postalCode: FormControl<CarrierFormRawValue['postalCode']>;
  dot: FormControl<CarrierFormRawValue['dot']>;
  mc: FormControl<CarrierFormRawValue['mc']>;
  taxId: FormControl<CarrierFormRawValue['taxId']>;
  companyLogo: FormControl<CarrierFormRawValue['companyLogo']>;
  companyLogoContentType: FormControl<CarrierFormRawValue['companyLogoContentType']>;
  customerSince: FormControl<CarrierFormRawValue['customerSince']>;
  notes: FormControl<CarrierFormRawValue['notes']>;
  contract: FormControl<CarrierFormRawValue['contract']>;
  contractContentType: FormControl<CarrierFormRawValue['contractContentType']>;
  status: FormControl<CarrierFormRawValue['status']>;
  preffredCurrency: FormControl<CarrierFormRawValue['preffredCurrency']>;
  payterms: FormControl<CarrierFormRawValue['payterms']>;
  timeZone: FormControl<CarrierFormRawValue['timeZone']>;
  dynamicData: FormControl<CarrierFormRawValue['dynamicData']>;
  auditInfo: FormControl<CarrierFormRawValue['auditInfo']>;
  addressList: FormControl<CarrierFormRawValue['addressList']>;
  contactList: FormControl<CarrierFormRawValue['contactList']>;
  operInsurance: FormControl<CarrierFormRawValue['operInsurance']>;
  discrim: FormControl<CarrierFormRawValue['discrim']>;
};

export type CarrierFormGroup = FormGroup<CarrierFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CarrierFormService {
  createCarrierFormGroup(carrier: CarrierFormGroupInput = { id: null }): CarrierFormGroup {
    const carrierRawValue = this.convertCarrierToCarrierRawValue({
      ...this.getFormDefaults(),
      ...carrier,
    });
    return new FormGroup<CarrierFormGroupContent>({
      id: new FormControl(
        { value: carrierRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      company: new FormControl(carrierRawValue.company),
      firstName: new FormControl(carrierRawValue.firstName),
      lastName: new FormControl(carrierRawValue.lastName),
      contactDesignation: new FormControl(carrierRawValue.contactDesignation),
      email: new FormControl(carrierRawValue.email),
      phoneNumber: new FormControl(carrierRawValue.phoneNumber),
      phoneNumberExt: new FormControl(carrierRawValue.phoneNumberExt),
      preffredContactType: new FormControl(carrierRawValue.preffredContactType),
      website: new FormControl(carrierRawValue.website),
      alternateContactPerson: new FormControl(carrierRawValue.alternateContactPerson),
      alternateContactNumber: new FormControl(carrierRawValue.alternateContactNumber),
      alternatePhoneNumberExtention: new FormControl(carrierRawValue.alternatePhoneNumberExtention),
      alternateContactEmail: new FormControl(carrierRawValue.alternateContactEmail),
      preferredContactTime: new FormControl(carrierRawValue.preferredContactTime),
      fax: new FormControl(carrierRawValue.fax),
      address: new FormControl(carrierRawValue.address),
      streetAddress: new FormControl(carrierRawValue.streetAddress),
      city: new FormControl(carrierRawValue.city),
      stateProvince: new FormControl(carrierRawValue.stateProvince),
      country: new FormControl(carrierRawValue.country),
      postalCode: new FormControl(carrierRawValue.postalCode),
      dot: new FormControl(carrierRawValue.dot),
      mc: new FormControl(carrierRawValue.mc),
      taxId: new FormControl(carrierRawValue.taxId),
      companyLogo: new FormControl(carrierRawValue.companyLogo),
      companyLogoContentType: new FormControl(carrierRawValue.companyLogoContentType),
      customerSince: new FormControl(carrierRawValue.customerSince),
      notes: new FormControl(carrierRawValue.notes),
      contract: new FormControl(carrierRawValue.contract),
      contractContentType: new FormControl(carrierRawValue.contractContentType),
      status: new FormControl(carrierRawValue.status),
      preffredCurrency: new FormControl(carrierRawValue.preffredCurrency),
      payterms: new FormControl(carrierRawValue.payterms),
      timeZone: new FormControl(carrierRawValue.timeZone),
      dynamicData: new FormControl(carrierRawValue.dynamicData),
      auditInfo: new FormControl(carrierRawValue.auditInfo),
      addressList: new FormControl(carrierRawValue.addressList),
      contactList: new FormControl(carrierRawValue.contactList),
      operInsurance: new FormControl(carrierRawValue.operInsurance),
      discrim: new FormControl(carrierRawValue.discrim),
    });
  }

  getCarrier(form: CarrierFormGroup): ICarrier | NewCarrier {
    return this.convertCarrierRawValueToCarrier(form.getRawValue() as CarrierFormRawValue | NewCarrierFormRawValue);
  }

  resetForm(form: CarrierFormGroup, carrier: CarrierFormGroupInput): void {
    const carrierRawValue = this.convertCarrierToCarrierRawValue({ ...this.getFormDefaults(), ...carrier });
    form.reset(
      {
        ...carrierRawValue,
        id: { value: carrierRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): CarrierFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      timeZone: currentTime,
    };
  }

  private convertCarrierRawValueToCarrier(rawCarrier: CarrierFormRawValue | NewCarrierFormRawValue): ICarrier | NewCarrier {
    return {
      ...rawCarrier,
      timeZone: dayjs(rawCarrier.timeZone, DATE_TIME_FORMAT),
    };
  }

  private convertCarrierToCarrierRawValue(
    carrier: ICarrier | (Partial<NewCarrier> & CarrierFormDefaults),
  ): CarrierFormRawValue | PartialWithRequiredKeyOf<NewCarrierFormRawValue> {
    return {
      ...carrier,
      timeZone: carrier.timeZone ? carrier.timeZone.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
