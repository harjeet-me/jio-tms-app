import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ICompanyProfile } from '../company-profile.model';
import { CompanyProfileService } from '../service/company-profile.service';

@Component({
  templateUrl: './company-profile-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class CompanyProfileDeleteDialogComponent {
  companyProfile?: ICompanyProfile;

  protected companyProfileService = inject(CompanyProfileService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.companyProfileService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
