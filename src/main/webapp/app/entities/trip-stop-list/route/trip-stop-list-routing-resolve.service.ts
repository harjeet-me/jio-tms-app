import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ITripStopList } from '../trip-stop-list.model';
import { TripStopListService } from '../service/trip-stop-list.service';

const tripStopListResolve = (route: ActivatedRouteSnapshot): Observable<null | ITripStopList> => {
  const id = route.params.id;
  if (id) {
    return inject(TripStopListService)
      .find(id)
      .pipe(
        mergeMap((tripStopList: HttpResponse<ITripStopList>) => {
          if (tripStopList.body) {
            return of(tripStopList.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default tripStopListResolve;
