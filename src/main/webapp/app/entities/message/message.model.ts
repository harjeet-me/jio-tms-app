import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';

export interface IMessage {
  id: number;
  to?: string | null;
  from?: string | null;
  subject?: string | null;
  inbound?: boolean | null;
  body?: string | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
}

export type NewMessage = Omit<IMessage, 'id'> & { id: null };
