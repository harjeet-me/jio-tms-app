import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAccountHistory } from '../account-history.model';
import { AccountHistoryService } from '../service/account-history.service';

@Component({
  templateUrl: './account-history-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AccountHistoryDeleteDialogComponent {
  accountHistory?: IAccountHistory;

  protected accountHistoryService = inject(AccountHistoryService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.accountHistoryService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
