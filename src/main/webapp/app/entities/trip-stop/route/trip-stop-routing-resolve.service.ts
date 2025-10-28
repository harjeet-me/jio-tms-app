import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ITripStop } from '../trip-stop.model';
import { TripStopService } from '../service/trip-stop.service';

const tripStopResolve = (route: ActivatedRouteSnapshot): Observable<null | ITripStop> => {
  const id = route.params.id;
  if (id) {
    return inject(TripStopService)
      .find(id)
      .pipe(
        mergeMap((tripStop: HttpResponse<ITripStop>) => {
          if (tripStop.body) {
            return of(tripStop.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default tripStopResolve;
