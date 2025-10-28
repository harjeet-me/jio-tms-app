import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAddressList } from '../address-list.model';
import { AddressListService } from '../service/address-list.service';

const addressListResolve = (route: ActivatedRouteSnapshot): Observable<null | IAddressList> => {
  const id = route.params.id;
  if (id) {
    return inject(AddressListService)
      .find(id)
      .pipe(
        mergeMap((addressList: HttpResponse<IAddressList>) => {
          if (addressList.body) {
            return of(addressList.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default addressListResolve;
