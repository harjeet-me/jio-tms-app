import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IInsurance, NewInsurance } from '../insurance.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInsurance for edit and NewInsuranceFormGroupInput for create.
 */
type InsuranceFormGroupInput = IInsurance | PartialWithRequiredKeyOf<NewInsurance>;

type InsuranceFormDefaults = Pick<NewInsurance, 'id'>;

type InsuranceFormGroupContent = {
  id: FormControl<IInsurance['id'] | NewInsurance['id']>;
  providerName: FormControl<IInsurance['providerName']>;
  issueDate: FormControl<IInsurance['issueDate']>;
  expiryDate: FormControl<IInsurance['expiryDate']>;
  policyDocument: FormControl<IInsurance['policyDocument']>;
  policyDocumentContentType: FormControl<IInsurance['policyDocumentContentType']>;
  coverageStatement: FormControl<IInsurance['coverageStatement']>;
  dynamicData: FormControl<IInsurance['dynamicData']>;
  auditInfo: FormControl<IInsurance['auditInfo']>;
  discrim: FormControl<IInsurance['discrim']>;
};

export type InsuranceFormGroup = FormGroup<InsuranceFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InsuranceFormService {
  createInsuranceFormGroup(insurance: InsuranceFormGroupInput = { id: null }): InsuranceFormGroup {
    const insuranceRawValue = {
      ...this.getFormDefaults(),
      ...insurance,
    };
    return new FormGroup<InsuranceFormGroupContent>({
      id: new FormControl(
        { value: insuranceRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      providerName: new FormControl(insuranceRawValue.providerName),
      issueDate: new FormControl(insuranceRawValue.issueDate),
      expiryDate: new FormControl(insuranceRawValue.expiryDate),
      policyDocument: new FormControl(insuranceRawValue.policyDocument),
      policyDocumentContentType: new FormControl(insuranceRawValue.policyDocumentContentType),
      coverageStatement: new FormControl(insuranceRawValue.coverageStatement),
      dynamicData: new FormControl(insuranceRawValue.dynamicData),
      auditInfo: new FormControl(insuranceRawValue.auditInfo),
      discrim: new FormControl(insuranceRawValue.discrim),
    });
  }

  getInsurance(form: InsuranceFormGroup): IInsurance | NewInsurance {
    return form.getRawValue() as IInsurance | NewInsurance;
  }

  resetForm(form: InsuranceFormGroup, insurance: InsuranceFormGroupInput): void {
    const insuranceRawValue = { ...this.getFormDefaults(), ...insurance };
    form.reset(
      {
        ...insuranceRawValue,
        id: { value: insuranceRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InsuranceFormDefaults {
    return {
      id: null,
    };
  }
}
