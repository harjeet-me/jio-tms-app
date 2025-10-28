import { IAccountHistory, NewAccountHistory } from './account-history.model';

export const sampleWithRequiredData: IAccountHistory = {
  id: 6295,
};

export const sampleWithPartialData: IAccountHistory = {
  id: 11080,
  enityName: 'during finally parched',
  entityLink: 'so provision huzzah',
};

export const sampleWithFullData: IAccountHistory = {
  id: 32361,
  enityName: 'low save optimistic',
  entityLink: 'thoughtfully incinerate',
  action: 'past regal ick',
};

export const sampleWithNewData: NewAccountHistory = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
