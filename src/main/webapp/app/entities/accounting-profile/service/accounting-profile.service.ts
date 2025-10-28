import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAccountingProfile, NewAccountingProfile } from '../accounting-profile.model';

export type PartialUpdateAccountingProfile = Partial<IAccountingProfile> & Pick<IAccountingProfile, 'id'>;

export type EntityResponseType = HttpResponse<IAccountingProfile>;
export type EntityArrayResponseType = HttpResponse<IAccountingProfile[]>;

@Injectable({ providedIn: 'root' })
export class AccountingProfileService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/accounting-profiles');

  create(accountingProfile: NewAccountingProfile): Observable<EntityResponseType> {
    return this.http.post<IAccountingProfile>(this.resourceUrl, accountingProfile, { observe: 'response' });
  }

  update(accountingProfile: IAccountingProfile): Observable<EntityResponseType> {
    return this.http.put<IAccountingProfile>(
      `${this.resourceUrl}/${this.getAccountingProfileIdentifier(accountingProfile)}`,
      accountingProfile,
      { observe: 'response' },
    );
  }

  partialUpdate(accountingProfile: PartialUpdateAccountingProfile): Observable<EntityResponseType> {
    return this.http.patch<IAccountingProfile>(
      `${this.resourceUrl}/${this.getAccountingProfileIdentifier(accountingProfile)}`,
      accountingProfile,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAccountingProfile>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAccountingProfile[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAccountingProfileIdentifier(accountingProfile: Pick<IAccountingProfile, 'id'>): number {
    return accountingProfile.id;
  }

  compareAccountingProfile(o1: Pick<IAccountingProfile, 'id'> | null, o2: Pick<IAccountingProfile, 'id'> | null): boolean {
    return o1 && o2 ? this.getAccountingProfileIdentifier(o1) === this.getAccountingProfileIdentifier(o2) : o1 === o2;
  }

  addAccountingProfileToCollectionIfMissing<Type extends Pick<IAccountingProfile, 'id'>>(
    accountingProfileCollection: Type[],
    ...accountingProfilesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const accountingProfiles: Type[] = accountingProfilesToCheck.filter(isPresent);
    if (accountingProfiles.length > 0) {
      const accountingProfileCollectionIdentifiers = accountingProfileCollection.map(accountingProfileItem =>
        this.getAccountingProfileIdentifier(accountingProfileItem),
      );
      const accountingProfilesToAdd = accountingProfiles.filter(accountingProfileItem => {
        const accountingProfileIdentifier = this.getAccountingProfileIdentifier(accountingProfileItem);
        if (accountingProfileCollectionIdentifiers.includes(accountingProfileIdentifier)) {
          return false;
        }
        accountingProfileCollectionIdentifiers.push(accountingProfileIdentifier);
        return true;
      });
      return [...accountingProfilesToAdd, ...accountingProfileCollection];
    }
    return accountingProfileCollection;
  }
}
