import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';

export interface IFileEnvelope {
  id: number;
  name?: string | null;
  desc?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  owner?: IFileEnvelope | null;
}

export type NewFileEnvelope = Omit<IFileEnvelope, 'id'> & { id: null };
