import dayjs from 'dayjs/esm';

import { IInvoiceReport, NewInvoiceReport } from './invoice-report.model';

export const sampleWithRequiredData: IInvoiceReport = {
  id: 24066,
};

export const sampleWithPartialData: IInvoiceReport = {
  id: 8772,
  customer: 12787,
};

export const sampleWithFullData: IInvoiceReport = {
  id: 18333,
  customer: 13324,
  fromDate: dayjs('2025-10-28'),
  toDate: dayjs('2025-10-28'),
  remarks: 'ouch busily',
  invoiceReport: '../fake-data/blob/hipster.png',
  invoiceReportContentType: 'unknown',
};

export const sampleWithNewData: NewInvoiceReport = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
