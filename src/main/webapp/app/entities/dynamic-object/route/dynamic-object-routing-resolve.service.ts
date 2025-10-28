import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IDynamicObject } from '../dynamic-object.model';
import { DynamicObjectService } from '../service/dynamic-object.service';

const dynamicObjectResolve = (route: ActivatedRouteSnapshot): Observable<null | IDynamicObject> => {
  const id = route.params.id;
  if (id) {
    return inject(DynamicObjectService)
      .find(id)
      .pipe(
        mergeMap((dynamicObject: HttpResponse<IDynamicObject>) => {
          if (dynamicObject.body) {
            return of(dynamicObject.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default dynamicObjectResolve;
