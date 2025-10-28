import { ITransaction, NewTransaction } from './transaction.model';

export const sampleWithRequiredData: ITransaction = {
  id: 3793,
};

export const sampleWithPartialData: ITransaction = {
  id: 26480,
  ref: 'standard schlep',
  amt: 20277.71,
  custId: 24640,
};

export const sampleWithFullData: ITransaction = {
  id: 20285,
  type: 'CREDIT',
  ref: 'qua hm into',
  description: 'whenever um coaxingly',
  amt: 22246.54,
  custId: 479,
};

export const sampleWithNewData: NewTransaction = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
