import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ICompanyProfile, NewCompanyProfile } from '../company-profile.model';

export type PartialUpdateCompanyProfile = Partial<ICompanyProfile> & Pick<ICompanyProfile, 'id'>;

export type EntityResponseType = HttpResponse<ICompanyProfile>;
export type EntityArrayResponseType = HttpResponse<ICompanyProfile[]>;

@Injectable({ providedIn: 'root' })
export class CompanyProfileService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/company-profiles');

  create(companyProfile: NewCompanyProfile): Observable<EntityResponseType> {
    return this.http.post<ICompanyProfile>(this.resourceUrl, companyProfile, { observe: 'response' });
  }

  update(companyProfile: ICompanyProfile): Observable<EntityResponseType> {
    return this.http.put<ICompanyProfile>(`${this.resourceUrl}/${this.getCompanyProfileIdentifier(companyProfile)}`, companyProfile, {
      observe: 'response',
    });
  }

  partialUpdate(companyProfile: PartialUpdateCompanyProfile): Observable<EntityResponseType> {
    return this.http.patch<ICompanyProfile>(`${this.resourceUrl}/${this.getCompanyProfileIdentifier(companyProfile)}`, companyProfile, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ICompanyProfile>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ICompanyProfile[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getCompanyProfileIdentifier(companyProfile: Pick<ICompanyProfile, 'id'>): number {
    return companyProfile.id;
  }

  compareCompanyProfile(o1: Pick<ICompanyProfile, 'id'> | null, o2: Pick<ICompanyProfile, 'id'> | null): boolean {
    return o1 && o2 ? this.getCompanyProfileIdentifier(o1) === this.getCompanyProfileIdentifier(o2) : o1 === o2;
  }

  addCompanyProfileToCollectionIfMissing<Type extends Pick<ICompanyProfile, 'id'>>(
    companyProfileCollection: Type[],
    ...companyProfilesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const companyProfiles: Type[] = companyProfilesToCheck.filter(isPresent);
    if (companyProfiles.length > 0) {
      const companyProfileCollectionIdentifiers = companyProfileCollection.map(companyProfileItem =>
        this.getCompanyProfileIdentifier(companyProfileItem),
      );
      const companyProfilesToAdd = companyProfiles.filter(companyProfileItem => {
        const companyProfileIdentifier = this.getCompanyProfileIdentifier(companyProfileItem);
        if (companyProfileCollectionIdentifiers.includes(companyProfileIdentifier)) {
          return false;
        }
        companyProfileCollectionIdentifiers.push(companyProfileIdentifier);
        return true;
      });
      return [...companyProfilesToAdd, ...companyProfileCollection];
    }
    return companyProfileCollection;
  }
}
