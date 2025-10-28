import { IInvoiceItem, NewInvoiceItem } from './invoice-item.model';

export const sampleWithRequiredData: IInvoiceItem = {
  id: 29900,
};

export const sampleWithPartialData: IInvoiceItem = {
  id: 30965,
  description: 'elver',
  qty: 27115,
  price: 21116.22,
};

export const sampleWithFullData: IInvoiceItem = {
  id: 20248,
  itemName: 'how avow entomb',
  description: 'fooey hydrant',
  qty: 5046,
  price: 16262.94,
  discount: 27298.74,
  total: 25854.44,
};

export const sampleWithNewData: NewInvoiceItem = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
