import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IContactList, NewContactList } from '../contact-list.model';

export type PartialUpdateContactList = Partial<IContactList> & Pick<IContactList, 'id'>;

export type EntityResponseType = HttpResponse<IContactList>;
export type EntityArrayResponseType = HttpResponse<IContactList[]>;

@Injectable({ providedIn: 'root' })
export class ContactListService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/contact-lists');

  create(contactList: NewContactList): Observable<EntityResponseType> {
    return this.http.post<IContactList>(this.resourceUrl, contactList, { observe: 'response' });
  }

  update(contactList: IContactList): Observable<EntityResponseType> {
    return this.http.put<IContactList>(`${this.resourceUrl}/${this.getContactListIdentifier(contactList)}`, contactList, {
      observe: 'response',
    });
  }

  partialUpdate(contactList: PartialUpdateContactList): Observable<EntityResponseType> {
    return this.http.patch<IContactList>(`${this.resourceUrl}/${this.getContactListIdentifier(contactList)}`, contactList, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IContactList>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IContactList[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getContactListIdentifier(contactList: Pick<IContactList, 'id'>): number {
    return contactList.id;
  }

  compareContactList(o1: Pick<IContactList, 'id'> | null, o2: Pick<IContactList, 'id'> | null): boolean {
    return o1 && o2 ? this.getContactListIdentifier(o1) === this.getContactListIdentifier(o2) : o1 === o2;
  }

  addContactListToCollectionIfMissing<Type extends Pick<IContactList, 'id'>>(
    contactListCollection: Type[],
    ...contactListsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const contactLists: Type[] = contactListsToCheck.filter(isPresent);
    if (contactLists.length > 0) {
      const contactListCollectionIdentifiers = contactListCollection.map(contactListItem => this.getContactListIdentifier(contactListItem));
      const contactListsToAdd = contactLists.filter(contactListItem => {
        const contactListIdentifier = this.getContactListIdentifier(contactListItem);
        if (contactListCollectionIdentifiers.includes(contactListIdentifier)) {
          return false;
        }
        contactListCollectionIdentifiers.push(contactListIdentifier);
        return true;
      });
      return [...contactListsToAdd, ...contactListCollection];
    }
    return contactListCollection;
  }
}
