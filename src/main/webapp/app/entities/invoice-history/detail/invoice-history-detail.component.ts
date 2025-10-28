import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IInvoiceHistory } from '../invoice-history.model';

@Component({
  selector: 'jhi-invoice-history-detail',
  templateUrl: './invoice-history-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class InvoiceHistoryDetailComponent {
  invoiceHistory = input<IInvoiceHistory | null>(null);

  previousState(): void {
    window.history.back();
  }
}
