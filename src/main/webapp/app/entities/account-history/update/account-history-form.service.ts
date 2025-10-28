import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAccountHistory, NewAccountHistory } from '../account-history.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAccountHistory for edit and NewAccountHistoryFormGroupInput for create.
 */
type AccountHistoryFormGroupInput = IAccountHistory | PartialWithRequiredKeyOf<NewAccountHistory>;

type AccountHistoryFormDefaults = Pick<NewAccountHistory, 'id'>;

type AccountHistoryFormGroupContent = {
  id: FormControl<IAccountHistory['id'] | NewAccountHistory['id']>;
  enityName: FormControl<IAccountHistory['enityName']>;
  entityLink: FormControl<IAccountHistory['entityLink']>;
  action: FormControl<IAccountHistory['action']>;
};

export type AccountHistoryFormGroup = FormGroup<AccountHistoryFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AccountHistoryFormService {
  createAccountHistoryFormGroup(accountHistory: AccountHistoryFormGroupInput = { id: null }): AccountHistoryFormGroup {
    const accountHistoryRawValue = {
      ...this.getFormDefaults(),
      ...accountHistory,
    };
    return new FormGroup<AccountHistoryFormGroupContent>({
      id: new FormControl(
        { value: accountHistoryRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      enityName: new FormControl(accountHistoryRawValue.enityName),
      entityLink: new FormControl(accountHistoryRawValue.entityLink),
      action: new FormControl(accountHistoryRawValue.action),
    });
  }

  getAccountHistory(form: AccountHistoryFormGroup): IAccountHistory | NewAccountHistory {
    return form.getRawValue() as IAccountHistory | NewAccountHistory;
  }

  resetForm(form: AccountHistoryFormGroup, accountHistory: AccountHistoryFormGroupInput): void {
    const accountHistoryRawValue = { ...this.getFormDefaults(), ...accountHistory };
    form.reset(
      {
        ...accountHistoryRawValue,
        id: { value: accountHistoryRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AccountHistoryFormDefaults {
    return {
      id: null,
    };
  }
}
