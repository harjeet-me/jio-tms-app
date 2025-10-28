import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { ICompanyProfile } from '../company-profile.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../company-profile.test-samples';

import { CompanyProfileService } from './company-profile.service';

const requireRestSample: ICompanyProfile = {
  ...sampleWithRequiredData,
};

describe('CompanyProfile Service', () => {
  let service: CompanyProfileService;
  let httpMock: HttpTestingController;
  let expectedResult: ICompanyProfile | ICompanyProfile[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(CompanyProfileService);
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

    it('should create a CompanyProfile', () => {
      const companyProfile = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(companyProfile).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a CompanyProfile', () => {
      const companyProfile = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(companyProfile).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a CompanyProfile', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of CompanyProfile', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a CompanyProfile', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addCompanyProfileToCollectionIfMissing', () => {
      it('should add a CompanyProfile to an empty array', () => {
        const companyProfile: ICompanyProfile = sampleWithRequiredData;
        expectedResult = service.addCompanyProfileToCollectionIfMissing([], companyProfile);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(companyProfile);
      });

      it('should not add a CompanyProfile to an array that contains it', () => {
        const companyProfile: ICompanyProfile = sampleWithRequiredData;
        const companyProfileCollection: ICompanyProfile[] = [
          {
            ...companyProfile,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addCompanyProfileToCollectionIfMissing(companyProfileCollection, companyProfile);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a CompanyProfile to an array that doesn't contain it", () => {
        const companyProfile: ICompanyProfile = sampleWithRequiredData;
        const companyProfileCollection: ICompanyProfile[] = [sampleWithPartialData];
        expectedResult = service.addCompanyProfileToCollectionIfMissing(companyProfileCollection, companyProfile);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(companyProfile);
      });

      it('should add only unique CompanyProfile to an array', () => {
        const companyProfileArray: ICompanyProfile[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const companyProfileCollection: ICompanyProfile[] = [sampleWithRequiredData];
        expectedResult = service.addCompanyProfileToCollectionIfMissing(companyProfileCollection, ...companyProfileArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const companyProfile: ICompanyProfile = sampleWithRequiredData;
        const companyProfile2: ICompanyProfile = sampleWithPartialData;
        expectedResult = service.addCompanyProfileToCollectionIfMissing([], companyProfile, companyProfile2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(companyProfile);
        expect(expectedResult).toContain(companyProfile2);
      });

      it('should accept null and undefined values', () => {
        const companyProfile: ICompanyProfile = sampleWithRequiredData;
        expectedResult = service.addCompanyProfileToCollectionIfMissing([], null, companyProfile, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(companyProfile);
      });

      it('should return initial array if no CompanyProfile is added', () => {
        const companyProfileCollection: ICompanyProfile[] = [sampleWithRequiredData];
        expectedResult = service.addCompanyProfileToCollectionIfMissing(companyProfileCollection, undefined, null);
        expect(expectedResult).toEqual(companyProfileCollection);
      });
    });

    describe('compareCompanyProfile', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareCompanyProfile(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 19376 };
        const entity2 = null;

        const compareResult1 = service.compareCompanyProfile(entity1, entity2);
        const compareResult2 = service.compareCompanyProfile(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 19376 };
        const entity2 = { id: 11978 };

        const compareResult1 = service.compareCompanyProfile(entity1, entity2);
        const compareResult2 = service.compareCompanyProfile(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 19376 };
        const entity2 = { id: 19376 };

        const compareResult1 = service.compareCompanyProfile(entity1, entity2);
        const compareResult2 = service.compareCompanyProfile(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
