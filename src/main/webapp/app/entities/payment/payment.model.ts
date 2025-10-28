import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ICustomer } from 'app/entities/customer/customer.model';
import { PayMode } from 'app/entities/enumerations/pay-mode.model';

export interface IPayment {
  id: number;
  invoiceNo?: string | null;
  payDate?: dayjs.Dayjs | null;
  payRefNo?: string | null;
  mode?: keyof typeof PayMode | null;
  ammount?: number | null;
  unusedAmmount?: number | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  customer?: ICustomer | null;
}

export type NewPayment = Omit<IPayment, 'id'> & { id: null };
