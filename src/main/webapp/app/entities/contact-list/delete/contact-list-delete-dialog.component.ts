import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IContactList } from '../contact-list.model';
import { ContactListService } from '../service/contact-list.service';

@Component({
  templateUrl: './contact-list-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ContactListDeleteDialogComponent {
  contactList?: IContactList;

  protected contactListService = inject(ContactListService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.contactListService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
