import { ILocation, NewLocation } from './location.model';

export const sampleWithRequiredData: ILocation = {
  id: 12482,
};

export const sampleWithPartialData: ILocation = {
  id: 23777,
  address: 'horn blink ravioli',
  streetAddress: 'publicity management',
  country: 'USA',
  postalCode: 'after',
  latitude: 13982,
  longitude: 7139,
};

export const sampleWithFullData: ILocation = {
  id: 22007,
  company: 'abseil given',
  address: 'underneath emerge excluding',
  streetAddress: 'fatal',
  city: 'Pompano Beach',
  stateProvince: 'cemetery quickly psst',
  country: 'CANADA',
  postalCode: 'scope from',
  latitude: 30017,
  longitude: 20406,
  addressType: 'liquid shout official',
  validFor: 'bashfully healthily aside',
};

export const sampleWithNewData: NewLocation = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
