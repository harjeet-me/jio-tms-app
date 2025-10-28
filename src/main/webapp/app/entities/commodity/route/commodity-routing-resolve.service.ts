import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ICommodity } from '../commodity.model';
import { CommodityService } from '../service/commodity.service';

const commodityResolve = (route: ActivatedRouteSnapshot): Observable<null | ICommodity> => {
  const id = route.params.id;
  if (id) {
    return inject(CommodityService)
      .find(id)
      .pipe(
        mergeMap((commodity: HttpResponse<ICommodity>) => {
          if (commodity.body) {
            return of(commodity.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default commodityResolve;
