import dayjs from 'dayjs/esm';

import { IReport, NewReport } from './report.model';

export const sampleWithRequiredData: IReport = {
  id: 9015,
};

export const sampleWithPartialData: IReport = {
  id: 8880,
  reportType: 'INV_STMT_OF_CUSTOMER',
  toDate: dayjs('2025-10-28'),
  attachment: '../fake-data/blob/hipster.png',
  attachmentContentType: 'unknown',
};

export const sampleWithFullData: IReport = {
  id: 31098,
  reportType: 'INV_STMT_OF_CUSTOMER',
  description: 'ick',
  fromDate: dayjs('2025-10-28'),
  toDate: dayjs('2025-10-28'),
  attachment: '../fake-data/blob/hipster.png',
  attachmentContentType: 'unknown',
  emailTo: 'more',
};

export const sampleWithNewData: NewReport = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
