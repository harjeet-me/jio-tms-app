import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAccountingProfile } from '../accounting-profile.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../accounting-profile.test-samples';

import { AccountingProfileService } from './accounting-profile.service';

const requireRestSample: IAccountingProfile = {
  ...sampleWithRequiredData,
};

describe('AccountingProfile Service', () => {
  let service: AccountingProfileService;
  let httpMock: HttpTestingController;
  let expectedResult: IAccountingProfile | IAccountingProfile[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AccountingProfileService);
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

    it('should create a AccountingProfile', () => {
      const accountingProfile = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(accountingProfile).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AccountingProfile', () => {
      const accountingProfile = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(accountingProfile).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AccountingProfile', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AccountingProfile', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AccountingProfile', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAccountingProfileToCollectionIfMissing', () => {
      it('should add a AccountingProfile to an empty array', () => {
        const accountingProfile: IAccountingProfile = sampleWithRequiredData;
        expectedResult = service.addAccountingProfileToCollectionIfMissing([], accountingProfile);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(accountingProfile);
      });

      it('should not add a AccountingProfile to an array that contains it', () => {
        const accountingProfile: IAccountingProfile = sampleWithRequiredData;
        const accountingProfileCollection: IAccountingProfile[] = [
          {
            ...accountingProfile,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAccountingProfileToCollectionIfMissing(accountingProfileCollection, accountingProfile);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AccountingProfile to an array that doesn't contain it", () => {
        const accountingProfile: IAccountingProfile = sampleWithRequiredData;
        const accountingProfileCollection: IAccountingProfile[] = [sampleWithPartialData];
        expectedResult = service.addAccountingProfileToCollectionIfMissing(accountingProfileCollection, accountingProfile);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(accountingProfile);
      });

      it('should add only unique AccountingProfile to an array', () => {
        const accountingProfileArray: IAccountingProfile[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const accountingProfileCollection: IAccountingProfile[] = [sampleWithRequiredData];
        expectedResult = service.addAccountingProfileToCollectionIfMissing(accountingProfileCollection, ...accountingProfileArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const accountingProfile: IAccountingProfile = sampleWithRequiredData;
        const accountingProfile2: IAccountingProfile = sampleWithPartialData;
        expectedResult = service.addAccountingProfileToCollectionIfMissing([], accountingProfile, accountingProfile2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(accountingProfile);
        expect(expectedResult).toContain(accountingProfile2);
      });

      it('should accept null and undefined values', () => {
        const accountingProfile: IAccountingProfile = sampleWithRequiredData;
        expectedResult = service.addAccountingProfileToCollectionIfMissing([], null, accountingProfile, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(accountingProfile);
      });

      it('should return initial array if no AccountingProfile is added', () => {
        const accountingProfileCollection: IAccountingProfile[] = [sampleWithRequiredData];
        expectedResult = service.addAccountingProfileToCollectionIfMissing(accountingProfileCollection, undefined, null);
        expect(expectedResult).toEqual(accountingProfileCollection);
      });
    });

    describe('compareAccountingProfile', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAccountingProfile(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 9762 };
        const entity2 = null;

        const compareResult1 = service.compareAccountingProfile(entity1, entity2);
        const compareResult2 = service.compareAccountingProfile(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 9762 };
        const entity2 = { id: 17038 };

        const compareResult1 = service.compareAccountingProfile(entity1, entity2);
        const compareResult2 = service.compareAccountingProfile(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 9762 };
        const entity2 = { id: 9762 };

        const compareResult1 = service.compareAccountingProfile(entity1, entity2);
        const compareResult2 = service.compareAccountingProfile(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
