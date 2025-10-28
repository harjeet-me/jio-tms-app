import dayjs from 'dayjs/esm';

import { IInvoice, NewInvoice } from './invoice.model';

export const sampleWithRequiredData: IInvoice = {
  id: 29050,
};

export const sampleWithPartialData: IInvoice = {
  id: 19686,
  invoiceNo: 'shirk attribute quietly',
  invoiceSubTotal: 3318.16,
  invoiceTotal: 1491.53,
  refOption2: 'SHIPMENT_NO',
  refOption3: 'ORDER_NO',
  invoiceDueDate: dayjs('2025-10-27'),
  status: 'PARTIALLY_PAID',
  remarks: 'duh',
  advance: 29292.26,
};

export const sampleWithFullData: IInvoice = {
  id: 19628,
  orderNo: 'yesterday times',
  invoiceNo: 'on',
  taxRate: 31696.94,
  taxType: 'GST',
  currency: 'INR',
  invoiceTaxTotal: 20663.12,
  invoiceSubTotal: 23904.29,
  invoiceTotal: 12358.82,
  invoiceDate: dayjs('2025-10-28'),
  invoicePaidDate: dayjs('2025-10-28'),
  refOption1: 'PO_NUMBER',
  refValue1: 'cork showboat bravely',
  refOption2: 'BOOKING_NO',
  refValue2: 'alongside excepting',
  refOption3: 'SHIPMENT_NO',
  refValue3: 'whoever editor',
  payRefNo: 'decisive for whether',
  invoiceDueDate: dayjs('2025-10-28'),
  status: 'DRAFT',
  invoicePdf: '../fake-data/blob/hipster.png',
  invoicePdfContentType: 'unknown',
  remarks: 'please accredit',
  customerInfo: 'diligently zowie',
  payterm: 'correctly pale',
  balance: 17497.56,
  advance: 3562.26,
  discount: 18165.72,
};

export const sampleWithNewData: NewInvoice = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
