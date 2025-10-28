import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IInvoiceHistory, NewInvoiceHistory } from '../invoice-history.model';

export type PartialUpdateInvoiceHistory = Partial<IInvoiceHistory> & Pick<IInvoiceHistory, 'id'>;

export type EntityResponseType = HttpResponse<IInvoiceHistory>;
export type EntityArrayResponseType = HttpResponse<IInvoiceHistory[]>;

@Injectable({ providedIn: 'root' })
export class InvoiceHistoryService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/invoice-histories');

  create(invoiceHistory: NewInvoiceHistory): Observable<EntityResponseType> {
    return this.http.post<IInvoiceHistory>(this.resourceUrl, invoiceHistory, { observe: 'response' });
  }

  update(invoiceHistory: IInvoiceHistory): Observable<EntityResponseType> {
    return this.http.put<IInvoiceHistory>(`${this.resourceUrl}/${this.getInvoiceHistoryIdentifier(invoiceHistory)}`, invoiceHistory, {
      observe: 'response',
    });
  }

  partialUpdate(invoiceHistory: PartialUpdateInvoiceHistory): Observable<EntityResponseType> {
    return this.http.patch<IInvoiceHistory>(`${this.resourceUrl}/${this.getInvoiceHistoryIdentifier(invoiceHistory)}`, invoiceHistory, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IInvoiceHistory>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IInvoiceHistory[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getInvoiceHistoryIdentifier(invoiceHistory: Pick<IInvoiceHistory, 'id'>): number {
    return invoiceHistory.id;
  }

  compareInvoiceHistory(o1: Pick<IInvoiceHistory, 'id'> | null, o2: Pick<IInvoiceHistory, 'id'> | null): boolean {
    return o1 && o2 ? this.getInvoiceHistoryIdentifier(o1) === this.getInvoiceHistoryIdentifier(o2) : o1 === o2;
  }

  addInvoiceHistoryToCollectionIfMissing<Type extends Pick<IInvoiceHistory, 'id'>>(
    invoiceHistoryCollection: Type[],
    ...invoiceHistoriesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const invoiceHistories: Type[] = invoiceHistoriesToCheck.filter(isPresent);
    if (invoiceHistories.length > 0) {
      const invoiceHistoryCollectionIdentifiers = invoiceHistoryCollection.map(invoiceHistoryItem =>
        this.getInvoiceHistoryIdentifier(invoiceHistoryItem),
      );
      const invoiceHistoriesToAdd = invoiceHistories.filter(invoiceHistoryItem => {
        const invoiceHistoryIdentifier = this.getInvoiceHistoryIdentifier(invoiceHistoryItem);
        if (invoiceHistoryCollectionIdentifiers.includes(invoiceHistoryIdentifier)) {
          return false;
        }
        invoiceHistoryCollectionIdentifiers.push(invoiceHistoryIdentifier);
        return true;
      });
      return [...invoiceHistoriesToAdd, ...invoiceHistoryCollection];
    }
    return invoiceHistoryCollection;
  }
}
