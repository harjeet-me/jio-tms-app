import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IProductItem } from '../product-item.model';

@Component({
  selector: 'jhi-product-item-detail',
  templateUrl: './product-item-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ProductItemDetailComponent {
  productItem = input<IProductItem | null>(null);

  previousState(): void {
    window.history.back();
  }
}
