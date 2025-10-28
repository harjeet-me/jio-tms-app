import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ITripStopList, NewTripStopList } from '../trip-stop-list.model';

export type EntityResponseType = HttpResponse<ITripStopList>;
export type EntityArrayResponseType = HttpResponse<ITripStopList[]>;

@Injectable({ providedIn: 'root' })
export class TripStopListService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/trip-stop-lists');

  create(tripStopList: NewTripStopList): Observable<EntityResponseType> {
    return this.http.post<ITripStopList>(this.resourceUrl, tripStopList, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ITripStopList>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ITripStopList[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getTripStopListIdentifier(tripStopList: Pick<ITripStopList, 'id'>): number {
    return tripStopList.id;
  }

  compareTripStopList(o1: Pick<ITripStopList, 'id'> | null, o2: Pick<ITripStopList, 'id'> | null): boolean {
    return o1 && o2 ? this.getTripStopListIdentifier(o1) === this.getTripStopListIdentifier(o2) : o1 === o2;
  }

  addTripStopListToCollectionIfMissing<Type extends Pick<ITripStopList, 'id'>>(
    tripStopListCollection: Type[],
    ...tripStopListsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const tripStopLists: Type[] = tripStopListsToCheck.filter(isPresent);
    if (tripStopLists.length > 0) {
      const tripStopListCollectionIdentifiers = tripStopListCollection.map(tripStopListItem =>
        this.getTripStopListIdentifier(tripStopListItem),
      );
      const tripStopListsToAdd = tripStopLists.filter(tripStopListItem => {
        const tripStopListIdentifier = this.getTripStopListIdentifier(tripStopListItem);
        if (tripStopListCollectionIdentifiers.includes(tripStopListIdentifier)) {
          return false;
        }
        tripStopListCollectionIdentifiers.push(tripStopListIdentifier);
        return true;
      });
      return [...tripStopListsToAdd, ...tripStopListCollection];
    }
    return tripStopListCollection;
  }
}
