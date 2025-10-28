import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IFileEnvelope, NewFileEnvelope } from '../file-envelope.model';

export type PartialUpdateFileEnvelope = Partial<IFileEnvelope> & Pick<IFileEnvelope, 'id'>;

export type EntityResponseType = HttpResponse<IFileEnvelope>;
export type EntityArrayResponseType = HttpResponse<IFileEnvelope[]>;

@Injectable({ providedIn: 'root' })
export class FileEnvelopeService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/file-envelopes');

  create(fileEnvelope: NewFileEnvelope): Observable<EntityResponseType> {
    return this.http.post<IFileEnvelope>(this.resourceUrl, fileEnvelope, { observe: 'response' });
  }

  update(fileEnvelope: IFileEnvelope): Observable<EntityResponseType> {
    return this.http.put<IFileEnvelope>(`${this.resourceUrl}/${this.getFileEnvelopeIdentifier(fileEnvelope)}`, fileEnvelope, {
      observe: 'response',
    });
  }

  partialUpdate(fileEnvelope: PartialUpdateFileEnvelope): Observable<EntityResponseType> {
    return this.http.patch<IFileEnvelope>(`${this.resourceUrl}/${this.getFileEnvelopeIdentifier(fileEnvelope)}`, fileEnvelope, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IFileEnvelope>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IFileEnvelope[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getFileEnvelopeIdentifier(fileEnvelope: Pick<IFileEnvelope, 'id'>): number {
    return fileEnvelope.id;
  }

  compareFileEnvelope(o1: Pick<IFileEnvelope, 'id'> | null, o2: Pick<IFileEnvelope, 'id'> | null): boolean {
    return o1 && o2 ? this.getFileEnvelopeIdentifier(o1) === this.getFileEnvelopeIdentifier(o2) : o1 === o2;
  }

  addFileEnvelopeToCollectionIfMissing<Type extends Pick<IFileEnvelope, 'id'>>(
    fileEnvelopeCollection: Type[],
    ...fileEnvelopesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const fileEnvelopes: Type[] = fileEnvelopesToCheck.filter(isPresent);
    if (fileEnvelopes.length > 0) {
      const fileEnvelopeCollectionIdentifiers = fileEnvelopeCollection.map(fileEnvelopeItem =>
        this.getFileEnvelopeIdentifier(fileEnvelopeItem),
      );
      const fileEnvelopesToAdd = fileEnvelopes.filter(fileEnvelopeItem => {
        const fileEnvelopeIdentifier = this.getFileEnvelopeIdentifier(fileEnvelopeItem);
        if (fileEnvelopeCollectionIdentifiers.includes(fileEnvelopeIdentifier)) {
          return false;
        }
        fileEnvelopeCollectionIdentifiers.push(fileEnvelopeIdentifier);
        return true;
      });
      return [...fileEnvelopesToAdd, ...fileEnvelopeCollection];
    }
    return fileEnvelopeCollection;
  }
}
