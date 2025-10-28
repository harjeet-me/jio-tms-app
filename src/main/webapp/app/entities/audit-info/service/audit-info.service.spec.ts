import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAuditInfo } from '../audit-info.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../audit-info.test-samples';

import { AuditInfoService, RestAuditInfo } from './audit-info.service';

const requireRestSample: RestAuditInfo = {
  ...sampleWithRequiredData,
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
  lastModifiedDate: sampleWithRequiredData.lastModifiedDate?.toJSON(),
};

describe('AuditInfo Service', () => {
  let service: AuditInfoService;
  let httpMock: HttpTestingController;
  let expectedResult: IAuditInfo | IAuditInfo[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AuditInfoService);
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

    it('should create a AuditInfo', () => {
      const auditInfo = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(auditInfo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AuditInfo', () => {
      const auditInfo = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(auditInfo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AuditInfo', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AuditInfo', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AuditInfo', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAuditInfoToCollectionIfMissing', () => {
      it('should add a AuditInfo to an empty array', () => {
        const auditInfo: IAuditInfo = sampleWithRequiredData;
        expectedResult = service.addAuditInfoToCollectionIfMissing([], auditInfo);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(auditInfo);
      });

      it('should not add a AuditInfo to an array that contains it', () => {
        const auditInfo: IAuditInfo = sampleWithRequiredData;
        const auditInfoCollection: IAuditInfo[] = [
          {
            ...auditInfo,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAuditInfoToCollectionIfMissing(auditInfoCollection, auditInfo);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AuditInfo to an array that doesn't contain it", () => {
        const auditInfo: IAuditInfo = sampleWithRequiredData;
        const auditInfoCollection: IAuditInfo[] = [sampleWithPartialData];
        expectedResult = service.addAuditInfoToCollectionIfMissing(auditInfoCollection, auditInfo);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(auditInfo);
      });

      it('should add only unique AuditInfo to an array', () => {
        const auditInfoArray: IAuditInfo[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const auditInfoCollection: IAuditInfo[] = [sampleWithRequiredData];
        expectedResult = service.addAuditInfoToCollectionIfMissing(auditInfoCollection, ...auditInfoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const auditInfo: IAuditInfo = sampleWithRequiredData;
        const auditInfo2: IAuditInfo = sampleWithPartialData;
        expectedResult = service.addAuditInfoToCollectionIfMissing([], auditInfo, auditInfo2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(auditInfo);
        expect(expectedResult).toContain(auditInfo2);
      });

      it('should accept null and undefined values', () => {
        const auditInfo: IAuditInfo = sampleWithRequiredData;
        expectedResult = service.addAuditInfoToCollectionIfMissing([], null, auditInfo, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(auditInfo);
      });

      it('should return initial array if no AuditInfo is added', () => {
        const auditInfoCollection: IAuditInfo[] = [sampleWithRequiredData];
        expectedResult = service.addAuditInfoToCollectionIfMissing(auditInfoCollection, undefined, null);
        expect(expectedResult).toEqual(auditInfoCollection);
      });
    });

    describe('compareAuditInfo', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAuditInfo(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 28074 };
        const entity2 = null;

        const compareResult1 = service.compareAuditInfo(entity1, entity2);
        const compareResult2 = service.compareAuditInfo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 28074 };
        const entity2 = { id: 6043 };

        const compareResult1 = service.compareAuditInfo(entity1, entity2);
        const compareResult2 = service.compareAuditInfo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 28074 };
        const entity2 = { id: 28074 };

        const compareResult1 = service.compareAuditInfo(entity1, entity2);
        const compareResult2 = service.compareAuditInfo(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
