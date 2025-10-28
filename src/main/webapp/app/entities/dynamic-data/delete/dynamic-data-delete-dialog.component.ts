import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IDynamicData } from '../dynamic-data.model';
import { DynamicDataService } from '../service/dynamic-data.service';

@Component({
  templateUrl: './dynamic-data-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class DynamicDataDeleteDialogComponent {
  dynamicData?: IDynamicData;

  protected dynamicDataService = inject(DynamicDataService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.dynamicDataService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
