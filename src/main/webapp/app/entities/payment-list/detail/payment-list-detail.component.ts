import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IPaymentList } from '../payment-list.model';

@Component({
  selector: 'jhi-payment-list-detail',
  templateUrl: './payment-list-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class PaymentListDetailComponent {
  paymentList = input<IPaymentList | null>(null);

  previousState(): void {
    window.history.back();
  }
}
