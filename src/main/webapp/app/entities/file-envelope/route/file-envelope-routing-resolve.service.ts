import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IFileEnvelope } from '../file-envelope.model';
import { FileEnvelopeService } from '../service/file-envelope.service';

const fileEnvelopeResolve = (route: ActivatedRouteSnapshot): Observable<null | IFileEnvelope> => {
  const id = route.params.id;
  if (id) {
    return inject(FileEnvelopeService)
      .find(id)
      .pipe(
        mergeMap((fileEnvelope: HttpResponse<IFileEnvelope>) => {
          if (fileEnvelope.body) {
            return of(fileEnvelope.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default fileEnvelopeResolve;
