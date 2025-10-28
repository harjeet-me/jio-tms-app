import dayjs from 'dayjs/esm';

import { ICustomer, NewCustomer } from './customer.model';

export const sampleWithRequiredData: ICustomer = {
  id: 3366,
};

export const sampleWithPartialData: ICustomer = {
  id: 23536,
  email: 'Prudence_Rowe65@yahoo.com',
  website: 'worse desk yet',
  address: 'waver orient',
  streetAddress: 'seldom artistic queasy',
  city: 'Lowell',
  stateProvince: 'where',
  country: 'MEXICO',
  dot: 'pigsty',
  taxId: 'see afore why',
  notes: 'ah',
};

export const sampleWithFullData: ICustomer = {
  id: 4149,
  company: 'where known',
  firstName: 'Amie',
  lastName: 'Schmeler',
  designation: 'DISPATCHER',
  email: 'Pearl.Mosciski36@gmail.com',
  website: 'instead',
  phoneNumber: 10695,
  phoneNumberExt: 10786,
  preffredContactType: 'EMAIL',
  fax: 22564,
  address: 'fencing near',
  streetAddress: 'so near',
  city: 'Claireburgh',
  stateProvince: 'repeatedly',
  country: 'USA',
  postalCode: 'but sharply candid',
  dot: 'after',
  mc: 10757,
  taxId: 'wilted along questioningly',
  companyLogo: '../fake-data/blob/hipster.png',
  companyLogoContentType: 'unknown',
  customerSince: dayjs('2025-10-27'),
  notes: 'gently unnecessarily',
  contract: '../fake-data/blob/hipster.png',
  contractContentType: 'unknown',
  status: 'INACTIVE',
  preffredCurrency: 'INR',
  payterms: 'likely along physical',
  timeZone: dayjs('2025-10-28T10:28'),
};

export const sampleWithNewData: NewCustomer = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
