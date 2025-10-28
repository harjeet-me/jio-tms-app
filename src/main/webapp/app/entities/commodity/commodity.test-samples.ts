import { ICommodity, NewCommodity } from './commodity.model';

export const sampleWithRequiredData: ICommodity = {
  id: 19848,
};

export const sampleWithPartialData: ICommodity = {
  id: 7590,
  weight: 24524.3,
  loadValue: 16786.05,
};

export const sampleWithFullData: ICommodity = {
  id: 12601,
  weight: 12015.41,
  loadValue: 11871.63,
};

export const sampleWithNewData: NewCommodity = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
