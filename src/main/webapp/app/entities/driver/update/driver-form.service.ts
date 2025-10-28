import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDriver, NewDriver } from '../driver.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDriver for edit and NewDriverFormGroupInput for create.
 */
type DriverFormGroupInput = IDriver | PartialWithRequiredKeyOf<NewDriver>;

type DriverFormDefaults = Pick<NewDriver, 'id'>;

type DriverFormGroupContent = {
  id: FormControl<IDriver['id'] | NewDriver['id']>;
  company: FormControl<IDriver['company']>;
  firstName: FormControl<IDriver['firstName']>;
  lastName: FormControl<IDriver['lastName']>;
  email: FormControl<IDriver['email']>;
  phoneNumber: FormControl<IDriver['phoneNumber']>;
  licenceNumber: FormControl<IDriver['licenceNumber']>;
  dob: FormControl<IDriver['dob']>;
  companyJoinedOn: FormControl<IDriver['companyJoinedOn']>;
  companyLeftOn: FormControl<IDriver['companyLeftOn']>;
  image: FormControl<IDriver['image']>;
  imageContentType: FormControl<IDriver['imageContentType']>;
  licenceImage: FormControl<IDriver['licenceImage']>;
  licenceImageContentType: FormControl<IDriver['licenceImageContentType']>;
  remarks: FormControl<IDriver['remarks']>;
  contractDoc: FormControl<IDriver['contractDoc']>;
  contractDocContentType: FormControl<IDriver['contractDocContentType']>;
  status: FormControl<IDriver['status']>;
  dynamicData: FormControl<IDriver['dynamicData']>;
  auditInfo: FormControl<IDriver['auditInfo']>;
  files: FormControl<IDriver['files']>;
  conversation: FormControl<IDriver['conversation']>;
  discrim: FormControl<IDriver['discrim']>;
};

export type DriverFormGroup = FormGroup<DriverFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DriverFormService {
  createDriverFormGroup(driver: DriverFormGroupInput = { id: null }): DriverFormGroup {
    const driverRawValue = {
      ...this.getFormDefaults(),
      ...driver,
    };
    return new FormGroup<DriverFormGroupContent>({
      id: new FormControl(
        { value: driverRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      company: new FormControl(driverRawValue.company),
      firstName: new FormControl(driverRawValue.firstName),
      lastName: new FormControl(driverRawValue.lastName),
      email: new FormControl(driverRawValue.email),
      phoneNumber: new FormControl(driverRawValue.phoneNumber),
      licenceNumber: new FormControl(driverRawValue.licenceNumber),
      dob: new FormControl(driverRawValue.dob),
      companyJoinedOn: new FormControl(driverRawValue.companyJoinedOn),
      companyLeftOn: new FormControl(driverRawValue.companyLeftOn),
      image: new FormControl(driverRawValue.image),
      imageContentType: new FormControl(driverRawValue.imageContentType),
      licenceImage: new FormControl(driverRawValue.licenceImage),
      licenceImageContentType: new FormControl(driverRawValue.licenceImageContentType),
      remarks: new FormControl(driverRawValue.remarks),
      contractDoc: new FormControl(driverRawValue.contractDoc),
      contractDocContentType: new FormControl(driverRawValue.contractDocContentType),
      status: new FormControl(driverRawValue.status),
      dynamicData: new FormControl(driverRawValue.dynamicData),
      auditInfo: new FormControl(driverRawValue.auditInfo),
      files: new FormControl(driverRawValue.files),
      conversation: new FormControl(driverRawValue.conversation),
      discrim: new FormControl(driverRawValue.discrim),
    });
  }

  getDriver(form: DriverFormGroup): IDriver | NewDriver {
    return form.getRawValue() as IDriver | NewDriver;
  }

  resetForm(form: DriverFormGroup, driver: DriverFormGroupInput): void {
    const driverRawValue = { ...this.getFormDefaults(), ...driver };
    form.reset(
      {
        ...driverRawValue,
        id: { value: driverRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DriverFormDefaults {
    return {
      id: null,
    };
  }
}
