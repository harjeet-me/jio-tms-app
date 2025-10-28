import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IDiscrim } from '../discrim.model';
import { DiscrimService } from '../service/discrim.service';

const discrimResolve = (route: ActivatedRouteSnapshot): Observable<null | IDiscrim> => {
  const id = route.params.id;
  if (id) {
    return inject(DiscrimService)
      .find(id)
      .pipe(
        mergeMap((discrim: HttpResponse<IDiscrim>) => {
          if (discrim.body) {
            return of(discrim.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default discrimResolve;
