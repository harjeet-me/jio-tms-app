import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IFileSystem, NewFileSystem } from '../file-system.model';

export type PartialUpdateFileSystem = Partial<IFileSystem> & Pick<IFileSystem, 'id'>;

export type EntityResponseType = HttpResponse<IFileSystem>;
export type EntityArrayResponseType = HttpResponse<IFileSystem[]>;

@Injectable({ providedIn: 'root' })
export class FileSystemService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/file-systems');

  create(fileSystem: NewFileSystem): Observable<EntityResponseType> {
    return this.http.post<IFileSystem>(this.resourceUrl, fileSystem, { observe: 'response' });
  }

  update(fileSystem: IFileSystem): Observable<EntityResponseType> {
    return this.http.put<IFileSystem>(`${this.resourceUrl}/${this.getFileSystemIdentifier(fileSystem)}`, fileSystem, {
      observe: 'response',
    });
  }

  partialUpdate(fileSystem: PartialUpdateFileSystem): Observable<EntityResponseType> {
    return this.http.patch<IFileSystem>(`${this.resourceUrl}/${this.getFileSystemIdentifier(fileSystem)}`, fileSystem, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IFileSystem>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IFileSystem[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getFileSystemIdentifier(fileSystem: Pick<IFileSystem, 'id'>): number {
    return fileSystem.id;
  }

  compareFileSystem(o1: Pick<IFileSystem, 'id'> | null, o2: Pick<IFileSystem, 'id'> | null): boolean {
    return o1 && o2 ? this.getFileSystemIdentifier(o1) === this.getFileSystemIdentifier(o2) : o1 === o2;
  }

  addFileSystemToCollectionIfMissing<Type extends Pick<IFileSystem, 'id'>>(
    fileSystemCollection: Type[],
    ...fileSystemsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const fileSystems: Type[] = fileSystemsToCheck.filter(isPresent);
    if (fileSystems.length > 0) {
      const fileSystemCollectionIdentifiers = fileSystemCollection.map(fileSystemItem => this.getFileSystemIdentifier(fileSystemItem));
      const fileSystemsToAdd = fileSystems.filter(fileSystemItem => {
        const fileSystemIdentifier = this.getFileSystemIdentifier(fileSystemItem);
        if (fileSystemCollectionIdentifiers.includes(fileSystemIdentifier)) {
          return false;
        }
        fileSystemCollectionIdentifiers.push(fileSystemIdentifier);
        return true;
      });
      return [...fileSystemsToAdd, ...fileSystemCollection];
    }
    return fileSystemCollection;
  }
}
