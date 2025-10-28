import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAccountingProfile } from '../accounting-profile.model';
import { AccountingProfileService } from '../service/accounting-profile.service';

const accountingProfileResolve = (route: ActivatedRouteSnapshot): Observable<null | IAccountingProfile> => {
  const id = route.params.id;
  if (id) {
    return inject(AccountingProfileService)
      .find(id)
      .pipe(
        mergeMap((accountingProfile: HttpResponse<IAccountingProfile>) => {
          if (accountingProfile.body) {
            return of(accountingProfile.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default accountingProfileResolve;
