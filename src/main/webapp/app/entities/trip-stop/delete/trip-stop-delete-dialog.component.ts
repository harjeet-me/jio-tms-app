import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ITripStop } from '../trip-stop.model';
import { TripStopService } from '../service/trip-stop.service';

@Component({
  templateUrl: './trip-stop-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class TripStopDeleteDialogComponent {
  tripStop?: ITripStop;

  protected tripStopService = inject(TripStopService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.tripStopService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
