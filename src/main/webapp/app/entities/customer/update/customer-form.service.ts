import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ICustomer, NewCustomer } from '../customer.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICustomer for edit and NewCustomerFormGroupInput for create.
 */
type CustomerFormGroupInput = ICustomer | PartialWithRequiredKeyOf<NewCustomer>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICustomer | NewCustomer> = Omit<T, 'timeZone'> & {
  timeZone?: string | null;
};

type CustomerFormRawValue = FormValueOf<ICustomer>;

type NewCustomerFormRawValue = FormValueOf<NewCustomer>;

type CustomerFormDefaults = Pick<NewCustomer, 'id' | 'timeZone' | 'charges'>;

type CustomerFormGroupContent = {
  id: FormControl<CustomerFormRawValue['id'] | NewCustomer['id']>;
  company: FormControl<CustomerFormRawValue['company']>;
  firstName: FormControl<CustomerFormRawValue['firstName']>;
  lastName: FormControl<CustomerFormRawValue['lastName']>;
  designation: FormControl<CustomerFormRawValue['designation']>;
  email: FormControl<CustomerFormRawValue['email']>;
  website: FormControl<CustomerFormRawValue['website']>;
  phoneNumber: FormControl<CustomerFormRawValue['phoneNumber']>;
  phoneNumberExt: FormControl<CustomerFormRawValue['phoneNumberExt']>;
  preffredContactType: FormControl<CustomerFormRawValue['preffredContactType']>;
  fax: FormControl<CustomerFormRawValue['fax']>;
  address: FormControl<CustomerFormRawValue['address']>;
  streetAddress: FormControl<CustomerFormRawValue['streetAddress']>;
  city: FormControl<CustomerFormRawValue['city']>;
  stateProvince: FormControl<CustomerFormRawValue['stateProvince']>;
  country: FormControl<CustomerFormRawValue['country']>;
  postalCode: FormControl<CustomerFormRawValue['postalCode']>;
  dot: FormControl<CustomerFormRawValue['dot']>;
  mc: FormControl<CustomerFormRawValue['mc']>;
  taxId: FormControl<CustomerFormRawValue['taxId']>;
  companyLogo: FormControl<CustomerFormRawValue['companyLogo']>;
  companyLogoContentType: FormControl<CustomerFormRawValue['companyLogoContentType']>;
  customerSince: FormControl<CustomerFormRawValue['customerSince']>;
  notes: FormControl<CustomerFormRawValue['notes']>;
  contract: FormControl<CustomerFormRawValue['contract']>;
  contractContentType: FormControl<CustomerFormRawValue['contractContentType']>;
  status: FormControl<CustomerFormRawValue['status']>;
  preffredCurrency: FormControl<CustomerFormRawValue['preffredCurrency']>;
  payterms: FormControl<CustomerFormRawValue['payterms']>;
  timeZone: FormControl<CustomerFormRawValue['timeZone']>;
  dynamicData: FormControl<CustomerFormRawValue['dynamicData']>;
  auditInfo: FormControl<CustomerFormRawValue['auditInfo']>;
  addressList: FormControl<CustomerFormRawValue['addressList']>;
  contactList: FormControl<CustomerFormRawValue['contactList']>;
  conversation: FormControl<CustomerFormRawValue['conversation']>;
  files: FormControl<CustomerFormRawValue['files']>;
  discrim: FormControl<CustomerFormRawValue['discrim']>;
  charges: FormControl<CustomerFormRawValue['charges']>;
};

export type CustomerFormGroup = FormGroup<CustomerFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CustomerFormService {
  createCustomerFormGroup(customer: CustomerFormGroupInput = { id: null }): CustomerFormGroup {
    const customerRawValue = this.convertCustomerToCustomerRawValue({
      ...this.getFormDefaults(),
      ...customer,
    });
    return new FormGroup<CustomerFormGroupContent>({
      id: new FormControl(
        { value: customerRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      company: new FormControl(customerRawValue.company),
      firstName: new FormControl(customerRawValue.firstName),
      lastName: new FormControl(customerRawValue.lastName),
      designation: new FormControl(customerRawValue.designation),
      email: new FormControl(customerRawValue.email),
      website: new FormControl(customerRawValue.website),
      phoneNumber: new FormControl(customerRawValue.phoneNumber),
      phoneNumberExt: new FormControl(customerRawValue.phoneNumberExt),
      preffredContactType: new FormControl(customerRawValue.preffredContactType),
      fax: new FormControl(customerRawValue.fax),
      address: new FormControl(customerRawValue.address),
      streetAddress: new FormControl(customerRawValue.streetAddress),
      city: new FormControl(customerRawValue.city),
      stateProvince: new FormControl(customerRawValue.stateProvince),
      country: new FormControl(customerRawValue.country),
      postalCode: new FormControl(customerRawValue.postalCode),
      dot: new FormControl(customerRawValue.dot),
      mc: new FormControl(customerRawValue.mc),
      taxId: new FormControl(customerRawValue.taxId),
      companyLogo: new FormControl(customerRawValue.companyLogo),
      companyLogoContentType: new FormControl(customerRawValue.companyLogoContentType),
      customerSince: new FormControl(customerRawValue.customerSince),
      notes: new FormControl(customerRawValue.notes),
      contract: new FormControl(customerRawValue.contract),
      contractContentType: new FormControl(customerRawValue.contractContentType),
      status: new FormControl(customerRawValue.status),
      preffredCurrency: new FormControl(customerRawValue.preffredCurrency),
      payterms: new FormControl(customerRawValue.payterms),
      timeZone: new FormControl(customerRawValue.timeZone),
      dynamicData: new FormControl(customerRawValue.dynamicData),
      auditInfo: new FormControl(customerRawValue.auditInfo),
      addressList: new FormControl(customerRawValue.addressList),
      contactList: new FormControl(customerRawValue.contactList),
      conversation: new FormControl(customerRawValue.conversation),
      files: new FormControl(customerRawValue.files),
      discrim: new FormControl(customerRawValue.discrim),
      charges: new FormControl(customerRawValue.charges ?? []),
    });
  }

  getCustomer(form: CustomerFormGroup): ICustomer | NewCustomer {
    return this.convertCustomerRawValueToCustomer(form.getRawValue() as CustomerFormRawValue | NewCustomerFormRawValue);
  }

  resetForm(form: CustomerFormGroup, customer: CustomerFormGroupInput): void {
    const customerRawValue = this.convertCustomerToCustomerRawValue({ ...this.getFormDefaults(), ...customer });
    form.reset(
      {
        ...customerRawValue,
        id: { value: customerRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): CustomerFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      timeZone: currentTime,
      charges: [],
    };
  }

  private convertCustomerRawValueToCustomer(rawCustomer: CustomerFormRawValue | NewCustomerFormRawValue): ICustomer | NewCustomer {
    return {
      ...rawCustomer,
      timeZone: dayjs(rawCustomer.timeZone, DATE_TIME_FORMAT),
    };
  }

  private convertCustomerToCustomerRawValue(
    customer: ICustomer | (Partial<NewCustomer> & CustomerFormDefaults),
  ): CustomerFormRawValue | PartialWithRequiredKeyOf<NewCustomerFormRawValue> {
    return {
      ...customer,
      timeZone: customer.timeZone ? customer.timeZone.format(DATE_TIME_FORMAT) : undefined,
      charges: customer.charges ?? [],
    };
  }
}
