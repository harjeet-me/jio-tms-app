import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IFileSystem } from '../file-system.model';
import { FileSystemService } from '../service/file-system.service';

@Component({
  templateUrl: './file-system-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class FileSystemDeleteDialogComponent {
  fileSystem?: IFileSystem;

  protected fileSystemService = inject(FileSystemService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.fileSystemService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
