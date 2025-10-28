import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IContactList } from '../contact-list.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../contact-list.test-samples';

import { ContactListService } from './contact-list.service';

const requireRestSample: IContactList = {
  ...sampleWithRequiredData,
};

describe('ContactList Service', () => {
  let service: ContactListService;
  let httpMock: HttpTestingController;
  let expectedResult: IContactList | IContactList[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ContactListService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a ContactList', () => {
      const contactList = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(contactList).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ContactList', () => {
      const contactList = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(contactList).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ContactList', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ContactList', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ContactList', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addContactListToCollectionIfMissing', () => {
      it('should add a ContactList to an empty array', () => {
        const contactList: IContactList = sampleWithRequiredData;
        expectedResult = service.addContactListToCollectionIfMissing([], contactList);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(contactList);
      });

      it('should not add a ContactList to an array that contains it', () => {
        const contactList: IContactList = sampleWithRequiredData;
        const contactListCollection: IContactList[] = [
          {
            ...contactList,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addContactListToCollectionIfMissing(contactListCollection, contactList);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ContactList to an array that doesn't contain it", () => {
        const contactList: IContactList = sampleWithRequiredData;
        const contactListCollection: IContactList[] = [sampleWithPartialData];
        expectedResult = service.addContactListToCollectionIfMissing(contactListCollection, contactList);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(contactList);
      });

      it('should add only unique ContactList to an array', () => {
        const contactListArray: IContactList[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const contactListCollection: IContactList[] = [sampleWithRequiredData];
        expectedResult = service.addContactListToCollectionIfMissing(contactListCollection, ...contactListArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const contactList: IContactList = sampleWithRequiredData;
        const contactList2: IContactList = sampleWithPartialData;
        expectedResult = service.addContactListToCollectionIfMissing([], contactList, contactList2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(contactList);
        expect(expectedResult).toContain(contactList2);
      });

      it('should accept null and undefined values', () => {
        const contactList: IContactList = sampleWithRequiredData;
        expectedResult = service.addContactListToCollectionIfMissing([], null, contactList, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(contactList);
      });

      it('should return initial array if no ContactList is added', () => {
        const contactListCollection: IContactList[] = [sampleWithRequiredData];
        expectedResult = service.addContactListToCollectionIfMissing(contactListCollection, undefined, null);
        expect(expectedResult).toEqual(contactListCollection);
      });
    });

    describe('compareContactList', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareContactList(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 20225 };
        const entity2 = null;

        const compareResult1 = service.compareContactList(entity1, entity2);
        const compareResult2 = service.compareContactList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 20225 };
        const entity2 = { id: 16708 };

        const compareResult1 = service.compareContactList(entity1, entity2);
        const compareResult2 = service.compareContactList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 20225 };
        const entity2 = { id: 20225 };

        const compareResult1 = service.compareContactList(entity1, entity2);
        const compareResult2 = service.compareContactList(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
