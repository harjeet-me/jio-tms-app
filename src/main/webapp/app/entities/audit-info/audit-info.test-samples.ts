import dayjs from 'dayjs/esm';

import { IAuditInfo, NewAuditInfo } from './audit-info.model';

export const sampleWithRequiredData: IAuditInfo = {
  id: 7487,
};

export const sampleWithPartialData: IAuditInfo = {
  id: 12996,
  lastModifiedBy: 'coast sometimes oof',
};

export const sampleWithFullData: IAuditInfo = {
  id: 32159,
  createdDate: dayjs('2025-10-27T23:54'),
  createdBy: 'during ew likewise',
  lastModifiedDate: dayjs('2025-10-28T00:34'),
  lastModifiedBy: 'boo zowie',
};

export const sampleWithNewData: NewAuditInfo = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
