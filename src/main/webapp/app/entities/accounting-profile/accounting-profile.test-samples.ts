import { IAccountingProfile, NewAccountingProfile } from './accounting-profile.model';

export const sampleWithRequiredData: IAccountingProfile = {
  id: 2833,
};

export const sampleWithPartialData: IAccountingProfile = {
  id: 19595,
  type: 'RECEIVABLE',
  name: 'apud',
  email: 'Meredith_Bartoletti88@yahoo.com',
  over30: 12471.79,
  over60: 5486.2,
  profile: 'equally dispense',
};

export const sampleWithFullData: IAccountingProfile = {
  id: 26129,
  type: 'RECEIVABLE',
  name: 'owlishly',
  company: 'upliftingly',
  address: 'worth',
  phone: 15885,
  email: 'Maida_Kertzmann@yahoo.com',
  balance: 25253.59,
  over30: 31258.56,
  over60: 27468.09,
  over90: 22519.28,
  profile: 'brightly tenderly',
};

export const sampleWithNewData: NewAccountingProfile = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
