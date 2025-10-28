import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IAccountingProfile } from 'app/entities/accounting-profile/accounting-profile.model';
import { TransactionType } from 'app/entities/enumerations/transaction-type.model';

export interface ITransaction {
  id: number;
  type?: keyof typeof TransactionType | null;
  ref?: string | null;
  description?: string | null;
  amt?: number | null;
  custId?: number | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  account?: IAccountingProfile | null;
}

export type NewTransaction = Omit<ITransaction, 'id'> & { id: null };
