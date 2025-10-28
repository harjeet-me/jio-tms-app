import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IDynamicData, NewDynamicData } from '../dynamic-data.model';

export type PartialUpdateDynamicData = Partial<IDynamicData> & Pick<IDynamicData, 'id'>;

export type EntityResponseType = HttpResponse<IDynamicData>;
export type EntityArrayResponseType = HttpResponse<IDynamicData[]>;

@Injectable({ providedIn: 'root' })
export class DynamicDataService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/dynamic-data');

  create(dynamicData: NewDynamicData): Observable<EntityResponseType> {
    return this.http.post<IDynamicData>(this.resourceUrl, dynamicData, { observe: 'response' });
  }

  update(dynamicData: IDynamicData): Observable<EntityResponseType> {
    return this.http.put<IDynamicData>(`${this.resourceUrl}/${this.getDynamicDataIdentifier(dynamicData)}`, dynamicData, {
      observe: 'response',
    });
  }

  partialUpdate(dynamicData: PartialUpdateDynamicData): Observable<EntityResponseType> {
    return this.http.patch<IDynamicData>(`${this.resourceUrl}/${this.getDynamicDataIdentifier(dynamicData)}`, dynamicData, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IDynamicData>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IDynamicData[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getDynamicDataIdentifier(dynamicData: Pick<IDynamicData, 'id'>): number {
    return dynamicData.id;
  }

  compareDynamicData(o1: Pick<IDynamicData, 'id'> | null, o2: Pick<IDynamicData, 'id'> | null): boolean {
    return o1 && o2 ? this.getDynamicDataIdentifier(o1) === this.getDynamicDataIdentifier(o2) : o1 === o2;
  }

  addDynamicDataToCollectionIfMissing<Type extends Pick<IDynamicData, 'id'>>(
    dynamicDataCollection: Type[],
    ...dynamicDataToCheck: (Type | null | undefined)[]
  ): Type[] {
    const dynamicData: Type[] = dynamicDataToCheck.filter(isPresent);
    if (dynamicData.length > 0) {
      const dynamicDataCollectionIdentifiers = dynamicDataCollection.map(dynamicDataItem => this.getDynamicDataIdentifier(dynamicDataItem));
      const dynamicDataToAdd = dynamicData.filter(dynamicDataItem => {
        const dynamicDataIdentifier = this.getDynamicDataIdentifier(dynamicDataItem);
        if (dynamicDataCollectionIdentifiers.includes(dynamicDataIdentifier)) {
          return false;
        }
        dynamicDataCollectionIdentifiers.push(dynamicDataIdentifier);
        return true;
      });
      return [...dynamicDataToAdd, ...dynamicDataCollection];
    }
    return dynamicDataCollection;
  }
}
