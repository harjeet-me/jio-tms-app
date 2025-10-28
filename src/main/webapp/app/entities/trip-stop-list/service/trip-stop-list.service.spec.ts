import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { ITripStopList } from '../trip-stop-list.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../trip-stop-list.test-samples';

import { TripStopListService } from './trip-stop-list.service';

const requireRestSample: ITripStopList = {
  ...sampleWithRequiredData,
};

describe('TripStopList Service', () => {
  let service: TripStopListService;
  let httpMock: HttpTestingController;
  let expectedResult: ITripStopList | ITripStopList[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(TripStopListService);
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

    it('should create a TripStopList', () => {
      const tripStopList = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(tripStopList).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of TripStopList', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a TripStopList', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addTripStopListToCollectionIfMissing', () => {
      it('should add a TripStopList to an empty array', () => {
        const tripStopList: ITripStopList = sampleWithRequiredData;
        expectedResult = service.addTripStopListToCollectionIfMissing([], tripStopList);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(tripStopList);
      });

      it('should not add a TripStopList to an array that contains it', () => {
        const tripStopList: ITripStopList = sampleWithRequiredData;
        const tripStopListCollection: ITripStopList[] = [
          {
            ...tripStopList,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addTripStopListToCollectionIfMissing(tripStopListCollection, tripStopList);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a TripStopList to an array that doesn't contain it", () => {
        const tripStopList: ITripStopList = sampleWithRequiredData;
        const tripStopListCollection: ITripStopList[] = [sampleWithPartialData];
        expectedResult = service.addTripStopListToCollectionIfMissing(tripStopListCollection, tripStopList);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(tripStopList);
      });

      it('should add only unique TripStopList to an array', () => {
        const tripStopListArray: ITripStopList[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const tripStopListCollection: ITripStopList[] = [sampleWithRequiredData];
        expectedResult = service.addTripStopListToCollectionIfMissing(tripStopListCollection, ...tripStopListArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const tripStopList: ITripStopList = sampleWithRequiredData;
        const tripStopList2: ITripStopList = sampleWithPartialData;
        expectedResult = service.addTripStopListToCollectionIfMissing([], tripStopList, tripStopList2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(tripStopList);
        expect(expectedResult).toContain(tripStopList2);
      });

      it('should accept null and undefined values', () => {
        const tripStopList: ITripStopList = sampleWithRequiredData;
        expectedResult = service.addTripStopListToCollectionIfMissing([], null, tripStopList, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(tripStopList);
      });

      it('should return initial array if no TripStopList is added', () => {
        const tripStopListCollection: ITripStopList[] = [sampleWithRequiredData];
        expectedResult = service.addTripStopListToCollectionIfMissing(tripStopListCollection, undefined, null);
        expect(expectedResult).toEqual(tripStopListCollection);
      });
    });

    describe('compareTripStopList', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareTripStopList(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 6023 };
        const entity2 = null;

        const compareResult1 = service.compareTripStopList(entity1, entity2);
        const compareResult2 = service.compareTripStopList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 6023 };
        const entity2 = { id: 26102 };

        const compareResult1 = service.compareTripStopList(entity1, entity2);
        const compareResult2 = service.compareTripStopList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 6023 };
        const entity2 = { id: 6023 };

        const compareResult1 = service.compareTripStopList(entity1, entity2);
        const compareResult2 = service.compareTripStopList(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
