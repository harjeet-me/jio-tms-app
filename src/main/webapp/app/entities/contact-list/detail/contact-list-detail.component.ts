import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IContactList } from '../contact-list.model';

@Component({
  selector: 'jhi-contact-list-detail',
  templateUrl: './contact-list-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ContactListDetailComponent {
  contactList = input<IContactList | null>(null);

  previousState(): void {
    window.history.back();
  }
}
