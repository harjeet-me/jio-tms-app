import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ACCTYPE } from 'app/entities/enumerations/acctype.model';

export interface IAccountingProfile {
  id: number;
  type?: keyof typeof ACCTYPE | null;
  name?: string | null;
  company?: string | null;
  address?: string | null;
  phone?: number | null;
  email?: string | null;
  balance?: number | null;
  over30?: number | null;
  over60?: number | null;
  over90?: number | null;
  profile?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
}

export type NewAccountingProfile = Omit<IAccountingProfile, 'id'> & { id: null };
