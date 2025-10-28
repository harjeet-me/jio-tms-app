import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IDynamicObject, NewDynamicObject } from '../dynamic-object.model';

export type PartialUpdateDynamicObject = Partial<IDynamicObject> & Pick<IDynamicObject, 'id'>;

export type EntityResponseType = HttpResponse<IDynamicObject>;
export type EntityArrayResponseType = HttpResponse<IDynamicObject[]>;

@Injectable({ providedIn: 'root' })
export class DynamicObjectService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/dynamic-objects');

  create(dynamicObject: NewDynamicObject): Observable<EntityResponseType> {
    return this.http.post<IDynamicObject>(this.resourceUrl, dynamicObject, { observe: 'response' });
  }

  update(dynamicObject: IDynamicObject): Observable<EntityResponseType> {
    return this.http.put<IDynamicObject>(`${this.resourceUrl}/${this.getDynamicObjectIdentifier(dynamicObject)}`, dynamicObject, {
      observe: 'response',
    });
  }

  partialUpdate(dynamicObject: PartialUpdateDynamicObject): Observable<EntityResponseType> {
    return this.http.patch<IDynamicObject>(`${this.resourceUrl}/${this.getDynamicObjectIdentifier(dynamicObject)}`, dynamicObject, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IDynamicObject>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IDynamicObject[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getDynamicObjectIdentifier(dynamicObject: Pick<IDynamicObject, 'id'>): number {
    return dynamicObject.id;
  }

  compareDynamicObject(o1: Pick<IDynamicObject, 'id'> | null, o2: Pick<IDynamicObject, 'id'> | null): boolean {
    return o1 && o2 ? this.getDynamicObjectIdentifier(o1) === this.getDynamicObjectIdentifier(o2) : o1 === o2;
  }

  addDynamicObjectToCollectionIfMissing<Type extends Pick<IDynamicObject, 'id'>>(
    dynamicObjectCollection: Type[],
    ...dynamicObjectsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const dynamicObjects: Type[] = dynamicObjectsToCheck.filter(isPresent);
    if (dynamicObjects.length > 0) {
      const dynamicObjectCollectionIdentifiers = dynamicObjectCollection.map(dynamicObjectItem =>
        this.getDynamicObjectIdentifier(dynamicObjectItem),
      );
      const dynamicObjectsToAdd = dynamicObjects.filter(dynamicObjectItem => {
        const dynamicObjectIdentifier = this.getDynamicObjectIdentifier(dynamicObjectItem);
        if (dynamicObjectCollectionIdentifiers.includes(dynamicObjectIdentifier)) {
          return false;
        }
        dynamicObjectCollectionIdentifiers.push(dynamicObjectIdentifier);
        return true;
      });
      return [...dynamicObjectsToAdd, ...dynamicObjectCollection];
    }
    return dynamicObjectCollection;
  }
}
