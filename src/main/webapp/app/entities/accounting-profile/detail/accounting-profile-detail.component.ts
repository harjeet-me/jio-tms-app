import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAccountingProfile } from '../accounting-profile.model';

@Component({
  selector: 'jhi-accounting-profile-detail',
  templateUrl: './accounting-profile-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AccountingProfileDetailComponent {
  accountingProfile = input<IAccountingProfile | null>(null);

  previousState(): void {
    window.history.back();
  }
}
