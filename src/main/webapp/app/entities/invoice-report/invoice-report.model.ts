import dayjs from 'dayjs/esm';
import { IInvoice } from 'app/entities/invoice/invoice.model';

export interface IInvoiceReport {
  id: number;
  customer?: number | null;
  fromDate?: dayjs.Dayjs | null;
  toDate?: dayjs.Dayjs | null;
  remarks?: string | null;
  invoiceReport?: string | null;
  invoiceReportContentType?: string | null;
  invoices?: IInvoice[] | null;
}

export type NewInvoiceReport = Omit<IInvoiceReport, 'id'> & { id: null };
