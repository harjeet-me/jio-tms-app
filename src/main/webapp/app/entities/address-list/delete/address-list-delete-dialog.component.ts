import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAddressList } from '../address-list.model';
import { AddressListService } from '../service/address-list.service';

@Component({
  templateUrl: './address-list-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AddressListDeleteDialogComponent {
  addressList?: IAddressList;

  protected addressListService = inject(AddressListService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.addressListService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
