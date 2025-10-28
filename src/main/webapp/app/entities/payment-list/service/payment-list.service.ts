import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IPaymentList, NewPaymentList } from '../payment-list.model';

export type EntityResponseType = HttpResponse<IPaymentList>;
export type EntityArrayResponseType = HttpResponse<IPaymentList[]>;

@Injectable({ providedIn: 'root' })
export class PaymentListService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/payment-lists');

  create(paymentList: NewPaymentList): Observable<EntityResponseType> {
    return this.http.post<IPaymentList>(this.resourceUrl, paymentList, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IPaymentList>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IPaymentList[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getPaymentListIdentifier(paymentList: Pick<IPaymentList, 'id'>): number {
    return paymentList.id;
  }

  comparePaymentList(o1: Pick<IPaymentList, 'id'> | null, o2: Pick<IPaymentList, 'id'> | null): boolean {
    return o1 && o2 ? this.getPaymentListIdentifier(o1) === this.getPaymentListIdentifier(o2) : o1 === o2;
  }

  addPaymentListToCollectionIfMissing<Type extends Pick<IPaymentList, 'id'>>(
    paymentListCollection: Type[],
    ...paymentListsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const paymentLists: Type[] = paymentListsToCheck.filter(isPresent);
    if (paymentLists.length > 0) {
      const paymentListCollectionIdentifiers = paymentListCollection.map(paymentListItem => this.getPaymentListIdentifier(paymentListItem));
      const paymentListsToAdd = paymentLists.filter(paymentListItem => {
        const paymentListIdentifier = this.getPaymentListIdentifier(paymentListItem);
        if (paymentListCollectionIdentifiers.includes(paymentListIdentifier)) {
          return false;
        }
        paymentListCollectionIdentifiers.push(paymentListIdentifier);
        return true;
      });
      return [...paymentListsToAdd, ...paymentListCollection];
    }
    return paymentListCollection;
  }
}
