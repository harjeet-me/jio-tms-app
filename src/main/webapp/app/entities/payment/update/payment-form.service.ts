import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IPayment, NewPayment } from '../payment.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPayment for edit and NewPaymentFormGroupInput for create.
 */
type PaymentFormGroupInput = IPayment | PartialWithRequiredKeyOf<NewPayment>;

type PaymentFormDefaults = Pick<NewPayment, 'id'>;

type PaymentFormGroupContent = {
  id: FormControl<IPayment['id'] | NewPayment['id']>;
  invoiceNo: FormControl<IPayment['invoiceNo']>;
  payDate: FormControl<IPayment['payDate']>;
  payRefNo: FormControl<IPayment['payRefNo']>;
  mode: FormControl<IPayment['mode']>;
  ammount: FormControl<IPayment['ammount']>;
  unusedAmmount: FormControl<IPayment['unusedAmmount']>;
  dynamicData: FormControl<IPayment['dynamicData']>;
  auditInfo: FormControl<IPayment['auditInfo']>;
  discrim: FormControl<IPayment['discrim']>;
  customer: FormControl<IPayment['customer']>;
};

export type PaymentFormGroup = FormGroup<PaymentFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PaymentFormService {
  createPaymentFormGroup(payment: PaymentFormGroupInput = { id: null }): PaymentFormGroup {
    const paymentRawValue = {
      ...this.getFormDefaults(),
      ...payment,
    };
    return new FormGroup<PaymentFormGroupContent>({
      id: new FormControl(
        { value: paymentRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      invoiceNo: new FormControl(paymentRawValue.invoiceNo),
      payDate: new FormControl(paymentRawValue.payDate),
      payRefNo: new FormControl(paymentRawValue.payRefNo),
      mode: new FormControl(paymentRawValue.mode),
      ammount: new FormControl(paymentRawValue.ammount),
      unusedAmmount: new FormControl(paymentRawValue.unusedAmmount),
      dynamicData: new FormControl(paymentRawValue.dynamicData),
      auditInfo: new FormControl(paymentRawValue.auditInfo),
      discrim: new FormControl(paymentRawValue.discrim),
      customer: new FormControl(paymentRawValue.customer),
    });
  }

  getPayment(form: PaymentFormGroup): IPayment | NewPayment {
    return form.getRawValue() as IPayment | NewPayment;
  }

  resetForm(form: PaymentFormGroup, payment: PaymentFormGroupInput): void {
    const paymentRawValue = { ...this.getFormDefaults(), ...payment };
    form.reset(
      {
        ...paymentRawValue,
        id: { value: paymentRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PaymentFormDefaults {
    return {
      id: null,
    };
  }
}
