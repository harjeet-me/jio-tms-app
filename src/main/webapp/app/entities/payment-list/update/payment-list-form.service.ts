import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IPaymentList, NewPaymentList } from '../payment-list.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPaymentList for edit and NewPaymentListFormGroupInput for create.
 */
type PaymentListFormGroupInput = IPaymentList | PartialWithRequiredKeyOf<NewPaymentList>;

type PaymentListFormDefaults = Pick<NewPaymentList, 'id'>;

type PaymentListFormGroupContent = {
  id: FormControl<IPaymentList['id'] | NewPaymentList['id']>;
};

export type PaymentListFormGroup = FormGroup<PaymentListFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PaymentListFormService {
  createPaymentListFormGroup(paymentList: PaymentListFormGroupInput = { id: null }): PaymentListFormGroup {
    const paymentListRawValue = {
      ...this.getFormDefaults(),
      ...paymentList,
    };
    return new FormGroup<PaymentListFormGroupContent>({
      id: new FormControl(
        { value: paymentListRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
    });
  }

  getPaymentList(form: PaymentListFormGroup): NewPaymentList {
    return form.getRawValue() as NewPaymentList;
  }

  resetForm(form: PaymentListFormGroup, paymentList: PaymentListFormGroupInput): void {
    const paymentListRawValue = { ...this.getFormDefaults(), ...paymentList };
    form.reset(
      {
        ...paymentListRawValue,
        id: { value: paymentListRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PaymentListFormDefaults {
    return {
      id: null,
    };
  }
}
