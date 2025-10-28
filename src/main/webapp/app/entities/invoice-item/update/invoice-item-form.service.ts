import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IInvoiceItem, NewInvoiceItem } from '../invoice-item.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInvoiceItem for edit and NewInvoiceItemFormGroupInput for create.
 */
type InvoiceItemFormGroupInput = IInvoiceItem | PartialWithRequiredKeyOf<NewInvoiceItem>;

type InvoiceItemFormDefaults = Pick<NewInvoiceItem, 'id'>;

type InvoiceItemFormGroupContent = {
  id: FormControl<IInvoiceItem['id'] | NewInvoiceItem['id']>;
  itemName: FormControl<IInvoiceItem['itemName']>;
  description: FormControl<IInvoiceItem['description']>;
  qty: FormControl<IInvoiceItem['qty']>;
  price: FormControl<IInvoiceItem['price']>;
  discount: FormControl<IInvoiceItem['discount']>;
  total: FormControl<IInvoiceItem['total']>;
  dynamicData: FormControl<IInvoiceItem['dynamicData']>;
  auditInfo: FormControl<IInvoiceItem['auditInfo']>;
  discrim: FormControl<IInvoiceItem['discrim']>;
  invoice: FormControl<IInvoiceItem['invoice']>;
};

export type InvoiceItemFormGroup = FormGroup<InvoiceItemFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InvoiceItemFormService {
  createInvoiceItemFormGroup(invoiceItem: InvoiceItemFormGroupInput = { id: null }): InvoiceItemFormGroup {
    const invoiceItemRawValue = {
      ...this.getFormDefaults(),
      ...invoiceItem,
    };
    return new FormGroup<InvoiceItemFormGroupContent>({
      id: new FormControl(
        { value: invoiceItemRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      itemName: new FormControl(invoiceItemRawValue.itemName),
      description: new FormControl(invoiceItemRawValue.description),
      qty: new FormControl(invoiceItemRawValue.qty),
      price: new FormControl(invoiceItemRawValue.price),
      discount: new FormControl(invoiceItemRawValue.discount),
      total: new FormControl(invoiceItemRawValue.total),
      dynamicData: new FormControl(invoiceItemRawValue.dynamicData),
      auditInfo: new FormControl(invoiceItemRawValue.auditInfo),
      discrim: new FormControl(invoiceItemRawValue.discrim),
      invoice: new FormControl(invoiceItemRawValue.invoice),
    });
  }

  getInvoiceItem(form: InvoiceItemFormGroup): IInvoiceItem | NewInvoiceItem {
    return form.getRawValue() as IInvoiceItem | NewInvoiceItem;
  }

  resetForm(form: InvoiceItemFormGroup, invoiceItem: InvoiceItemFormGroupInput): void {
    const invoiceItemRawValue = { ...this.getFormDefaults(), ...invoiceItem };
    form.reset(
      {
        ...invoiceItemRawValue,
        id: { value: invoiceItemRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InvoiceItemFormDefaults {
    return {
      id: null,
    };
  }
}
