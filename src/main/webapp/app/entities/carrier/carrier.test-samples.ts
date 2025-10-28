import dayjs from 'dayjs/esm';

import { ICarrier, NewCarrier } from './carrier.model';

export const sampleWithRequiredData: ICarrier = {
  id: 2834,
};

export const sampleWithPartialData: ICarrier = {
  id: 25746,
  firstName: 'Grayce',
  lastName: 'Lesch',
  contactDesignation: 'MANAGER',
  email: 'Doris_Toy@yahoo.com',
  phoneNumberExt: 8585,
  website: 'gestate address kissingly',
  alternateContactNumber: 32046,
  alternateContactEmail: 'save',
  preferredContactTime: 'vice',
  streetAddress: 'unexpectedly rejoin',
  city: 'South Gerardocester',
  country: 'CANADA',
  notes: 'swath',
  contract: '../fake-data/blob/hipster.png',
  contractContentType: 'unknown',
  status: 'ACTIVE',
};

export const sampleWithFullData: ICarrier = {
  id: 28101,
  company: 'hm whereas',
  firstName: 'Amani',
  lastName: 'Anderson',
  contactDesignation: 'ACCOUNTANT',
  email: 'Arjun39@yahoo.com',
  phoneNumber: 16222,
  phoneNumberExt: 7821,
  preffredContactType: 'EMAIL',
  website: 'incidentally lest in',
  alternateContactPerson: 'despite',
  alternateContactNumber: 1752,
  alternatePhoneNumberExtention: 29744,
  alternateContactEmail: 'jogging yahoo',
  preferredContactTime: 'near sun seldom',
  fax: 24607,
  address: 'incomplete bolster',
  streetAddress: 'eek though once',
  city: 'Padbergshire',
  stateProvince: 'unto',
  country: 'USA',
  postalCode: 'bonfire vainly',
  dot: 'yahoo dismal bah',
  mc: 8928,
  taxId: 'why an',
  companyLogo: '../fake-data/blob/hipster.png',
  companyLogoContentType: 'unknown',
  customerSince: dayjs('2025-10-28'),
  notes: 'garage crocodile',
  contract: '../fake-data/blob/hipster.png',
  contractContentType: 'unknown',
  status: 'INACTIVE',
  preffredCurrency: 'INR',
  payterms: 'er',
  timeZone: dayjs('2025-10-28T16:55'),
};

export const sampleWithNewData: NewCarrier = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
