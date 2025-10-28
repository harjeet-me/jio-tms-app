import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IInvoiceHistory } from '../invoice-history.model';
import { InvoiceHistoryService } from '../service/invoice-history.service';

const invoiceHistoryResolve = (route: ActivatedRouteSnapshot): Observable<null | IInvoiceHistory> => {
  const id = route.params.id;
  if (id) {
    return inject(InvoiceHistoryService)
      .find(id)
      .pipe(
        mergeMap((invoiceHistory: HttpResponse<IInvoiceHistory>) => {
          if (invoiceHistory.body) {
            return of(invoiceHistory.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default invoiceHistoryResolve;
