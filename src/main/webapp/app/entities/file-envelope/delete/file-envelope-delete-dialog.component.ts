import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IFileEnvelope } from '../file-envelope.model';
import { FileEnvelopeService } from '../service/file-envelope.service';

@Component({
  templateUrl: './file-envelope-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class FileEnvelopeDeleteDialogComponent {
  fileEnvelope?: IFileEnvelope;

  protected fileEnvelopeService = inject(FileEnvelopeService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.fileEnvelopeService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
