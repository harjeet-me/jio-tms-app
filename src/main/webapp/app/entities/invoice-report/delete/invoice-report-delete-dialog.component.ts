import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IInvoiceReport } from '../invoice-report.model';
import { InvoiceReportService } from '../service/invoice-report.service';

@Component({
  templateUrl: './invoice-report-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class InvoiceReportDeleteDialogComponent {
  invoiceReport?: IInvoiceReport;

  protected invoiceReportService = inject(InvoiceReportService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.invoiceReportService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
