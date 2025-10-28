import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAccountingProfile, NewAccountingProfile } from '../accounting-profile.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAccountingProfile for edit and NewAccountingProfileFormGroupInput for create.
 */
type AccountingProfileFormGroupInput = IAccountingProfile | PartialWithRequiredKeyOf<NewAccountingProfile>;

type AccountingProfileFormDefaults = Pick<NewAccountingProfile, 'id'>;

type AccountingProfileFormGroupContent = {
  id: FormControl<IAccountingProfile['id'] | NewAccountingProfile['id']>;
  type: FormControl<IAccountingProfile['type']>;
  name: FormControl<IAccountingProfile['name']>;
  company: FormControl<IAccountingProfile['company']>;
  address: FormControl<IAccountingProfile['address']>;
  phone: FormControl<IAccountingProfile['phone']>;
  email: FormControl<IAccountingProfile['email']>;
  balance: FormControl<IAccountingProfile['balance']>;
  over30: FormControl<IAccountingProfile['over30']>;
  over60: FormControl<IAccountingProfile['over60']>;
  over90: FormControl<IAccountingProfile['over90']>;
  profile: FormControl<IAccountingProfile['profile']>;
  dynamicData: FormControl<IAccountingProfile['dynamicData']>;
  auditInfo: FormControl<IAccountingProfile['auditInfo']>;
  discrim: FormControl<IAccountingProfile['discrim']>;
};

export type AccountingProfileFormGroup = FormGroup<AccountingProfileFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AccountingProfileFormService {
  createAccountingProfileFormGroup(accountingProfile: AccountingProfileFormGroupInput = { id: null }): AccountingProfileFormGroup {
    const accountingProfileRawValue = {
      ...this.getFormDefaults(),
      ...accountingProfile,
    };
    return new FormGroup<AccountingProfileFormGroupContent>({
      id: new FormControl(
        { value: accountingProfileRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      type: new FormControl(accountingProfileRawValue.type),
      name: new FormControl(accountingProfileRawValue.name),
      company: new FormControl(accountingProfileRawValue.company),
      address: new FormControl(accountingProfileRawValue.address),
      phone: new FormControl(accountingProfileRawValue.phone),
      email: new FormControl(accountingProfileRawValue.email),
      balance: new FormControl(accountingProfileRawValue.balance),
      over30: new FormControl(accountingProfileRawValue.over30),
      over60: new FormControl(accountingProfileRawValue.over60),
      over90: new FormControl(accountingProfileRawValue.over90),
      profile: new FormControl(accountingProfileRawValue.profile),
      dynamicData: new FormControl(accountingProfileRawValue.dynamicData),
      auditInfo: new FormControl(accountingProfileRawValue.auditInfo),
      discrim: new FormControl(accountingProfileRawValue.discrim),
    });
  }

  getAccountingProfile(form: AccountingProfileFormGroup): IAccountingProfile | NewAccountingProfile {
    return form.getRawValue() as IAccountingProfile | NewAccountingProfile;
  }

  resetForm(form: AccountingProfileFormGroup, accountingProfile: AccountingProfileFormGroupInput): void {
    const accountingProfileRawValue = { ...this.getFormDefaults(), ...accountingProfile };
    form.reset(
      {
        ...accountingProfileRawValue,
        id: { value: accountingProfileRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AccountingProfileFormDefaults {
    return {
      id: null,
    };
  }
}
