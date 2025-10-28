import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAuditInfo } from '../audit-info.model';
import { AuditInfoService } from '../service/audit-info.service';

@Component({
  templateUrl: './audit-info-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AuditInfoDeleteDialogComponent {
  auditInfo?: IAuditInfo;

  protected auditInfoService = inject(AuditInfoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.auditInfoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
