import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IConsignee } from '../consignee.model';
import { ConsigneeService } from '../service/consignee.service';

@Component({
  templateUrl: './consignee-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ConsigneeDeleteDialogComponent {
  consignee?: IConsignee;

  protected consigneeService = inject(ConsigneeService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.consigneeService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
