import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ICustomer } from 'app/entities/customer/customer.model';

export interface IProductItem {
  id: number;
  itemName?: string | null;
  description?: string | null;
  defaultQty?: number | null;
  price?: number | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  customers?: ICustomer[] | null;
}

export type NewProductItem = Omit<IProductItem, 'id'> & { id: null };
