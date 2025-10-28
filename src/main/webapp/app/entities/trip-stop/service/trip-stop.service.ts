import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ITripStop, NewTripStop } from '../trip-stop.model';

export type PartialUpdateTripStop = Partial<ITripStop> & Pick<ITripStop, 'id'>;

type RestOf<T extends ITripStop | NewTripStop> = Omit<T, 'pickupDate' | 'dropDate'> & {
  pickupDate?: string | null;
  dropDate?: string | null;
};

export type RestTripStop = RestOf<ITripStop>;

export type NewRestTripStop = RestOf<NewTripStop>;

export type PartialUpdateRestTripStop = RestOf<PartialUpdateTripStop>;

export type EntityResponseType = HttpResponse<ITripStop>;
export type EntityArrayResponseType = HttpResponse<ITripStop[]>;

@Injectable({ providedIn: 'root' })
export class TripStopService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/trip-stops');

  create(tripStop: NewTripStop): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(tripStop);
    return this.http
      .post<RestTripStop>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(tripStop: ITripStop): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(tripStop);
    return this.http
      .put<RestTripStop>(`${this.resourceUrl}/${this.getTripStopIdentifier(tripStop)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(tripStop: PartialUpdateTripStop): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(tripStop);
    return this.http
      .patch<RestTripStop>(`${this.resourceUrl}/${this.getTripStopIdentifier(tripStop)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestTripStop>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestTripStop[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getTripStopIdentifier(tripStop: Pick<ITripStop, 'id'>): number {
    return tripStop.id;
  }

  compareTripStop(o1: Pick<ITripStop, 'id'> | null, o2: Pick<ITripStop, 'id'> | null): boolean {
    return o1 && o2 ? this.getTripStopIdentifier(o1) === this.getTripStopIdentifier(o2) : o1 === o2;
  }

  addTripStopToCollectionIfMissing<Type extends Pick<ITripStop, 'id'>>(
    tripStopCollection: Type[],
    ...tripStopsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const tripStops: Type[] = tripStopsToCheck.filter(isPresent);
    if (tripStops.length > 0) {
      const tripStopCollectionIdentifiers = tripStopCollection.map(tripStopItem => this.getTripStopIdentifier(tripStopItem));
      const tripStopsToAdd = tripStops.filter(tripStopItem => {
        const tripStopIdentifier = this.getTripStopIdentifier(tripStopItem);
        if (tripStopCollectionIdentifiers.includes(tripStopIdentifier)) {
          return false;
        }
        tripStopCollectionIdentifiers.push(tripStopIdentifier);
        return true;
      });
      return [...tripStopsToAdd, ...tripStopCollection];
    }
    return tripStopCollection;
  }

  protected convertDateFromClient<T extends ITripStop | NewTripStop | PartialUpdateTripStop>(tripStop: T): RestOf<T> {
    return {
      ...tripStop,
      pickupDate: tripStop.pickupDate?.format(DATE_FORMAT) ?? null,
      dropDate: tripStop.dropDate?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restTripStop: RestTripStop): ITripStop {
    return {
      ...restTripStop,
      pickupDate: restTripStop.pickupDate ? dayjs(restTripStop.pickupDate) : undefined,
      dropDate: restTripStop.dropDate ? dayjs(restTripStop.dropDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestTripStop>): HttpResponse<ITripStop> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestTripStop[]>): HttpResponse<ITripStop[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
