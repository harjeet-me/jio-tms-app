import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ICommodity, NewCommodity } from '../commodity.model';

export type PartialUpdateCommodity = Partial<ICommodity> & Pick<ICommodity, 'id'>;

export type EntityResponseType = HttpResponse<ICommodity>;
export type EntityArrayResponseType = HttpResponse<ICommodity[]>;

@Injectable({ providedIn: 'root' })
export class CommodityService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/commodities');

  create(commodity: NewCommodity): Observable<EntityResponseType> {
    return this.http.post<ICommodity>(this.resourceUrl, commodity, { observe: 'response' });
  }

  update(commodity: ICommodity): Observable<EntityResponseType> {
    return this.http.put<ICommodity>(`${this.resourceUrl}/${this.getCommodityIdentifier(commodity)}`, commodity, { observe: 'response' });
  }

  partialUpdate(commodity: PartialUpdateCommodity): Observable<EntityResponseType> {
    return this.http.patch<ICommodity>(`${this.resourceUrl}/${this.getCommodityIdentifier(commodity)}`, commodity, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ICommodity>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ICommodity[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getCommodityIdentifier(commodity: Pick<ICommodity, 'id'>): number {
    return commodity.id;
  }

  compareCommodity(o1: Pick<ICommodity, 'id'> | null, o2: Pick<ICommodity, 'id'> | null): boolean {
    return o1 && o2 ? this.getCommodityIdentifier(o1) === this.getCommodityIdentifier(o2) : o1 === o2;
  }

  addCommodityToCollectionIfMissing<Type extends Pick<ICommodity, 'id'>>(
    commodityCollection: Type[],
    ...commoditiesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const commodities: Type[] = commoditiesToCheck.filter(isPresent);
    if (commodities.length > 0) {
      const commodityCollectionIdentifiers = commodityCollection.map(commodityItem => this.getCommodityIdentifier(commodityItem));
      const commoditiesToAdd = commodities.filter(commodityItem => {
        const commodityIdentifier = this.getCommodityIdentifier(commodityItem);
        if (commodityCollectionIdentifiers.includes(commodityIdentifier)) {
          return false;
        }
        commodityCollectionIdentifiers.push(commodityIdentifier);
        return true;
      });
      return [...commoditiesToAdd, ...commodityCollection];
    }
    return commodityCollection;
  }
}
