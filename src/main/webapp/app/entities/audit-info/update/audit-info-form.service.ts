import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IAuditInfo, NewAuditInfo } from '../audit-info.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAuditInfo for edit and NewAuditInfoFormGroupInput for create.
 */
type AuditInfoFormGroupInput = IAuditInfo | PartialWithRequiredKeyOf<NewAuditInfo>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAuditInfo | NewAuditInfo> = Omit<T, 'createdDate' | 'lastModifiedDate'> & {
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type AuditInfoFormRawValue = FormValueOf<IAuditInfo>;

type NewAuditInfoFormRawValue = FormValueOf<NewAuditInfo>;

type AuditInfoFormDefaults = Pick<NewAuditInfo, 'id' | 'createdDate' | 'lastModifiedDate'>;

type AuditInfoFormGroupContent = {
  id: FormControl<AuditInfoFormRawValue['id'] | NewAuditInfo['id']>;
  createdDate: FormControl<AuditInfoFormRawValue['createdDate']>;
  createdBy: FormControl<AuditInfoFormRawValue['createdBy']>;
  lastModifiedDate: FormControl<AuditInfoFormRawValue['lastModifiedDate']>;
  lastModifiedBy: FormControl<AuditInfoFormRawValue['lastModifiedBy']>;
};

export type AuditInfoFormGroup = FormGroup<AuditInfoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AuditInfoFormService {
  createAuditInfoFormGroup(auditInfo: AuditInfoFormGroupInput = { id: null }): AuditInfoFormGroup {
    const auditInfoRawValue = this.convertAuditInfoToAuditInfoRawValue({
      ...this.getFormDefaults(),
      ...auditInfo,
    });
    return new FormGroup<AuditInfoFormGroupContent>({
      id: new FormControl(
        { value: auditInfoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      createdDate: new FormControl(auditInfoRawValue.createdDate),
      createdBy: new FormControl(auditInfoRawValue.createdBy),
      lastModifiedDate: new FormControl(auditInfoRawValue.lastModifiedDate),
      lastModifiedBy: new FormControl(auditInfoRawValue.lastModifiedBy),
    });
  }

  getAuditInfo(form: AuditInfoFormGroup): IAuditInfo | NewAuditInfo {
    return this.convertAuditInfoRawValueToAuditInfo(form.getRawValue() as AuditInfoFormRawValue | NewAuditInfoFormRawValue);
  }

  resetForm(form: AuditInfoFormGroup, auditInfo: AuditInfoFormGroupInput): void {
    const auditInfoRawValue = this.convertAuditInfoToAuditInfoRawValue({ ...this.getFormDefaults(), ...auditInfo });
    form.reset(
      {
        ...auditInfoRawValue,
        id: { value: auditInfoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AuditInfoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      createdDate: currentTime,
      lastModifiedDate: currentTime,
    };
  }

  private convertAuditInfoRawValueToAuditInfo(rawAuditInfo: AuditInfoFormRawValue | NewAuditInfoFormRawValue): IAuditInfo | NewAuditInfo {
    return {
      ...rawAuditInfo,
      createdDate: dayjs(rawAuditInfo.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawAuditInfo.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertAuditInfoToAuditInfoRawValue(
    auditInfo: IAuditInfo | (Partial<NewAuditInfo> & AuditInfoFormDefaults),
  ): AuditInfoFormRawValue | PartialWithRequiredKeyOf<NewAuditInfoFormRawValue> {
    return {
      ...auditInfo,
      createdDate: auditInfo.createdDate ? auditInfo.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: auditInfo.lastModifiedDate ? auditInfo.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
