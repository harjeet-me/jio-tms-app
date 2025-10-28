import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IInvoice } from 'app/entities/invoice/invoice.model';

export interface IInvoiceItem {
  id: number;
  itemName?: string | null;
  description?: string | null;
  qty?: number | null;
  price?: number | null;
  discount?: number | null;
  total?: number | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  invoice?: IInvoice | null;
}

export type NewInvoiceItem = Omit<IInvoiceItem, 'id'> & { id: null };
