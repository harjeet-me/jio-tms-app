import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAccountHistory } from '../account-history.model';

@Component({
  selector: 'jhi-account-history-detail',
  templateUrl: './account-history-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AccountHistoryDetailComponent {
  accountHistory = input<IAccountHistory | null>(null);

  previousState(): void {
    window.history.back();
  }
}
