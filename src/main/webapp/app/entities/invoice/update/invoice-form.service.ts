import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IInvoice, NewInvoice } from '../invoice.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInvoice for edit and NewInvoiceFormGroupInput for create.
 */
type InvoiceFormGroupInput = IInvoice | PartialWithRequiredKeyOf<NewInvoice>;

type InvoiceFormDefaults = Pick<NewInvoice, 'id' | 'invoiceReports'>;

type InvoiceFormGroupContent = {
  id: FormControl<IInvoice['id'] | NewInvoice['id']>;
  orderNo: FormControl<IInvoice['orderNo']>;
  invoiceNo: FormControl<IInvoice['invoiceNo']>;
  taxRate: FormControl<IInvoice['taxRate']>;
  taxType: FormControl<IInvoice['taxType']>;
  currency: FormControl<IInvoice['currency']>;
  invoiceTaxTotal: FormControl<IInvoice['invoiceTaxTotal']>;
  invoiceSubTotal: FormControl<IInvoice['invoiceSubTotal']>;
  invoiceTotal: FormControl<IInvoice['invoiceTotal']>;
  invoiceDate: FormControl<IInvoice['invoiceDate']>;
  invoicePaidDate: FormControl<IInvoice['invoicePaidDate']>;
  refOption1: FormControl<IInvoice['refOption1']>;
  refValue1: FormControl<IInvoice['refValue1']>;
  refOption2: FormControl<IInvoice['refOption2']>;
  refValue2: FormControl<IInvoice['refValue2']>;
  refOption3: FormControl<IInvoice['refOption3']>;
  refValue3: FormControl<IInvoice['refValue3']>;
  payRefNo: FormControl<IInvoice['payRefNo']>;
  invoiceDueDate: FormControl<IInvoice['invoiceDueDate']>;
  status: FormControl<IInvoice['status']>;
  invoicePdf: FormControl<IInvoice['invoicePdf']>;
  invoicePdfContentType: FormControl<IInvoice['invoicePdfContentType']>;
  remarks: FormControl<IInvoice['remarks']>;
  customerInfo: FormControl<IInvoice['customerInfo']>;
  payterm: FormControl<IInvoice['payterm']>;
  balance: FormControl<IInvoice['balance']>;
  advance: FormControl<IInvoice['advance']>;
  discount: FormControl<IInvoice['discount']>;
  dynamicData: FormControl<IInvoice['dynamicData']>;
  auditInfo: FormControl<IInvoice['auditInfo']>;
  conversation: FormControl<IInvoice['conversation']>;
  files: FormControl<IInvoice['files']>;
  discrim: FormControl<IInvoice['discrim']>;
  trip: FormControl<IInvoice['trip']>;
  customer: FormControl<IInvoice['customer']>;
  invoiceReports: FormControl<IInvoice['invoiceReports']>;
};

export type InvoiceFormGroup = FormGroup<InvoiceFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InvoiceFormService {
  createInvoiceFormGroup(invoice: InvoiceFormGroupInput = { id: null }): InvoiceFormGroup {
    const invoiceRawValue = {
      ...this.getFormDefaults(),
      ...invoice,
    };
    return new FormGroup<InvoiceFormGroupContent>({
      id: new FormControl(
        { value: invoiceRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      orderNo: new FormControl(invoiceRawValue.orderNo),
      invoiceNo: new FormControl(invoiceRawValue.invoiceNo),
      taxRate: new FormControl(invoiceRawValue.taxRate),
      taxType: new FormControl(invoiceRawValue.taxType),
      currency: new FormControl(invoiceRawValue.currency),
      invoiceTaxTotal: new FormControl(invoiceRawValue.invoiceTaxTotal),
      invoiceSubTotal: new FormControl(invoiceRawValue.invoiceSubTotal),
      invoiceTotal: new FormControl(invoiceRawValue.invoiceTotal),
      invoiceDate: new FormControl(invoiceRawValue.invoiceDate),
      invoicePaidDate: new FormControl(invoiceRawValue.invoicePaidDate),
      refOption1: new FormControl(invoiceRawValue.refOption1),
      refValue1: new FormControl(invoiceRawValue.refValue1),
      refOption2: new FormControl(invoiceRawValue.refOption2),
      refValue2: new FormControl(invoiceRawValue.refValue2),
      refOption3: new FormControl(invoiceRawValue.refOption3),
      refValue3: new FormControl(invoiceRawValue.refValue3),
      payRefNo: new FormControl(invoiceRawValue.payRefNo),
      invoiceDueDate: new FormControl(invoiceRawValue.invoiceDueDate),
      status: new FormControl(invoiceRawValue.status),
      invoicePdf: new FormControl(invoiceRawValue.invoicePdf),
      invoicePdfContentType: new FormControl(invoiceRawValue.invoicePdfContentType),
      remarks: new FormControl(invoiceRawValue.remarks),
      customerInfo: new FormControl(invoiceRawValue.customerInfo),
      payterm: new FormControl(invoiceRawValue.payterm),
      balance: new FormControl(invoiceRawValue.balance),
      advance: new FormControl(invoiceRawValue.advance),
      discount: new FormControl(invoiceRawValue.discount),
      dynamicData: new FormControl(invoiceRawValue.dynamicData),
      auditInfo: new FormControl(invoiceRawValue.auditInfo),
      conversation: new FormControl(invoiceRawValue.conversation),
      files: new FormControl(invoiceRawValue.files),
      discrim: new FormControl(invoiceRawValue.discrim),
      trip: new FormControl(invoiceRawValue.trip),
      customer: new FormControl(invoiceRawValue.customer),
      invoiceReports: new FormControl(invoiceRawValue.invoiceReports ?? []),
    });
  }

  getInvoice(form: InvoiceFormGroup): IInvoice | NewInvoice {
    return form.getRawValue() as IInvoice | NewInvoice;
  }

  resetForm(form: InvoiceFormGroup, invoice: InvoiceFormGroupInput): void {
    const invoiceRawValue = { ...this.getFormDefaults(), ...invoice };
    form.reset(
      {
        ...invoiceRawValue,
        id: { value: invoiceRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InvoiceFormDefaults {
    return {
      id: null,
      invoiceReports: [],
    };
  }
}
