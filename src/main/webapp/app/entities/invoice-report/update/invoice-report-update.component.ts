import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AlertError } from 'app/shared/alert/alert-error.model';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { IInvoice } from 'app/entities/invoice/invoice.model';
import { InvoiceService } from 'app/entities/invoice/service/invoice.service';
import { InvoiceReportService } from '../service/invoice-report.service';
import { IInvoiceReport } from '../invoice-report.model';
import { InvoiceReportFormGroup, InvoiceReportFormService } from './invoice-report-form.service';

@Component({
  selector: 'jhi-invoice-report-update',
  templateUrl: './invoice-report-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class InvoiceReportUpdateComponent implements OnInit {
  isSaving = false;
  invoiceReport: IInvoiceReport | null = null;

  invoicesSharedCollection: IInvoice[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected invoiceReportService = inject(InvoiceReportService);
  protected invoiceReportFormService = inject(InvoiceReportFormService);
  protected invoiceService = inject(InvoiceService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: InvoiceReportFormGroup = this.invoiceReportFormService.createInvoiceReportFormGroup();

  compareInvoice = (o1: IInvoice | null, o2: IInvoice | null): boolean => this.invoiceService.compareInvoice(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ invoiceReport }) => {
      this.invoiceReport = invoiceReport;
      if (invoiceReport) {
        this.updateForm(invoiceReport);
      }

      this.loadRelationshipsOptions();
    });
  }

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  setFileData(event: Event, field: string, isImage: boolean): void {
    this.dataUtils.loadFileToForm(event, this.editForm, field, isImage).subscribe({
      error: (err: FileLoadError) =>
        this.eventManager.broadcast(new EventWithContent<AlertError>('jiotmsApp.error', { ...err, key: `error.file.${err.key}` })),
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const invoiceReport = this.invoiceReportFormService.getInvoiceReport(this.editForm);
    if (invoiceReport.id !== null) {
      this.subscribeToSaveResponse(this.invoiceReportService.update(invoiceReport));
    } else {
      this.subscribeToSaveResponse(this.invoiceReportService.create(invoiceReport));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IInvoiceReport>>): void {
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

  protected updateForm(invoiceReport: IInvoiceReport): void {
    this.invoiceReport = invoiceReport;
    this.invoiceReportFormService.resetForm(this.editForm, invoiceReport);

    this.invoicesSharedCollection = this.invoiceService.addInvoiceToCollectionIfMissing<IInvoice>(
      this.invoicesSharedCollection,
      ...(invoiceReport.invoices ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.invoiceService
      .query()
      .pipe(map((res: HttpResponse<IInvoice[]>) => res.body ?? []))
      .pipe(
        map((invoices: IInvoice[]) =>
          this.invoiceService.addInvoiceToCollectionIfMissing<IInvoice>(invoices, ...(this.invoiceReport?.invoices ?? [])),
        ),
      )
      .subscribe((invoices: IInvoice[]) => (this.invoicesSharedCollection = invoices));
  }
}
