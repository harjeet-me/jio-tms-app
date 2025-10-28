import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { IConversation } from 'app/entities/conversation/conversation.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';

export interface IDriver {
  id: number;
  company?: string | null;
  firstName?: string | null;
  lastName?: string | null;
  email?: string | null;
  phoneNumber?: number | null;
  licenceNumber?: string | null;
  dob?: dayjs.Dayjs | null;
  companyJoinedOn?: dayjs.Dayjs | null;
  companyLeftOn?: dayjs.Dayjs | null;
  image?: string | null;
  imageContentType?: string | null;
  licenceImage?: string | null;
  licenceImageContentType?: string | null;
  remarks?: string | null;
  contractDoc?: string | null;
  contractDocContentType?: string | null;
  status?: keyof typeof ToggleStatus | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  files?: IFileEnvelope | null;
  conversation?: IConversation | null;
  discrim?: IDiscrim | null;
}

export type NewDriver = Omit<IDriver, 'id'> & { id: null };
