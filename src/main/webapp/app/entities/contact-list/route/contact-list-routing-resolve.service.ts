import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IContactList } from '../contact-list.model';
import { ContactListService } from '../service/contact-list.service';

const contactListResolve = (route: ActivatedRouteSnapshot): Observable<null | IContactList> => {
  const id = route.params.id;
  if (id) {
    return inject(ContactListService)
      .find(id)
      .pipe(
        mergeMap((contactList: HttpResponse<IContactList>) => {
          if (contactList.body) {
            return of(contactList.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default contactListResolve;
