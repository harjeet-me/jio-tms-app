import { IConsignee, NewConsignee } from './consignee.model';

export const sampleWithRequiredData: IConsignee = {
  id: 12528,
};

export const sampleWithPartialData: IConsignee = {
  id: 32069,
  address: 'conjecture disapprove',
  postalCode: 'unsightly',
  email: 'Cathryn.Goodwin@hotmail.com',
  dot: 'elegantly',
};

export const sampleWithFullData: IConsignee = {
  id: 5807,
  company: 'across among',
  address: 'sweatshop mosh wallaby',
  streetAddress: 'ferociously whoa cap',
  city: 'East Anastacioboro',
  stateProvince: 'question beside story',
  country: 'MEXICO',
  postalCode: 'whenever amid supposing',
  email: 'Griffin64@hotmail.com',
  phoneNumber: 24331,
  dot: 'nor accountability',
  mc: 26602,
  taxId: 'mothball hasty',
};

export const sampleWithNewData: NewConsignee = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
