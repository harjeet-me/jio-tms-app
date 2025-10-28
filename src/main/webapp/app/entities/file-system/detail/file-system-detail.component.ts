import { Component, inject, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { DataUtils } from 'app/core/util/data-util.service';
import { IFileSystem } from '../file-system.model';

@Component({
  selector: 'jhi-file-system-detail',
  templateUrl: './file-system-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class FileSystemDetailComponent {
  fileSystem = input<IFileSystem | null>(null);

  protected dataUtils = inject(DataUtils);

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  previousState(): void {
    window.history.back();
  }
}
