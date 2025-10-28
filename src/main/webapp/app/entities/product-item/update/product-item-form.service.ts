import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IProductItem, NewProductItem } from '../product-item.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProductItem for edit and NewProductItemFormGroupInput for create.
 */
type ProductItemFormGroupInput = IProductItem | PartialWithRequiredKeyOf<NewProductItem>;

type ProductItemFormDefaults = Pick<NewProductItem, 'id' | 'customers'>;

type ProductItemFormGroupContent = {
  id: FormControl<IProductItem['id'] | NewProductItem['id']>;
  itemName: FormControl<IProductItem['itemName']>;
  description: FormControl<IProductItem['description']>;
  defaultQty: FormControl<IProductItem['defaultQty']>;
  price: FormControl<IProductItem['price']>;
  dynamicData: FormControl<IProductItem['dynamicData']>;
  auditInfo: FormControl<IProductItem['auditInfo']>;
  discrim: FormControl<IProductItem['discrim']>;
  customers: FormControl<IProductItem['customers']>;
};

export type ProductItemFormGroup = FormGroup<ProductItemFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ProductItemFormService {
  createProductItemFormGroup(productItem: ProductItemFormGroupInput = { id: null }): ProductItemFormGroup {
    const productItemRawValue = {
      ...this.getFormDefaults(),
      ...productItem,
    };
    return new FormGroup<ProductItemFormGroupContent>({
      id: new FormControl(
        { value: productItemRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      itemName: new FormControl(productItemRawValue.itemName),
      description: new FormControl(productItemRawValue.description),
      defaultQty: new FormControl(productItemRawValue.defaultQty),
      price: new FormControl(productItemRawValue.price),
      dynamicData: new FormControl(productItemRawValue.dynamicData),
      auditInfo: new FormControl(productItemRawValue.auditInfo),
      discrim: new FormControl(productItemRawValue.discrim),
      customers: new FormControl(productItemRawValue.customers ?? []),
    });
  }

  getProductItem(form: ProductItemFormGroup): IProductItem | NewProductItem {
    return form.getRawValue() as IProductItem | NewProductItem;
  }

  resetForm(form: ProductItemFormGroup, productItem: ProductItemFormGroupInput): void {
    const productItemRawValue = { ...this.getFormDefaults(), ...productItem };
    form.reset(
      {
        ...productItemRawValue,
        id: { value: productItemRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ProductItemFormDefaults {
    return {
      id: null,
      customers: [],
    };
  }
}
