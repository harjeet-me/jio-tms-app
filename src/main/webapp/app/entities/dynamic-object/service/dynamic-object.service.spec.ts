import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IDynamicObject } from '../dynamic-object.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../dynamic-object.test-samples';

import { DynamicObjectService } from './dynamic-object.service';

const requireRestSample: IDynamicObject = {
  ...sampleWithRequiredData,
};

describe('DynamicObject Service', () => {
  let service: DynamicObjectService;
  let httpMock: HttpTestingController;
  let expectedResult: IDynamicObject | IDynamicObject[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DynamicObjectService);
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

    it('should create a DynamicObject', () => {
      const dynamicObject = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(dynamicObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a DynamicObject', () => {
      const dynamicObject = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(dynamicObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a DynamicObject', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of DynamicObject', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a DynamicObject', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addDynamicObjectToCollectionIfMissing', () => {
      it('should add a DynamicObject to an empty array', () => {
        const dynamicObject: IDynamicObject = sampleWithRequiredData;
        expectedResult = service.addDynamicObjectToCollectionIfMissing([], dynamicObject);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(dynamicObject);
      });

      it('should not add a DynamicObject to an array that contains it', () => {
        const dynamicObject: IDynamicObject = sampleWithRequiredData;
        const dynamicObjectCollection: IDynamicObject[] = [
          {
            ...dynamicObject,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDynamicObjectToCollectionIfMissing(dynamicObjectCollection, dynamicObject);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a DynamicObject to an array that doesn't contain it", () => {
        const dynamicObject: IDynamicObject = sampleWithRequiredData;
        const dynamicObjectCollection: IDynamicObject[] = [sampleWithPartialData];
        expectedResult = service.addDynamicObjectToCollectionIfMissing(dynamicObjectCollection, dynamicObject);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(dynamicObject);
      });

      it('should add only unique DynamicObject to an array', () => {
        const dynamicObjectArray: IDynamicObject[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const dynamicObjectCollection: IDynamicObject[] = [sampleWithRequiredData];
        expectedResult = service.addDynamicObjectToCollectionIfMissing(dynamicObjectCollection, ...dynamicObjectArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const dynamicObject: IDynamicObject = sampleWithRequiredData;
        const dynamicObject2: IDynamicObject = sampleWithPartialData;
        expectedResult = service.addDynamicObjectToCollectionIfMissing([], dynamicObject, dynamicObject2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(dynamicObject);
        expect(expectedResult).toContain(dynamicObject2);
      });

      it('should accept null and undefined values', () => {
        const dynamicObject: IDynamicObject = sampleWithRequiredData;
        expectedResult = service.addDynamicObjectToCollectionIfMissing([], null, dynamicObject, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(dynamicObject);
      });

      it('should return initial array if no DynamicObject is added', () => {
        const dynamicObjectCollection: IDynamicObject[] = [sampleWithRequiredData];
        expectedResult = service.addDynamicObjectToCollectionIfMissing(dynamicObjectCollection, undefined, null);
        expect(expectedResult).toEqual(dynamicObjectCollection);
      });
    });

    describe('compareDynamicObject', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDynamicObject(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 7600 };
        const entity2 = null;

        const compareResult1 = service.compareDynamicObject(entity1, entity2);
        const compareResult2 = service.compareDynamicObject(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 7600 };
        const entity2 = { id: 29564 };

        const compareResult1 = service.compareDynamicObject(entity1, entity2);
        const compareResult2 = service.compareDynamicObject(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 7600 };
        const entity2 = { id: 7600 };

        const compareResult1 = service.compareDynamicObject(entity1, entity2);
        const compareResult2 = service.compareDynamicObject(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
