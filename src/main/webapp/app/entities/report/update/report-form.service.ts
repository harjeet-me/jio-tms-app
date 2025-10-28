import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IReport, NewReport } from '../report.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IReport for edit and NewReportFormGroupInput for create.
 */
type ReportFormGroupInput = IReport | PartialWithRequiredKeyOf<NewReport>;

type ReportFormDefaults = Pick<NewReport, 'id'>;

type ReportFormGroupContent = {
  id: FormControl<IReport['id'] | NewReport['id']>;
  reportType: FormControl<IReport['reportType']>;
  description: FormControl<IReport['description']>;
  fromDate: FormControl<IReport['fromDate']>;
  toDate: FormControl<IReport['toDate']>;
  attachment: FormControl<IReport['attachment']>;
  attachmentContentType: FormControl<IReport['attachmentContentType']>;
  emailTo: FormControl<IReport['emailTo']>;
  dynamicData: FormControl<IReport['dynamicData']>;
  auditInfo: FormControl<IReport['auditInfo']>;
  discrim: FormControl<IReport['discrim']>;
};

export type ReportFormGroup = FormGroup<ReportFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ReportFormService {
  createReportFormGroup(report: ReportFormGroupInput = { id: null }): ReportFormGroup {
    const reportRawValue = {
      ...this.getFormDefaults(),
      ...report,
    };
    return new FormGroup<ReportFormGroupContent>({
      id: new FormControl(
        { value: reportRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      reportType: new FormControl(reportRawValue.reportType),
      description: new FormControl(reportRawValue.description),
      fromDate: new FormControl(reportRawValue.fromDate),
      toDate: new FormControl(reportRawValue.toDate),
      attachment: new FormControl(reportRawValue.attachment),
      attachmentContentType: new FormControl(reportRawValue.attachmentContentType),
      emailTo: new FormControl(reportRawValue.emailTo),
      dynamicData: new FormControl(reportRawValue.dynamicData),
      auditInfo: new FormControl(reportRawValue.auditInfo),
      discrim: new FormControl(reportRawValue.discrim),
    });
  }

  getReport(form: ReportFormGroup): IReport | NewReport {
    return form.getRawValue() as IReport | NewReport;
  }

  resetForm(form: ReportFormGroup, report: ReportFormGroupInput): void {
    const reportRawValue = { ...this.getFormDefaults(), ...report };
    form.reset(
      {
        ...reportRawValue,
        id: { value: reportRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ReportFormDefaults {
    return {
      id: null,
    };
  }
}
