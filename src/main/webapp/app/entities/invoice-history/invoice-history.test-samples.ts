import { IInvoiceHistory, NewInvoiceHistory } from './invoice-history.model';

export const sampleWithRequiredData: IInvoiceHistory = {
  id: 1160,
};

export const sampleWithPartialData: IInvoiceHistory = {
  id: 3227,
  comment: 'ick majestically pendant',
};

export const sampleWithFullData: IInvoiceHistory = {
  id: 14026,
  status: 'PARTIALLY_PAID',
  comment: 'unblinking yuck whether',
};

export const sampleWithNewData: NewInvoiceHistory = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
