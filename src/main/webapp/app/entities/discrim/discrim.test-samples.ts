import { IDiscrim, NewDiscrim } from './discrim.model';

export const sampleWithRequiredData: IDiscrim = {
  id: 4961,
};

export const sampleWithPartialData: IDiscrim = {
  id: 29733,
  name: 'yowza',
};

export const sampleWithFullData: IDiscrim = {
  id: 5431,
  name: 'whose',
};

export const sampleWithNewData: NewDiscrim = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
