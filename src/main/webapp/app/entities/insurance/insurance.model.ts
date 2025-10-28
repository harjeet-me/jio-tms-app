import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';

export interface IInsurance {
  id: number;
  providerName?: string | null;
  issueDate?: dayjs.Dayjs | null;
  expiryDate?: dayjs.Dayjs | null;
  policyDocument?: string | null;
  policyDocumentContentType?: string | null;
  coverageStatement?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
}

export type NewInsurance = Omit<IInsurance, 'id'> & { id: null };
