import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAccountHistory } from '../account-history.model';
import { AccountHistoryService } from '../service/account-history.service';

const accountHistoryResolve = (route: ActivatedRouteSnapshot): Observable<null | IAccountHistory> => {
  const id = route.params.id;
  if (id) {
    return inject(AccountHistoryService)
      .find(id)
      .pipe(
        mergeMap((accountHistory: HttpResponse<IAccountHistory>) => {
          if (accountHistory.body) {
            return of(accountHistory.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default accountHistoryResolve;
