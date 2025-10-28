import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IConsignee } from '../consignee.model';
import { ConsigneeService } from '../service/consignee.service';

const consigneeResolve = (route: ActivatedRouteSnapshot): Observable<null | IConsignee> => {
  const id = route.params.id;
  if (id) {
    return inject(ConsigneeService)
      .find(id)
      .pipe(
        mergeMap((consignee: HttpResponse<IConsignee>) => {
          if (consignee.body) {
            return of(consignee.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default consigneeResolve;
