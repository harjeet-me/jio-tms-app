import dayjs from 'dayjs/esm';

import { IPayment, NewPayment } from './payment.model';

export const sampleWithRequiredData: IPayment = {
  id: 4942,
};

export const sampleWithPartialData: IPayment = {
  id: 26157,
  payDate: dayjs('2025-10-28'),
  ammount: 13315.69,
};

export const sampleWithFullData: IPayment = {
  id: 28239,
  invoiceNo: 'hourly unwieldy',
  payDate: dayjs('2025-10-28'),
  payRefNo: 'huzzah eke',
  mode: 'CHECK',
  ammount: 14927.46,
  unusedAmmount: 9973.96,
};

export const sampleWithNewData: NewPayment = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
