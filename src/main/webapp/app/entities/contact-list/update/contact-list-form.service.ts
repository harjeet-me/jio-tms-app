import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IContactList, NewContactList } from '../contact-list.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IContactList for edit and NewContactListFormGroupInput for create.
 */
type ContactListFormGroupInput = IContactList | PartialWithRequiredKeyOf<NewContactList>;

type ContactListFormDefaults = Pick<NewContactList, 'id'>;

type ContactListFormGroupContent = {
  id: FormControl<IContactList['id'] | NewContactList['id']>;
  name: FormControl<IContactList['name']>;
  dynamicData: FormControl<IContactList['dynamicData']>;
  auditInfo: FormControl<IContactList['auditInfo']>;
  discrim: FormControl<IContactList['discrim']>;
};

export type ContactListFormGroup = FormGroup<ContactListFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ContactListFormService {
  createContactListFormGroup(contactList: ContactListFormGroupInput = { id: null }): ContactListFormGroup {
    const contactListRawValue = {
      ...this.getFormDefaults(),
      ...contactList,
    };
    return new FormGroup<ContactListFormGroupContent>({
      id: new FormControl(
        { value: contactListRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(contactListRawValue.name),
      dynamicData: new FormControl(contactListRawValue.dynamicData),
      auditInfo: new FormControl(contactListRawValue.auditInfo),
      discrim: new FormControl(contactListRawValue.discrim),
    });
  }

  getContactList(form: ContactListFormGroup): IContactList | NewContactList {
    return form.getRawValue() as IContactList | NewContactList;
  }

  resetForm(form: ContactListFormGroup, contactList: ContactListFormGroupInput): void {
    const contactListRawValue = { ...this.getFormDefaults(), ...contactList };
    form.reset(
      {
        ...contactListRawValue,
        id: { value: contactListRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ContactListFormDefaults {
    return {
      id: null,
    };
  }
}
