import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ICompanyProfile } from '../company-profile.model';
import { CompanyProfileService } from '../service/company-profile.service';

const companyProfileResolve = (route: ActivatedRouteSnapshot): Observable<null | ICompanyProfile> => {
  const id = route.params.id;
  if (id) {
    return inject(CompanyProfileService)
      .find(id)
      .pipe(
        mergeMap((companyProfile: HttpResponse<ICompanyProfile>) => {
          if (companyProfile.body) {
            return of(companyProfile.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default companyProfileResolve;
