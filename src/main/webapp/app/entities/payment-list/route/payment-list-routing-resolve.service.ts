import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IPaymentList } from '../payment-list.model';
import { PaymentListService } from '../service/payment-list.service';

const paymentListResolve = (route: ActivatedRouteSnapshot): Observable<null | IPaymentList> => {
  const id = route.params.id;
  if (id) {
    return inject(PaymentListService)
      .find(id)
      .pipe(
        mergeMap((paymentList: HttpResponse<IPaymentList>) => {
          if (paymentList.body) {
            return of(paymentList.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default paymentListResolve;
