import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAddressList, NewAddressList } from '../address-list.model';

export type EntityResponseType = HttpResponse<IAddressList>;
export type EntityArrayResponseType = HttpResponse<IAddressList[]>;

@Injectable({ providedIn: 'root' })
export class AddressListService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/address-lists');

  create(addressList: NewAddressList): Observable<EntityResponseType> {
    return this.http.post<IAddressList>(this.resourceUrl, addressList, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAddressList>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAddressList[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAddressListIdentifier(addressList: Pick<IAddressList, 'id'>): number {
    return addressList.id;
  }

  compareAddressList(o1: Pick<IAddressList, 'id'> | null, o2: Pick<IAddressList, 'id'> | null): boolean {
    return o1 && o2 ? this.getAddressListIdentifier(o1) === this.getAddressListIdentifier(o2) : o1 === o2;
  }

  addAddressListToCollectionIfMissing<Type extends Pick<IAddressList, 'id'>>(
    addressListCollection: Type[],
    ...addressListsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const addressLists: Type[] = addressListsToCheck.filter(isPresent);
    if (addressLists.length > 0) {
      const addressListCollectionIdentifiers = addressListCollection.map(addressListItem => this.getAddressListIdentifier(addressListItem));
      const addressListsToAdd = addressLists.filter(addressListItem => {
        const addressListIdentifier = this.getAddressListIdentifier(addressListItem);
        if (addressListCollectionIdentifiers.includes(addressListIdentifier)) {
          return false;
        }
        addressListCollectionIdentifiers.push(addressListIdentifier);
        return true;
      });
      return [...addressListsToAdd, ...addressListCollection];
    }
    return addressListCollection;
  }
}
