import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IInvoice } from 'app/entities/invoice/invoice.model';
import { InvoiceService } from 'app/entities/invoice/service/invoice.service';
import { InvoiceStatus } from 'app/entities/enumerations/invoice-status.model';
import { InvoiceHistoryService } from '../service/invoice-history.service';
import { IInvoiceHistory } from '../invoice-history.model';
import { InvoiceHistoryFormGroup, InvoiceHistoryFormService } from './invoice-history-form.service';

@Component({
  selector: 'jhi-invoice-history-update',
  templateUrl: './invoice-history-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class InvoiceHistoryUpdateComponent implements OnInit {
  isSaving = false;
  invoiceHistory: IInvoiceHistory | null = null;
  invoiceStatusValues = Object.keys(InvoiceStatus);

  invoicesSharedCollection: IInvoice[] = [];

  protected invoiceHistoryService = inject(InvoiceHistoryService);
  protected invoiceHistoryFormService = inject(InvoiceHistoryFormService);
  protected invoiceService = inject(InvoiceService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: InvoiceHistoryFormGroup = this.invoiceHistoryFormService.createInvoiceHistoryFormGroup();

  compareInvoice = (o1: IInvoice | null, o2: IInvoice | null): boolean => this.invoiceService.compareInvoice(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ invoiceHistory }) => {
      this.invoiceHistory = invoiceHistory;
      if (invoiceHistory) {
        this.updateForm(invoiceHistory);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const invoiceHistory = this.invoiceHistoryFormService.getInvoiceHistory(this.editForm);
    if (invoiceHistory.id !== null) {
      this.subscribeToSaveResponse(this.invoiceHistoryService.update(invoiceHistory));
    } else {
      this.subscribeToSaveResponse(this.invoiceHistoryService.create(invoiceHistory));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IInvoiceHistory>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(invoiceHistory: IInvoiceHistory): void {
    this.invoiceHistory = invoiceHistory;
    this.invoiceHistoryFormService.resetForm(this.editForm, invoiceHistory);

    this.invoicesSharedCollection = this.invoiceService.addInvoiceToCollectionIfMissing<IInvoice>(
      this.invoicesSharedCollection,
      invoiceHistory.invoice,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.invoiceService
      .query()
      .pipe(map((res: HttpResponse<IInvoice[]>) => res.body ?? []))
      .pipe(
        map((invoices: IInvoice[]) =>
          this.invoiceService.addInvoiceToCollectionIfMissing<IInvoice>(invoices, this.invoiceHistory?.invoice),
        ),
      )
      .subscribe((invoices: IInvoice[]) => (this.invoicesSharedCollection = invoices));
  }
}
