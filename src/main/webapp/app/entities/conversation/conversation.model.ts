import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IMessage } from 'app/entities/message/message.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { CONVERSATIONTYPE } from 'app/entities/enumerations/conversationtype.model';

export interface IConversation {
  id: number;
  type?: keyof typeof CONVERSATIONTYPE | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  message?: IMessage | null;
  discrim?: IDiscrim | null;
}

export type NewConversation = Omit<IConversation, 'id'> & { id: null };
