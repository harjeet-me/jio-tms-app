import { IContact, NewContact } from './contact.model';

export const sampleWithRequiredData: IContact = {
  id: 10916,
};

export const sampleWithPartialData: IContact = {
  id: 14783,
  lastName: 'Goldner',
  email: 'Gussie28@gmail.com',
  remarks: 'spice below',
  preferredTime: 'ew phooey',
};

export const sampleWithFullData: IContact = {
  id: 4920,
  firstName: 'Sarah',
  lastName: 'Quigley',
  contactDesignation: 'OWNER',
  email: 'Talia.Ziemann91@yahoo.com',
  phoneNumber: 10526,
  remarks: 'even pleasing',
  preferredTime: 'upset bah meanwhile',
};

export const sampleWithNewData: NewContact = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
