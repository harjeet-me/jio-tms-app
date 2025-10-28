import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IConsignee, NewConsignee } from '../consignee.model';

export type PartialUpdateConsignee = Partial<IConsignee> & Pick<IConsignee, 'id'>;

export type EntityResponseType = HttpResponse<IConsignee>;
export type EntityArrayResponseType = HttpResponse<IConsignee[]>;

@Injectable({ providedIn: 'root' })
export class ConsigneeService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/consignees');

  create(consignee: NewConsignee): Observable<EntityResponseType> {
    return this.http.post<IConsignee>(this.resourceUrl, consignee, { observe: 'response' });
  }

  update(consignee: IConsignee): Observable<EntityResponseType> {
    return this.http.put<IConsignee>(`${this.resourceUrl}/${this.getConsigneeIdentifier(consignee)}`, consignee, { observe: 'response' });
  }

  partialUpdate(consignee: PartialUpdateConsignee): Observable<EntityResponseType> {
    return this.http.patch<IConsignee>(`${this.resourceUrl}/${this.getConsigneeIdentifier(consignee)}`, consignee, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IConsignee>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IConsignee[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getConsigneeIdentifier(consignee: Pick<IConsignee, 'id'>): number {
    return consignee.id;
  }

  compareConsignee(o1: Pick<IConsignee, 'id'> | null, o2: Pick<IConsignee, 'id'> | null): boolean {
    return o1 && o2 ? this.getConsigneeIdentifier(o1) === this.getConsigneeIdentifier(o2) : o1 === o2;
  }

  addConsigneeToCollectionIfMissing<Type extends Pick<IConsignee, 'id'>>(
    consigneeCollection: Type[],
    ...consigneesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const consignees: Type[] = consigneesToCheck.filter(isPresent);
    if (consignees.length > 0) {
      const consigneeCollectionIdentifiers = consigneeCollection.map(consigneeItem => this.getConsigneeIdentifier(consigneeItem));
      const consigneesToAdd = consignees.filter(consigneeItem => {
        const consigneeIdentifier = this.getConsigneeIdentifier(consigneeItem);
        if (consigneeCollectionIdentifiers.includes(consigneeIdentifier)) {
          return false;
        }
        consigneeCollectionIdentifiers.push(consigneeIdentifier);
        return true;
      });
      return [...consigneesToAdd, ...consigneeCollection];
    }
    return consigneeCollection;
  }
}
