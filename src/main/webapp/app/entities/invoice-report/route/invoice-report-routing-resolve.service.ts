import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IInvoiceReport } from '../invoice-report.model';
import { InvoiceReportService } from '../service/invoice-report.service';

const invoiceReportResolve = (route: ActivatedRouteSnapshot): Observable<null | IInvoiceReport> => {
  const id = route.params.id;
  if (id) {
    return inject(InvoiceReportService)
      .find(id)
      .pipe(
        mergeMap((invoiceReport: HttpResponse<IInvoiceReport>) => {
          if (invoiceReport.body) {
            return of(invoiceReport.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default invoiceReportResolve;
