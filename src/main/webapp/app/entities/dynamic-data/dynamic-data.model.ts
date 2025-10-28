import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';

export interface IDynamicData {
  id: number;
  desc?: string | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
}

export type NewDynamicData = Omit<IDynamicData, 'id'> & { id: null };
