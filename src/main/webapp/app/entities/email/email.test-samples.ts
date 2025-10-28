import dayjs from 'dayjs/esm';

import { IEmail, NewEmail } from './email.model';

export const sampleWithRequiredData: IEmail = {
  id: 6371,
};

export const sampleWithPartialData: IEmail = {
  id: 22618,
  userto: 'boo knowingly amid',
  usercc: 'forenenst within',
  multipart: true,
  htmlBody: true,
};

export const sampleWithFullData: IEmail = {
  id: 3643,
  userto: 'acclaimed coagulate',
  usercc: 'cinch',
  userbcc: 'needily',
  subject: 'attribute',
  message: 'worth anenst elegantly',
  multipart: true,
  htmlBody: true,
  attachment: '../fake-data/blob/hipster.png',
  attachmentContentType: 'unknown',
  status: 'wonderfully past once',
  created: dayjs('2025-10-28T11:49'),
};

export const sampleWithNewData: NewEmail = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
