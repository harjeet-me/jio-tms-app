import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IInvoiceHistory, NewInvoiceHistory } from '../invoice-history.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInvoiceHistory for edit and NewInvoiceHistoryFormGroupInput for create.
 */
type InvoiceHistoryFormGroupInput = IInvoiceHistory | PartialWithRequiredKeyOf<NewInvoiceHistory>;

type InvoiceHistoryFormDefaults = Pick<NewInvoiceHistory, 'id'>;

type InvoiceHistoryFormGroupContent = {
  id: FormControl<IInvoiceHistory['id'] | NewInvoiceHistory['id']>;
  status: FormControl<IInvoiceHistory['status']>;
  comment: FormControl<IInvoiceHistory['comment']>;
  invoice: FormControl<IInvoiceHistory['invoice']>;
};

export type InvoiceHistoryFormGroup = FormGroup<InvoiceHistoryFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InvoiceHistoryFormService {
  createInvoiceHistoryFormGroup(invoiceHistory: InvoiceHistoryFormGroupInput = { id: null }): InvoiceHistoryFormGroup {
    const invoiceHistoryRawValue = {
      ...this.getFormDefaults(),
      ...invoiceHistory,
    };
    return new FormGroup<InvoiceHistoryFormGroupContent>({
      id: new FormControl(
        { value: invoiceHistoryRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      status: new FormControl(invoiceHistoryRawValue.status),
      comment: new FormControl(invoiceHistoryRawValue.comment),
      invoice: new FormControl(invoiceHistoryRawValue.invoice),
    });
  }

  getInvoiceHistory(form: InvoiceHistoryFormGroup): IInvoiceHistory | NewInvoiceHistory {
    return form.getRawValue() as IInvoiceHistory | NewInvoiceHistory;
  }

  resetForm(form: InvoiceHistoryFormGroup, invoiceHistory: InvoiceHistoryFormGroupInput): void {
    const invoiceHistoryRawValue = { ...this.getFormDefaults(), ...invoiceHistory };
    form.reset(
      {
        ...invoiceHistoryRawValue,
        id: { value: invoiceHistoryRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InvoiceHistoryFormDefaults {
    return {
      id: null,
    };
  }
}
