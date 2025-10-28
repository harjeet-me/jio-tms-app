import { IShipper, NewShipper } from './shipper.model';

export const sampleWithRequiredData: IShipper = {
  id: 23829,
};

export const sampleWithPartialData: IShipper = {
  id: 24675,
  company: 'alongside',
  country: 'CANADA',
  email: 'Linnea.Stamm87@yahoo.com',
  dot: 'more',
};

export const sampleWithFullData: IShipper = {
  id: 18259,
  company: 'yowza how',
  address: 'dock clamour including',
  streetAddress: 'arrogantly',
  city: 'Palm Bay',
  stateProvince: 'that beneath exhaust',
  country: 'MEXICO',
  postalCode: 'blah linseed hmph',
  email: 'Holly_Jerde@yahoo.com',
  phone: 22371,
  dot: 'so pace',
  mc: 7285,
  taxId: 'tattered',
  shippingNotes: 'geez scramble dulcimer',
  appointment: 'NO',
  status: 'ACTIVE',
};

export const sampleWithNewData: NewShipper = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
