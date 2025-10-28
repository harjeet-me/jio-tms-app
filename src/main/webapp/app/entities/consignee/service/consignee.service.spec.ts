import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IConsignee } from '../consignee.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../consignee.test-samples';

import { ConsigneeService } from './consignee.service';

const requireRestSample: IConsignee = {
  ...sampleWithRequiredData,
};

describe('Consignee Service', () => {
  let service: ConsigneeService;
  let httpMock: HttpTestingController;
  let expectedResult: IConsignee | IConsignee[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ConsigneeService);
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

    it('should create a Consignee', () => {
      const consignee = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(consignee).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Consignee', () => {
      const consignee = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(consignee).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Consignee', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Consignee', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Consignee', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addConsigneeToCollectionIfMissing', () => {
      it('should add a Consignee to an empty array', () => {
        const consignee: IConsignee = sampleWithRequiredData;
        expectedResult = service.addConsigneeToCollectionIfMissing([], consignee);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(consignee);
      });

      it('should not add a Consignee to an array that contains it', () => {
        const consignee: IConsignee = sampleWithRequiredData;
        const consigneeCollection: IConsignee[] = [
          {
            ...consignee,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addConsigneeToCollectionIfMissing(consigneeCollection, consignee);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Consignee to an array that doesn't contain it", () => {
        const consignee: IConsignee = sampleWithRequiredData;
        const consigneeCollection: IConsignee[] = [sampleWithPartialData];
        expectedResult = service.addConsigneeToCollectionIfMissing(consigneeCollection, consignee);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(consignee);
      });

      it('should add only unique Consignee to an array', () => {
        const consigneeArray: IConsignee[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const consigneeCollection: IConsignee[] = [sampleWithRequiredData];
        expectedResult = service.addConsigneeToCollectionIfMissing(consigneeCollection, ...consigneeArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const consignee: IConsignee = sampleWithRequiredData;
        const consignee2: IConsignee = sampleWithPartialData;
        expectedResult = service.addConsigneeToCollectionIfMissing([], consignee, consignee2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(consignee);
        expect(expectedResult).toContain(consignee2);
      });

      it('should accept null and undefined values', () => {
        const consignee: IConsignee = sampleWithRequiredData;
        expectedResult = service.addConsigneeToCollectionIfMissing([], null, consignee, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(consignee);
      });

      it('should return initial array if no Consignee is added', () => {
        const consigneeCollection: IConsignee[] = [sampleWithRequiredData];
        expectedResult = service.addConsigneeToCollectionIfMissing(consigneeCollection, undefined, null);
        expect(expectedResult).toEqual(consigneeCollection);
      });
    });

    describe('compareConsignee', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareConsignee(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 8387 };
        const entity2 = null;

        const compareResult1 = service.compareConsignee(entity1, entity2);
        const compareResult2 = service.compareConsignee(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 8387 };
        const entity2 = { id: 11179 };

        const compareResult1 = service.compareConsignee(entity1, entity2);
        const compareResult2 = service.compareConsignee(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 8387 };
        const entity2 = { id: 8387 };

        const compareResult1 = service.compareConsignee(entity1, entity2);
        const compareResult2 = service.compareConsignee(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
