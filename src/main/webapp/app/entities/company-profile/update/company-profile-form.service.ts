import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ICompanyProfile, NewCompanyProfile } from '../company-profile.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICompanyProfile for edit and NewCompanyProfileFormGroupInput for create.
 */
type CompanyProfileFormGroupInput = ICompanyProfile | PartialWithRequiredKeyOf<NewCompanyProfile>;

type CompanyProfileFormDefaults = Pick<NewCompanyProfile, 'id' | 'active'>;

type CompanyProfileFormGroupContent = {
  id: FormControl<ICompanyProfile['id'] | NewCompanyProfile['id']>;
  active: FormControl<ICompanyProfile['active']>;
  company: FormControl<ICompanyProfile['company']>;
  address: FormControl<ICompanyProfile['address']>;
  streetAddress: FormControl<ICompanyProfile['streetAddress']>;
  city: FormControl<ICompanyProfile['city']>;
  stateProvince: FormControl<ICompanyProfile['stateProvince']>;
  country: FormControl<ICompanyProfile['country']>;
  postalCode: FormControl<ICompanyProfile['postalCode']>;
  email: FormControl<ICompanyProfile['email']>;
  website: FormControl<ICompanyProfile['website']>;
  phoneNumber: FormControl<ICompanyProfile['phoneNumber']>;
  dot: FormControl<ICompanyProfile['dot']>;
  mc: FormControl<ICompanyProfile['mc']>;
  companyLogo: FormControl<ICompanyProfile['companyLogo']>;
  companyLogoContentType: FormControl<ICompanyProfile['companyLogoContentType']>;
  profileStatus: FormControl<ICompanyProfile['profileStatus']>;
  preffredCurrency: FormControl<ICompanyProfile['preffredCurrency']>;
  dynamicData: FormControl<ICompanyProfile['dynamicData']>;
  auditInfo: FormControl<ICompanyProfile['auditInfo']>;
  discrim: FormControl<ICompanyProfile['discrim']>;
};

export type CompanyProfileFormGroup = FormGroup<CompanyProfileFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CompanyProfileFormService {
  createCompanyProfileFormGroup(companyProfile: CompanyProfileFormGroupInput = { id: null }): CompanyProfileFormGroup {
    const companyProfileRawValue = {
      ...this.getFormDefaults(),
      ...companyProfile,
    };
    return new FormGroup<CompanyProfileFormGroupContent>({
      id: new FormControl(
        { value: companyProfileRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      active: new FormControl(companyProfileRawValue.active),
      company: new FormControl(companyProfileRawValue.company),
      address: new FormControl(companyProfileRawValue.address),
      streetAddress: new FormControl(companyProfileRawValue.streetAddress),
      city: new FormControl(companyProfileRawValue.city),
      stateProvince: new FormControl(companyProfileRawValue.stateProvince),
      country: new FormControl(companyProfileRawValue.country),
      postalCode: new FormControl(companyProfileRawValue.postalCode),
      email: new FormControl(companyProfileRawValue.email),
      website: new FormControl(companyProfileRawValue.website),
      phoneNumber: new FormControl(companyProfileRawValue.phoneNumber),
      dot: new FormControl(companyProfileRawValue.dot),
      mc: new FormControl(companyProfileRawValue.mc),
      companyLogo: new FormControl(companyProfileRawValue.companyLogo),
      companyLogoContentType: new FormControl(companyProfileRawValue.companyLogoContentType),
      profileStatus: new FormControl(companyProfileRawValue.profileStatus),
      preffredCurrency: new FormControl(companyProfileRawValue.preffredCurrency),
      dynamicData: new FormControl(companyProfileRawValue.dynamicData),
      auditInfo: new FormControl(companyProfileRawValue.auditInfo),
      discrim: new FormControl(companyProfileRawValue.discrim),
    });
  }

  getCompanyProfile(form: CompanyProfileFormGroup): ICompanyProfile | NewCompanyProfile {
    return form.getRawValue() as ICompanyProfile | NewCompanyProfile;
  }

  resetForm(form: CompanyProfileFormGroup, companyProfile: CompanyProfileFormGroupInput): void {
    const companyProfileRawValue = { ...this.getFormDefaults(), ...companyProfile };
    form.reset(
      {
        ...companyProfileRawValue,
        id: { value: companyProfileRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): CompanyProfileFormDefaults {
    return {
      id: null,
      active: false,
    };
  }
}
