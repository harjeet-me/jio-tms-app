import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IConversation } from 'app/entities/conversation/conversation.model';

export interface IEmail {
  id: number;
  userto?: string | null;
  usercc?: string | null;
  userbcc?: string | null;
  subject?: string | null;
  message?: string | null;
  multipart?: boolean | null;
  htmlBody?: boolean | null;
  attachment?: string | null;
  attachmentContentType?: string | null;
  status?: string | null;
  created?: dayjs.Dayjs | null;
  dynamicData?: IDynamicData | null;
  files?: IFileEnvelope | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  conversation?: IConversation | null;
}

export type NewEmail = Omit<IEmail, 'id'> & { id: null };
