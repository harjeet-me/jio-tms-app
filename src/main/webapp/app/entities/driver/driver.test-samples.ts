import dayjs from 'dayjs/esm';

import { IDriver, NewDriver } from './driver.model';

export const sampleWithRequiredData: IDriver = {
  id: 24659,
};

export const sampleWithPartialData: IDriver = {
  id: 22245,
  company: 'ownership against phew',
  firstName: 'Unique',
  phoneNumber: 19701,
  licenceNumber: 'pick complete',
  dob: dayjs('2025-10-28'),
  image: '../fake-data/blob/hipster.png',
  imageContentType: 'unknown',
  licenceImage: '../fake-data/blob/hipster.png',
  licenceImageContentType: 'unknown',
  remarks: 'because',
};

export const sampleWithFullData: IDriver = {
  id: 28897,
  company: 'fooey yum',
  firstName: 'Alford',
  lastName: 'Reichel',
  email: 'Eliza_Ferry15@gmail.com',
  phoneNumber: 13677,
  licenceNumber: 'despite baptise but',
  dob: dayjs('2025-10-28'),
  companyJoinedOn: dayjs('2025-10-28'),
  companyLeftOn: dayjs('2025-10-28'),
  image: '../fake-data/blob/hipster.png',
  imageContentType: 'unknown',
  licenceImage: '../fake-data/blob/hipster.png',
  licenceImageContentType: 'unknown',
  remarks: 'glum overplay',
  contractDoc: '../fake-data/blob/hipster.png',
  contractDocContentType: 'unknown',
  status: 'INACTIVE',
};

export const sampleWithNewData: NewDriver = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
