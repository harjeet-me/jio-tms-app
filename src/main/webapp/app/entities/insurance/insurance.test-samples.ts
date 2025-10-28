import dayjs from 'dayjs/esm';

import { IInsurance, NewInsurance } from './insurance.model';

export const sampleWithRequiredData: IInsurance = {
  id: 31332,
};

export const sampleWithPartialData: IInsurance = {
  id: 16311,
  coverageStatement: 'than',
};

export const sampleWithFullData: IInsurance = {
  id: 32663,
  providerName: 'oddball completion',
  issueDate: dayjs('2025-10-28'),
  expiryDate: dayjs('2025-10-28'),
  policyDocument: '../fake-data/blob/hipster.png',
  policyDocumentContentType: 'unknown',
  coverageStatement: 'for refute',
};

export const sampleWithNewData: NewInsurance = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
