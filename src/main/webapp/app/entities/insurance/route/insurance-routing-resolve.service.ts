import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IInsurance } from '../insurance.model';
import { InsuranceService } from '../service/insurance.service';

const insuranceResolve = (route: ActivatedRouteSnapshot): Observable<null | IInsurance> => {
  const id = route.params.id;
  if (id) {
    return inject(InsuranceService)
      .find(id)
      .pipe(
        mergeMap((insurance: HttpResponse<IInsurance>) => {
          if (insurance.body) {
            return of(insurance.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default insuranceResolve;
