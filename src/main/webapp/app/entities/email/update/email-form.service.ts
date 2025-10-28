import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IEmail, NewEmail } from '../email.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEmail for edit and NewEmailFormGroupInput for create.
 */
type EmailFormGroupInput = IEmail | PartialWithRequiredKeyOf<NewEmail>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IEmail | NewEmail> = Omit<T, 'created'> & {
  created?: string | null;
};

type EmailFormRawValue = FormValueOf<IEmail>;

type NewEmailFormRawValue = FormValueOf<NewEmail>;

type EmailFormDefaults = Pick<NewEmail, 'id' | 'multipart' | 'htmlBody' | 'created'>;

type EmailFormGroupContent = {
  id: FormControl<EmailFormRawValue['id'] | NewEmail['id']>;
  userto: FormControl<EmailFormRawValue['userto']>;
  usercc: FormControl<EmailFormRawValue['usercc']>;
  userbcc: FormControl<EmailFormRawValue['userbcc']>;
  subject: FormControl<EmailFormRawValue['subject']>;
  message: FormControl<EmailFormRawValue['message']>;
  multipart: FormControl<EmailFormRawValue['multipart']>;
  htmlBody: FormControl<EmailFormRawValue['htmlBody']>;
  attachment: FormControl<EmailFormRawValue['attachment']>;
  attachmentContentType: FormControl<EmailFormRawValue['attachmentContentType']>;
  status: FormControl<EmailFormRawValue['status']>;
  created: FormControl<EmailFormRawValue['created']>;
  dynamicData: FormControl<EmailFormRawValue['dynamicData']>;
  files: FormControl<EmailFormRawValue['files']>;
  auditInfo: FormControl<EmailFormRawValue['auditInfo']>;
  discrim: FormControl<EmailFormRawValue['discrim']>;
  conversation: FormControl<EmailFormRawValue['conversation']>;
};

export type EmailFormGroup = FormGroup<EmailFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EmailFormService {
  createEmailFormGroup(email: EmailFormGroupInput = { id: null }): EmailFormGroup {
    const emailRawValue = this.convertEmailToEmailRawValue({
      ...this.getFormDefaults(),
      ...email,
    });
    return new FormGroup<EmailFormGroupContent>({
      id: new FormControl(
        { value: emailRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      userto: new FormControl(emailRawValue.userto),
      usercc: new FormControl(emailRawValue.usercc),
      userbcc: new FormControl(emailRawValue.userbcc),
      subject: new FormControl(emailRawValue.subject),
      message: new FormControl(emailRawValue.message),
      multipart: new FormControl(emailRawValue.multipart),
      htmlBody: new FormControl(emailRawValue.htmlBody),
      attachment: new FormControl(emailRawValue.attachment),
      attachmentContentType: new FormControl(emailRawValue.attachmentContentType),
      status: new FormControl(emailRawValue.status),
      created: new FormControl(emailRawValue.created),
      dynamicData: new FormControl(emailRawValue.dynamicData),
      files: new FormControl(emailRawValue.files),
      auditInfo: new FormControl(emailRawValue.auditInfo),
      discrim: new FormControl(emailRawValue.discrim),
      conversation: new FormControl(emailRawValue.conversation),
    });
  }

  getEmail(form: EmailFormGroup): IEmail | NewEmail {
    return this.convertEmailRawValueToEmail(form.getRawValue() as EmailFormRawValue | NewEmailFormRawValue);
  }

  resetForm(form: EmailFormGroup, email: EmailFormGroupInput): void {
    const emailRawValue = this.convertEmailToEmailRawValue({ ...this.getFormDefaults(), ...email });
    form.reset(
      {
        ...emailRawValue,
        id: { value: emailRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): EmailFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      multipart: false,
      htmlBody: false,
      created: currentTime,
    };
  }

  private convertEmailRawValueToEmail(rawEmail: EmailFormRawValue | NewEmailFormRawValue): IEmail | NewEmail {
    return {
      ...rawEmail,
      created: dayjs(rawEmail.created, DATE_TIME_FORMAT),
    };
  }

  private convertEmailToEmailRawValue(
    email: IEmail | (Partial<NewEmail> & EmailFormDefaults),
  ): EmailFormRawValue | PartialWithRequiredKeyOf<NewEmailFormRawValue> {
    return {
      ...email,
      created: email.created ? email.created.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
