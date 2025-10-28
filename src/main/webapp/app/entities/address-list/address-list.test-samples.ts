import { IAddressList, NewAddressList } from './address-list.model';

export const sampleWithRequiredData: IAddressList = {
  id: 6251,
};

export const sampleWithPartialData: IAddressList = {
  id: 22453,
};

export const sampleWithFullData: IAddressList = {
  id: 31767,
};

export const sampleWithNewData: NewAddressList = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
