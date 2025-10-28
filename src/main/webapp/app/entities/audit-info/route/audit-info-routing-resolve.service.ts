import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAuditInfo } from '../audit-info.model';
import { AuditInfoService } from '../service/audit-info.service';

const auditInfoResolve = (route: ActivatedRouteSnapshot): Observable<null | IAuditInfo> => {
  const id = route.params.id;
  if (id) {
    return inject(AuditInfoService)
      .find(id)
      .pipe(
        mergeMap((auditInfo: HttpResponse<IAuditInfo>) => {
          if (auditInfo.body) {
            return of(auditInfo.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default auditInfoResolve;
