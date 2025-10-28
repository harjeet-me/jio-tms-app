import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IDynamicObject } from '../dynamic-object.model';
import { DynamicObjectService } from '../service/dynamic-object.service';

@Component({
  templateUrl: './dynamic-object-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class DynamicObjectDeleteDialogComponent {
  dynamicObject?: IDynamicObject;

  protected dynamicObjectService = inject(DynamicObjectService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.dynamicObjectService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
