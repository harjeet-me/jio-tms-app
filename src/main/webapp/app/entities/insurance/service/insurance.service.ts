import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IInsurance, NewInsurance } from '../insurance.model';

export type PartialUpdateInsurance = Partial<IInsurance> & Pick<IInsurance, 'id'>;

type RestOf<T extends IInsurance | NewInsurance> = Omit<T, 'issueDate' | 'expiryDate'> & {
  issueDate?: string | null;
  expiryDate?: string | null;
};

export type RestInsurance = RestOf<IInsurance>;

export type NewRestInsurance = RestOf<NewInsurance>;

export type PartialUpdateRestInsurance = RestOf<PartialUpdateInsurance>;

export type EntityResponseType = HttpResponse<IInsurance>;
export type EntityArrayResponseType = HttpResponse<IInsurance[]>;

@Injectable({ providedIn: 'root' })
export class InsuranceService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/insurances');

  create(insurance: NewInsurance): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(insurance);
    return this.http
      .post<RestInsurance>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(insurance: IInsurance): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(insurance);
    return this.http
      .put<RestInsurance>(`${this.resourceUrl}/${this.getInsuranceIdentifier(insurance)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(insurance: PartialUpdateInsurance): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(insurance);
    return this.http
      .patch<RestInsurance>(`${this.resourceUrl}/${this.getInsuranceIdentifier(insurance)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestInsurance>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestInsurance[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getInsuranceIdentifier(insurance: Pick<IInsurance, 'id'>): number {
    return insurance.id;
  }

  compareInsurance(o1: Pick<IInsurance, 'id'> | null, o2: Pick<IInsurance, 'id'> | null): boolean {
    return o1 && o2 ? this.getInsuranceIdentifier(o1) === this.getInsuranceIdentifier(o2) : o1 === o2;
  }

  addInsuranceToCollectionIfMissing<Type extends Pick<IInsurance, 'id'>>(
    insuranceCollection: Type[],
    ...insurancesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const insurances: Type[] = insurancesToCheck.filter(isPresent);
    if (insurances.length > 0) {
      const insuranceCollectionIdentifiers = insuranceCollection.map(insuranceItem => this.getInsuranceIdentifier(insuranceItem));
      const insurancesToAdd = insurances.filter(insuranceItem => {
        const insuranceIdentifier = this.getInsuranceIdentifier(insuranceItem);
        if (insuranceCollectionIdentifiers.includes(insuranceIdentifier)) {
          return false;
        }
        insuranceCollectionIdentifiers.push(insuranceIdentifier);
        return true;
      });
      return [...insurancesToAdd, ...insuranceCollection];
    }
    return insuranceCollection;
  }

  protected convertDateFromClient<T extends IInsurance | NewInsurance | PartialUpdateInsurance>(insurance: T): RestOf<T> {
    return {
      ...insurance,
      issueDate: insurance.issueDate?.format(DATE_FORMAT) ?? null,
      expiryDate: insurance.expiryDate?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restInsurance: RestInsurance): IInsurance {
    return {
      ...restInsurance,
      issueDate: restInsurance.issueDate ? dayjs(restInsurance.issueDate) : undefined,
      expiryDate: restInsurance.expiryDate ? dayjs(restInsurance.expiryDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestInsurance>): HttpResponse<IInsurance> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestInsurance[]>): HttpResponse<IInsurance[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
