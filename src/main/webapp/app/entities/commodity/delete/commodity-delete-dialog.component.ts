import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ICommodity } from '../commodity.model';
import { CommodityService } from '../service/commodity.service';

@Component({
  templateUrl: './commodity-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class CommodityDeleteDialogComponent {
  commodity?: ICommodity;

  protected commodityService = inject(CommodityService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.commodityService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
