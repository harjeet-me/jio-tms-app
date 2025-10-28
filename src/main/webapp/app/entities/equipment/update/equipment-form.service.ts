import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEquipment, NewEquipment } from '../equipment.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEquipment for edit and NewEquipmentFormGroupInput for create.
 */
type EquipmentFormGroupInput = IEquipment | PartialWithRequiredKeyOf<NewEquipment>;

type EquipmentFormDefaults = Pick<NewEquipment, 'id'>;

type EquipmentFormGroupContent = {
  id: FormControl<IEquipment['id'] | NewEquipment['id']>;
  enumber: FormControl<IEquipment['enumber']>;
  type: FormControl<IEquipment['type']>;
  ownershiptype: FormControl<IEquipment['ownershiptype']>;
  status: FormControl<IEquipment['status']>;
  vin: FormControl<IEquipment['vin']>;
  make: FormControl<IEquipment['make']>;
  model: FormControl<IEquipment['model']>;
  description: FormControl<IEquipment['description']>;
  year: FormControl<IEquipment['year']>;
  yearPurchased: FormControl<IEquipment['yearPurchased']>;
  licensePlateNumber: FormControl<IEquipment['licensePlateNumber']>;
  licensePlateExp: FormControl<IEquipment['licensePlateExp']>;
  inspectionStickerExp: FormControl<IEquipment['inspectionStickerExp']>;
  dynamicData: FormControl<IEquipment['dynamicData']>;
  auditInfo: FormControl<IEquipment['auditInfo']>;
  insurance: FormControl<IEquipment['insurance']>;
  discrim: FormControl<IEquipment['discrim']>;
};

export type EquipmentFormGroup = FormGroup<EquipmentFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EquipmentFormService {
  createEquipmentFormGroup(equipment: EquipmentFormGroupInput = { id: null }): EquipmentFormGroup {
    const equipmentRawValue = {
      ...this.getFormDefaults(),
      ...equipment,
    };
    return new FormGroup<EquipmentFormGroupContent>({
      id: new FormControl(
        { value: equipmentRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      enumber: new FormControl(equipmentRawValue.enumber),
      type: new FormControl(equipmentRawValue.type),
      ownershiptype: new FormControl(equipmentRawValue.ownershiptype),
      status: new FormControl(equipmentRawValue.status),
      vin: new FormControl(equipmentRawValue.vin),
      make: new FormControl(equipmentRawValue.make),
      model: new FormControl(equipmentRawValue.model),
      description: new FormControl(equipmentRawValue.description),
      year: new FormControl(equipmentRawValue.year),
      yearPurchased: new FormControl(equipmentRawValue.yearPurchased),
      licensePlateNumber: new FormControl(equipmentRawValue.licensePlateNumber),
      licensePlateExp: new FormControl(equipmentRawValue.licensePlateExp),
      inspectionStickerExp: new FormControl(equipmentRawValue.inspectionStickerExp),
      dynamicData: new FormControl(equipmentRawValue.dynamicData),
      auditInfo: new FormControl(equipmentRawValue.auditInfo),
      insurance: new FormControl(equipmentRawValue.insurance),
      discrim: new FormControl(equipmentRawValue.discrim),
    });
  }

  getEquipment(form: EquipmentFormGroup): IEquipment | NewEquipment {
    return form.getRawValue() as IEquipment | NewEquipment;
  }

  resetForm(form: EquipmentFormGroup, equipment: EquipmentFormGroupInput): void {
    const equipmentRawValue = { ...this.getFormDefaults(), ...equipment };
    form.reset(
      {
        ...equipmentRawValue,
        id: { value: equipmentRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): EquipmentFormDefaults {
    return {
      id: null,
    };
  }
}
