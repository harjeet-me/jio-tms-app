import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IInsurance } from '../insurance.model';
import { InsuranceService } from '../service/insurance.service';

@Component({
  templateUrl: './insurance-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class InsuranceDeleteDialogComponent {
  insurance?: IInsurance;

  protected insuranceService = inject(InsuranceService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.insuranceService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
