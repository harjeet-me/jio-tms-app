import { ICompanyProfile, NewCompanyProfile } from './company-profile.model';

export const sampleWithRequiredData: ICompanyProfile = {
  id: 9033,
};

export const sampleWithPartialData: ICompanyProfile = {
  id: 14686,
  address: 'per or adventurously',
  postalCode: 'reprimand incidentally',
  website: 'brr who zowie',
  phoneNumber: 625,
  mc: 7964,
  profileStatus: 'ACTIVE',
};

export const sampleWithFullData: ICompanyProfile = {
  id: 8384,
  active: false,
  company: 'except',
  address: 'duh carpool furthermore',
  streetAddress: 'rectangular',
  city: 'Ernestinaland',
  stateProvince: 'eek hastily without',
  country: 'USA',
  postalCode: 'whenever mutate nor',
  email: 'Dillan_Nolan12@gmail.com',
  website: 'shallow that',
  phoneNumber: 9595,
  dot: 'impact boastfully sometimes',
  mc: 11283,
  companyLogo: '../fake-data/blob/hipster.png',
  companyLogoContentType: 'unknown',
  profileStatus: 'INACTIVE',
  preffredCurrency: 'CAD',
};

export const sampleWithNewData: NewCompanyProfile = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
