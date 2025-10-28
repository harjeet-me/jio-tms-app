import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IDiscrim } from '../discrim.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../discrim.test-samples';

import { DiscrimService } from './discrim.service';

const requireRestSample: IDiscrim = {
  ...sampleWithRequiredData,
};

describe('Discrim Service', () => {
  let service: DiscrimService;
  let httpMock: HttpTestingController;
  let expectedResult: IDiscrim | IDiscrim[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DiscrimService);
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

    it('should create a Discrim', () => {
      const discrim = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(discrim).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Discrim', () => {
      const discrim = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(discrim).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Discrim', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Discrim', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Discrim', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addDiscrimToCollectionIfMissing', () => {
      it('should add a Discrim to an empty array', () => {
        const discrim: IDiscrim = sampleWithRequiredData;
        expectedResult = service.addDiscrimToCollectionIfMissing([], discrim);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(discrim);
      });

      it('should not add a Discrim to an array that contains it', () => {
        const discrim: IDiscrim = sampleWithRequiredData;
        const discrimCollection: IDiscrim[] = [
          {
            ...discrim,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDiscrimToCollectionIfMissing(discrimCollection, discrim);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Discrim to an array that doesn't contain it", () => {
        const discrim: IDiscrim = sampleWithRequiredData;
        const discrimCollection: IDiscrim[] = [sampleWithPartialData];
        expectedResult = service.addDiscrimToCollectionIfMissing(discrimCollection, discrim);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(discrim);
      });

      it('should add only unique Discrim to an array', () => {
        const discrimArray: IDiscrim[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const discrimCollection: IDiscrim[] = [sampleWithRequiredData];
        expectedResult = service.addDiscrimToCollectionIfMissing(discrimCollection, ...discrimArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const discrim: IDiscrim = sampleWithRequiredData;
        const discrim2: IDiscrim = sampleWithPartialData;
        expectedResult = service.addDiscrimToCollectionIfMissing([], discrim, discrim2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(discrim);
        expect(expectedResult).toContain(discrim2);
      });

      it('should accept null and undefined values', () => {
        const discrim: IDiscrim = sampleWithRequiredData;
        expectedResult = service.addDiscrimToCollectionIfMissing([], null, discrim, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(discrim);
      });

      it('should return initial array if no Discrim is added', () => {
        const discrimCollection: IDiscrim[] = [sampleWithRequiredData];
        expectedResult = service.addDiscrimToCollectionIfMissing(discrimCollection, undefined, null);
        expect(expectedResult).toEqual(discrimCollection);
      });
    });

    describe('compareDiscrim', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDiscrim(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 683 };
        const entity2 = null;

        const compareResult1 = service.compareDiscrim(entity1, entity2);
        const compareResult2 = service.compareDiscrim(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 683 };
        const entity2 = { id: 32388 };

        const compareResult1 = service.compareDiscrim(entity1, entity2);
        const compareResult2 = service.compareDiscrim(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 683 };
        const entity2 = { id: 683 };

        const compareResult1 = service.compareDiscrim(entity1, entity2);
        const compareResult2 = service.compareDiscrim(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
