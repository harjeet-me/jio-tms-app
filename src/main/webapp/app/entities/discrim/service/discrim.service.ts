import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IDiscrim, NewDiscrim } from '../discrim.model';

export type PartialUpdateDiscrim = Partial<IDiscrim> & Pick<IDiscrim, 'id'>;

export type EntityResponseType = HttpResponse<IDiscrim>;
export type EntityArrayResponseType = HttpResponse<IDiscrim[]>;

@Injectable({ providedIn: 'root' })
export class DiscrimService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/discrims');

  create(discrim: NewDiscrim): Observable<EntityResponseType> {
    return this.http.post<IDiscrim>(this.resourceUrl, discrim, { observe: 'response' });
  }

  update(discrim: IDiscrim): Observable<EntityResponseType> {
    return this.http.put<IDiscrim>(`${this.resourceUrl}/${this.getDiscrimIdentifier(discrim)}`, discrim, { observe: 'response' });
  }

  partialUpdate(discrim: PartialUpdateDiscrim): Observable<EntityResponseType> {
    return this.http.patch<IDiscrim>(`${this.resourceUrl}/${this.getDiscrimIdentifier(discrim)}`, discrim, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IDiscrim>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IDiscrim[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getDiscrimIdentifier(discrim: Pick<IDiscrim, 'id'>): number {
    return discrim.id;
  }

  compareDiscrim(o1: Pick<IDiscrim, 'id'> | null, o2: Pick<IDiscrim, 'id'> | null): boolean {
    return o1 && o2 ? this.getDiscrimIdentifier(o1) === this.getDiscrimIdentifier(o2) : o1 === o2;
  }

  addDiscrimToCollectionIfMissing<Type extends Pick<IDiscrim, 'id'>>(
    discrimCollection: Type[],
    ...discrimsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const discrims: Type[] = discrimsToCheck.filter(isPresent);
    if (discrims.length > 0) {
      const discrimCollectionIdentifiers = discrimCollection.map(discrimItem => this.getDiscrimIdentifier(discrimItem));
      const discrimsToAdd = discrims.filter(discrimItem => {
        const discrimIdentifier = this.getDiscrimIdentifier(discrimItem);
        if (discrimCollectionIdentifiers.includes(discrimIdentifier)) {
          return false;
        }
        discrimCollectionIdentifiers.push(discrimIdentifier);
        return true;
      });
      return [...discrimsToAdd, ...discrimCollection];
    }
    return discrimCollection;
  }
}
