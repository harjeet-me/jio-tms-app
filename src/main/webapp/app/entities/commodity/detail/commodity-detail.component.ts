import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { ICommodity } from '../commodity.model';

@Component({
  selector: 'jhi-commodity-detail',
  templateUrl: './commodity-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class CommodityDetailComponent {
  commodity = input<ICommodity | null>(null);

  previousState(): void {
    window.history.back();
  }
}
