import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAddressList } from '../address-list.model';

@Component({
  selector: 'jhi-address-list-detail',
  templateUrl: './address-list-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AddressListDetailComponent {
  addressList = input<IAddressList | null>(null);

  previousState(): void {
    window.history.back();
  }
}
