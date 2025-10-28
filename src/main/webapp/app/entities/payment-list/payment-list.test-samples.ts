import { IPaymentList, NewPaymentList } from './payment-list.model';

export const sampleWithRequiredData: IPaymentList = {
  id: 20765,
};

export const sampleWithPartialData: IPaymentList = {
  id: 31302,
};

export const sampleWithFullData: IPaymentList = {
  id: 30831,
};

export const sampleWithNewData: NewPaymentList = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
