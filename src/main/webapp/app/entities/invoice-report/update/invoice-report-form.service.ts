import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IInvoiceReport, NewInvoiceReport } from '../invoice-report.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInvoiceReport for edit and NewInvoiceReportFormGroupInput for create.
 */
type InvoiceReportFormGroupInput = IInvoiceReport | PartialWithRequiredKeyOf<NewInvoiceReport>;

type InvoiceReportFormDefaults = Pick<NewInvoiceReport, 'id' | 'invoices'>;

type InvoiceReportFormGroupContent = {
  id: FormControl<IInvoiceReport['id'] | NewInvoiceReport['id']>;
  customer: FormControl<IInvoiceReport['customer']>;
  fromDate: FormControl<IInvoiceReport['fromDate']>;
  toDate: FormControl<IInvoiceReport['toDate']>;
  remarks: FormControl<IInvoiceReport['remarks']>;
  invoiceReport: FormControl<IInvoiceReport['invoiceReport']>;
  invoiceReportContentType: FormControl<IInvoiceReport['invoiceReportContentType']>;
  invoices: FormControl<IInvoiceReport['invoices']>;
};

export type InvoiceReportFormGroup = FormGroup<InvoiceReportFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InvoiceReportFormService {
  createInvoiceReportFormGroup(invoiceReport: InvoiceReportFormGroupInput = { id: null }): InvoiceReportFormGroup {
    const invoiceReportRawValue = {
      ...this.getFormDefaults(),
      ...invoiceReport,
    };
    return new FormGroup<InvoiceReportFormGroupContent>({
      id: new FormControl(
        { value: invoiceReportRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      customer: new FormControl(invoiceReportRawValue.customer),
      fromDate: new FormControl(invoiceReportRawValue.fromDate),
      toDate: new FormControl(invoiceReportRawValue.toDate),
      remarks: new FormControl(invoiceReportRawValue.remarks),
      invoiceReport: new FormControl(invoiceReportRawValue.invoiceReport),
      invoiceReportContentType: new FormControl(invoiceReportRawValue.invoiceReportContentType),
      invoices: new FormControl(invoiceReportRawValue.invoices ?? []),
    });
  }

  getInvoiceReport(form: InvoiceReportFormGroup): IInvoiceReport | NewInvoiceReport {
    return form.getRawValue() as IInvoiceReport | NewInvoiceReport;
  }

  resetForm(form: InvoiceReportFormGroup, invoiceReport: InvoiceReportFormGroupInput): void {
    const invoiceReportRawValue = { ...this.getFormDefaults(), ...invoiceReport };
    form.reset(
      {
        ...invoiceReportRawValue,
        id: { value: invoiceReportRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InvoiceReportFormDefaults {
    return {
      id: null,
      invoices: [],
    };
  }
}
