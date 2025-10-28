import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ReportType } from 'app/entities/enumerations/report-type.model';

export interface IReport {
  id: number;
  reportType?: keyof typeof ReportType | null;
  description?: string | null;
  fromDate?: dayjs.Dayjs | null;
  toDate?: dayjs.Dayjs | null;
  attachment?: string | null;
  attachmentContentType?: string | null;
  emailTo?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
}

export type NewReport = Omit<IReport, 'id'> & { id: null };
