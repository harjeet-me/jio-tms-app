import { IInvoice } from 'app/entities/invoice/invoice.model';
import { InvoiceStatus } from 'app/entities/enumerations/invoice-status.model';

export interface IInvoiceHistory {
  id: number;
  status?: keyof typeof InvoiceStatus | null;
  comment?: string | null;
  invoice?: IInvoice | null;
}

export type NewInvoiceHistory = Omit<IInvoiceHistory, 'id'> & { id: null };
