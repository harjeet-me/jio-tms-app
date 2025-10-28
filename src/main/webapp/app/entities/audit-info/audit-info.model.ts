import dayjs from 'dayjs/esm';

export interface IAuditInfo {
  id: number;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  lastModifiedBy?: string | null;
}

export type NewAuditInfo = Omit<IAuditInfo, 'id'> & { id: null };
