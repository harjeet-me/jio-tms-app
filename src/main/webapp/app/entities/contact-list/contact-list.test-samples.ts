import { IContactList, NewContactList } from './contact-list.model';

export const sampleWithRequiredData: IContactList = {
  id: 6356,
};

export const sampleWithPartialData: IContactList = {
  id: 10324,
  name: 'yearly till',
};

export const sampleWithFullData: IContactList = {
  id: 14861,
  name: 'sesame',
};

export const sampleWithNewData: NewContactList = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
