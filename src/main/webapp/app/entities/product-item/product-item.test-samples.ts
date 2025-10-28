import { IProductItem, NewProductItem } from './product-item.model';

export const sampleWithRequiredData: IProductItem = {
  id: 19711,
};

export const sampleWithPartialData: IProductItem = {
  id: 23671,
  itemName: 'now overcooked',
};

export const sampleWithFullData: IProductItem = {
  id: 17126,
  itemName: 'mentor but frenetically',
  description: 'jungle pure',
  defaultQty: 7522,
  price: 14211.69,
};

export const sampleWithNewData: NewProductItem = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
