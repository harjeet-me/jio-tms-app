import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAuditInfo, NewAuditInfo } from '../audit-info.model';

export type PartialUpdateAuditInfo = Partial<IAuditInfo> & Pick<IAuditInfo, 'id'>;

type RestOf<T extends IAuditInfo | NewAuditInfo> = Omit<T, 'createdDate' | 'lastModifiedDate'> & {
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

export type RestAuditInfo = RestOf<IAuditInfo>;

export type NewRestAuditInfo = RestOf<NewAuditInfo>;

export type PartialUpdateRestAuditInfo = RestOf<PartialUpdateAuditInfo>;

export type EntityResponseType = HttpResponse<IAuditInfo>;
export type EntityArrayResponseType = HttpResponse<IAuditInfo[]>;

@Injectable({ providedIn: 'root' })
export class AuditInfoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/audit-infos');

  create(auditInfo: NewAuditInfo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(auditInfo);
    return this.http
      .post<RestAuditInfo>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(auditInfo: IAuditInfo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(auditInfo);
    return this.http
      .put<RestAuditInfo>(`${this.resourceUrl}/${this.getAuditInfoIdentifier(auditInfo)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(auditInfo: PartialUpdateAuditInfo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(auditInfo);
    return this.http
      .patch<RestAuditInfo>(`${this.resourceUrl}/${this.getAuditInfoIdentifier(auditInfo)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestAuditInfo>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAuditInfo[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAuditInfoIdentifier(auditInfo: Pick<IAuditInfo, 'id'>): number {
    return auditInfo.id;
  }

  compareAuditInfo(o1: Pick<IAuditInfo, 'id'> | null, o2: Pick<IAuditInfo, 'id'> | null): boolean {
    return o1 && o2 ? this.getAuditInfoIdentifier(o1) === this.getAuditInfoIdentifier(o2) : o1 === o2;
  }

  addAuditInfoToCollectionIfMissing<Type extends Pick<IAuditInfo, 'id'>>(
    auditInfoCollection: Type[],
    ...auditInfosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const auditInfos: Type[] = auditInfosToCheck.filter(isPresent);
    if (auditInfos.length > 0) {
      const auditInfoCollectionIdentifiers = auditInfoCollection.map(auditInfoItem => this.getAuditInfoIdentifier(auditInfoItem));
      const auditInfosToAdd = auditInfos.filter(auditInfoItem => {
        const auditInfoIdentifier = this.getAuditInfoIdentifier(auditInfoItem);
        if (auditInfoCollectionIdentifiers.includes(auditInfoIdentifier)) {
          return false;
        }
        auditInfoCollectionIdentifiers.push(auditInfoIdentifier);
        return true;
      });
      return [...auditInfosToAdd, ...auditInfoCollection];
    }
    return auditInfoCollection;
  }

  protected convertDateFromClient<T extends IAuditInfo | NewAuditInfo | PartialUpdateAuditInfo>(auditInfo: T): RestOf<T> {
    return {
      ...auditInfo,
      createdDate: auditInfo.createdDate?.toJSON() ?? null,
      lastModifiedDate: auditInfo.lastModifiedDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restAuditInfo: RestAuditInfo): IAuditInfo {
    return {
      ...restAuditInfo,
      createdDate: restAuditInfo.createdDate ? dayjs(restAuditInfo.createdDate) : undefined,
      lastModifiedDate: restAuditInfo.lastModifiedDate ? dayjs(restAuditInfo.lastModifiedDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestAuditInfo>): HttpResponse<IAuditInfo> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestAuditInfo[]>): HttpResponse<IAuditInfo[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
