import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IAuditInfo } from '../audit-info.model';

@Component({
  selector: 'jhi-audit-info-detail',
  templateUrl: './audit-info-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class AuditInfoDetailComponent {
  auditInfo = input<IAuditInfo | null>(null);

  previousState(): void {
    window.history.back();
  }
}
