import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAccountHistory, NewAccountHistory } from '../account-history.model';

export type PartialUpdateAccountHistory = Partial<IAccountHistory> & Pick<IAccountHistory, 'id'>;

export type EntityResponseType = HttpResponse<IAccountHistory>;
export type EntityArrayResponseType = HttpResponse<IAccountHistory[]>;

@Injectable({ providedIn: 'root' })
export class AccountHistoryService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/account-histories');

  create(accountHistory: NewAccountHistory): Observable<EntityResponseType> {
    return this.http.post<IAccountHistory>(this.resourceUrl, accountHistory, { observe: 'response' });
  }

  update(accountHistory: IAccountHistory): Observable<EntityResponseType> {
    return this.http.put<IAccountHistory>(`${this.resourceUrl}/${this.getAccountHistoryIdentifier(accountHistory)}`, accountHistory, {
      observe: 'response',
    });
  }

  partialUpdate(accountHistory: PartialUpdateAccountHistory): Observable<EntityResponseType> {
    return this.http.patch<IAccountHistory>(`${this.resourceUrl}/${this.getAccountHistoryIdentifier(accountHistory)}`, accountHistory, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAccountHistory>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAccountHistory[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAccountHistoryIdentifier(accountHistory: Pick<IAccountHistory, 'id'>): number {
    return accountHistory.id;
  }

  compareAccountHistory(o1: Pick<IAccountHistory, 'id'> | null, o2: Pick<IAccountHistory, 'id'> | null): boolean {
    return o1 && o2 ? this.getAccountHistoryIdentifier(o1) === this.getAccountHistoryIdentifier(o2) : o1 === o2;
  }

  addAccountHistoryToCollectionIfMissing<Type extends Pick<IAccountHistory, 'id'>>(
    accountHistoryCollection: Type[],
    ...accountHistoriesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const accountHistories: Type[] = accountHistoriesToCheck.filter(isPresent);
    if (accountHistories.length > 0) {
      const accountHistoryCollectionIdentifiers = accountHistoryCollection.map(accountHistoryItem =>
        this.getAccountHistoryIdentifier(accountHistoryItem),
      );
      const accountHistoriesToAdd = accountHistories.filter(accountHistoryItem => {
        const accountHistoryIdentifier = this.getAccountHistoryIdentifier(accountHistoryItem);
        if (accountHistoryCollectionIdentifiers.includes(accountHistoryIdentifier)) {
          return false;
        }
        accountHistoryCollectionIdentifiers.push(accountHistoryIdentifier);
        return true;
      });
      return [...accountHistoriesToAdd, ...accountHistoryCollection];
    }
    return accountHistoryCollection;
  }
}
