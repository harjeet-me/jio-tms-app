import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';

export interface IFileSystem {
  id: number;
  name?: string | null;
  data?: string | null;
  dataContentType?: string | null;
  ext?: boolean | null;
  extDirctory?: string | null;
  url?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  fileEnvelope?: IFileEnvelope | null;
}

export type NewFileSystem = Omit<IFileSystem, 'id'> & { id: null };
