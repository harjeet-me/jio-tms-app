import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAccountHistory } from '../account-history.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../account-history.test-samples';

import { AccountHistoryService } from './account-history.service';

const requireRestSample: IAccountHistory = {
  ...sampleWithRequiredData,
};

describe('AccountHistory Service', () => {
  let service: AccountHistoryService;
  let httpMock: HttpTestingController;
  let expectedResult: IAccountHistory | IAccountHistory[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AccountHistoryService);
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

    it('should create a AccountHistory', () => {
      const accountHistory = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(accountHistory).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AccountHistory', () => {
      const accountHistory = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(accountHistory).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AccountHistory', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AccountHistory', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AccountHistory', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAccountHistoryToCollectionIfMissing', () => {
      it('should add a AccountHistory to an empty array', () => {
        const accountHistory: IAccountHistory = sampleWithRequiredData;
        expectedResult = service.addAccountHistoryToCollectionIfMissing([], accountHistory);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(accountHistory);
      });

      it('should not add a AccountHistory to an array that contains it', () => {
        const accountHistory: IAccountHistory = sampleWithRequiredData;
        const accountHistoryCollection: IAccountHistory[] = [
          {
            ...accountHistory,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAccountHistoryToCollectionIfMissing(accountHistoryCollection, accountHistory);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AccountHistory to an array that doesn't contain it", () => {
        const accountHistory: IAccountHistory = sampleWithRequiredData;
        const accountHistoryCollection: IAccountHistory[] = [sampleWithPartialData];
        expectedResult = service.addAccountHistoryToCollectionIfMissing(accountHistoryCollection, accountHistory);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(accountHistory);
      });

      it('should add only unique AccountHistory to an array', () => {
        const accountHistoryArray: IAccountHistory[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const accountHistoryCollection: IAccountHistory[] = [sampleWithRequiredData];
        expectedResult = service.addAccountHistoryToCollectionIfMissing(accountHistoryCollection, ...accountHistoryArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const accountHistory: IAccountHistory = sampleWithRequiredData;
        const accountHistory2: IAccountHistory = sampleWithPartialData;
        expectedResult = service.addAccountHistoryToCollectionIfMissing([], accountHistory, accountHistory2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(accountHistory);
        expect(expectedResult).toContain(accountHistory2);
      });

      it('should accept null and undefined values', () => {
        const accountHistory: IAccountHistory = sampleWithRequiredData;
        expectedResult = service.addAccountHistoryToCollectionIfMissing([], null, accountHistory, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(accountHistory);
      });

      it('should return initial array if no AccountHistory is added', () => {
        const accountHistoryCollection: IAccountHistory[] = [sampleWithRequiredData];
        expectedResult = service.addAccountHistoryToCollectionIfMissing(accountHistoryCollection, undefined, null);
        expect(expectedResult).toEqual(accountHistoryCollection);
      });
    });

    describe('compareAccountHistory', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAccountHistory(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 6042 };
        const entity2 = null;

        const compareResult1 = service.compareAccountHistory(entity1, entity2);
        const compareResult2 = service.compareAccountHistory(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 6042 };
        const entity2 = { id: 16962 };

        const compareResult1 = service.compareAccountHistory(entity1, entity2);
        const compareResult2 = service.compareAccountHistory(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 6042 };
        const entity2 = { id: 6042 };

        const compareResult1 = service.compareAccountHistory(entity1, entity2);
        const compareResult2 = service.compareAccountHistory(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
