import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IFileEnvelope } from '../file-envelope.model';

@Component({
  selector: 'jhi-file-envelope-detail',
  templateUrl: './file-envelope-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class FileEnvelopeDetailComponent {
  fileEnvelope = input<IFileEnvelope | null>(null);

  previousState(): void {
    window.history.back();
  }
}
