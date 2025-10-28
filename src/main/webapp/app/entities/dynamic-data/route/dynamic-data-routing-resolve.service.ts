import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IDynamicData } from '../dynamic-data.model';
import { DynamicDataService } from '../service/dynamic-data.service';

const dynamicDataResolve = (route: ActivatedRouteSnapshot): Observable<null | IDynamicData> => {
  const id = route.params.id;
  if (id) {
    return inject(DynamicDataService)
      .find(id)
      .pipe(
        mergeMap((dynamicData: HttpResponse<IDynamicData>) => {
          if (dynamicData.body) {
            return of(dynamicData.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default dynamicDataResolve;
