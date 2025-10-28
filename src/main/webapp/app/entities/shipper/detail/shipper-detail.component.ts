import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IShipper } from '../shipper.model';

@Component({
  selector: 'jhi-shipper-detail',
  templateUrl: './shipper-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ShipperDetailComponent {
  shipper = input<IShipper | null>(null);

  previousState(): void {
    window.history.back();
  }
}
