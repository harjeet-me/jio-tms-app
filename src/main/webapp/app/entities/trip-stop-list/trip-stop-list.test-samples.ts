import { ITripStopList, NewTripStopList } from './trip-stop-list.model';

export const sampleWithRequiredData: ITripStopList = {
  id: 13330,
};

export const sampleWithPartialData: ITripStopList = {
  id: 32048,
};

export const sampleWithFullData: ITripStopList = {
  id: 31394,
};

export const sampleWithNewData: NewTripStopList = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
