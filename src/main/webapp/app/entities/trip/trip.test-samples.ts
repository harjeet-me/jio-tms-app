import dayjs from 'dayjs/esm';

import { ITrip, NewTrip } from './trip.model';

export const sampleWithRequiredData: ITrip = {
  id: 2102,
};

export const sampleWithPartialData: ITrip = {
  id: 7124,
  customTripNumber: 'actual mountain',
  description: 'ramp intent trust',
  orderNumber: 'sometimes but react',
  weight: 5244.85,
  loadValue: 14706.81,
  bol: 'pale internal volunteer',
  status: 'CANCELLED',
  hazmat: false,
  liftgate: false,
  recievedBy: 'once tenant immediately',
  coveredBy: 'CompanyDriver',
  noOfContainer: 27948,
  autoGenerateInvoice: true,
};

export const sampleWithFullData: ITrip = {
  id: 7049,
  customTripNumber: 'utterly',
  description: 'why',
  shipmentNumber: 'muted',
  orderNumber: 'shyly',
  weight: 4773.39,
  loadValue: 26457.48,
  bol: 'ew poetry',
  currentLocation: 'mediocre whenever psst',
  status: 'INVOICED',
  detention: 15437,
  chasisInTime: dayjs('2025-10-28T14:32'),
  hazmat: true,
  refrigerated: false,
  liftgate: false,
  recievedBy: 'unless until',
  coveredBy: 'CompanyDriver',
  loadType: 'FLATBED',
  containerSize: 'C20',
  noOfContainer: 263,
  comments: 'shoulder measly',
  autoGenerateInvoice: true,
};

export const sampleWithNewData: NewTrip = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
