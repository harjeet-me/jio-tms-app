import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IDynamicData } from '../dynamic-data.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../dynamic-data.test-samples';

import { DynamicDataService } from './dynamic-data.service';

const requireRestSample: IDynamicData = {
  ...sampleWithRequiredData,
};

describe('DynamicData Service', () => {
  let service: DynamicDataService;
  let httpMock: HttpTestingController;
  let expectedResult: IDynamicData | IDynamicData[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DynamicDataService);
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

    it('should create a DynamicData', () => {
      const dynamicData = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(dynamicData).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a DynamicData', () => {
      const dynamicData = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(dynamicData).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a DynamicData', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of DynamicData', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a DynamicData', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addDynamicDataToCollectionIfMissing', () => {
      it('should add a DynamicData to an empty array', () => {
        const dynamicData: IDynamicData = sampleWithRequiredData;
        expectedResult = service.addDynamicDataToCollectionIfMissing([], dynamicData);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(dynamicData);
      });

      it('should not add a DynamicData to an array that contains it', () => {
        const dynamicData: IDynamicData = sampleWithRequiredData;
        const dynamicDataCollection: IDynamicData[] = [
          {
            ...dynamicData,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDynamicDataToCollectionIfMissing(dynamicDataCollection, dynamicData);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a DynamicData to an array that doesn't contain it", () => {
        const dynamicData: IDynamicData = sampleWithRequiredData;
        const dynamicDataCollection: IDynamicData[] = [sampleWithPartialData];
        expectedResult = service.addDynamicDataToCollectionIfMissing(dynamicDataCollection, dynamicData);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(dynamicData);
      });

      it('should add only unique DynamicData to an array', () => {
        const dynamicDataArray: IDynamicData[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const dynamicDataCollection: IDynamicData[] = [sampleWithRequiredData];
        expectedResult = service.addDynamicDataToCollectionIfMissing(dynamicDataCollection, ...dynamicDataArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const dynamicData: IDynamicData = sampleWithRequiredData;
        const dynamicData2: IDynamicData = sampleWithPartialData;
        expectedResult = service.addDynamicDataToCollectionIfMissing([], dynamicData, dynamicData2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(dynamicData);
        expect(expectedResult).toContain(dynamicData2);
      });

      it('should accept null and undefined values', () => {
        const dynamicData: IDynamicData = sampleWithRequiredData;
        expectedResult = service.addDynamicDataToCollectionIfMissing([], null, dynamicData, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(dynamicData);
      });

      it('should return initial array if no DynamicData is added', () => {
        const dynamicDataCollection: IDynamicData[] = [sampleWithRequiredData];
        expectedResult = service.addDynamicDataToCollectionIfMissing(dynamicDataCollection, undefined, null);
        expect(expectedResult).toEqual(dynamicDataCollection);
      });
    });

    describe('compareDynamicData', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDynamicData(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 18156 };
        const entity2 = null;

        const compareResult1 = service.compareDynamicData(entity1, entity2);
        const compareResult2 = service.compareDynamicData(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 18156 };
        const entity2 = { id: 11390 };

        const compareResult1 = service.compareDynamicData(entity1, entity2);
        const compareResult2 = service.compareDynamicData(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 18156 };
        const entity2 = { id: 18156 };

        const compareResult1 = service.compareDynamicData(entity1, entity2);
        const compareResult2 = service.compareDynamicData(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
