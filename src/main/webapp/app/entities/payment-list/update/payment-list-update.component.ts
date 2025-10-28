import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IPaymentList } from '../payment-list.model';
import { PaymentListService } from '../service/payment-list.service';
import { PaymentListFormGroup, PaymentListFormService } from './payment-list-form.service';

@Component({
  selector: 'jhi-payment-list-update',
  templateUrl: './payment-list-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class PaymentListUpdateComponent implements OnInit {
  isSaving = false;
  paymentList: IPaymentList | null = null;

  protected paymentListService = inject(PaymentListService);
  protected paymentListFormService = inject(PaymentListFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PaymentListFormGroup = this.paymentListFormService.createPaymentListFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ paymentList }) => {
      this.paymentList = paymentList;
      if (paymentList) {
        this.updateForm(paymentList);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const paymentList = this.paymentListFormService.getPaymentList(this.editForm);
    this.subscribeToSaveResponse(this.paymentListService.create(paymentList));
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IPaymentList>>): void {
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

  protected updateForm(paymentList: IPaymentList): void {
    this.paymentList = paymentList;
    this.paymentListFormService.resetForm(this.editForm, paymentList);
  }
}
