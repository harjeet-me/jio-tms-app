import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ITripStop } from '../trip-stop.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../trip-stop.test-samples';

import { RestTripStop, TripStopService } from './trip-stop.service';

const requireRestSample: RestTripStop = {
  ...sampleWithRequiredData,
  pickupDate: sampleWithRequiredData.pickupDate?.format(DATE_FORMAT),
  dropDate: sampleWithRequiredData.dropDate?.format(DATE_FORMAT),
};

describe('TripStop Service', () => {
  let service: TripStopService;
  let httpMock: HttpTestingController;
  let expectedResult: ITripStop | ITripStop[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(TripStopService);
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

    it('should create a TripStop', () => {
      const tripStop = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(tripStop).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a TripStop', () => {
      const tripStop = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(tripStop).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a TripStop', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of TripStop', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a TripStop', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addTripStopToCollectionIfMissing', () => {
      it('should add a TripStop to an empty array', () => {
        const tripStop: ITripStop = sampleWithRequiredData;
        expectedResult = service.addTripStopToCollectionIfMissing([], tripStop);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(tripStop);
      });

      it('should not add a TripStop to an array that contains it', () => {
        const tripStop: ITripStop = sampleWithRequiredData;
        const tripStopCollection: ITripStop[] = [
          {
            ...tripStop,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addTripStopToCollectionIfMissing(tripStopCollection, tripStop);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a TripStop to an array that doesn't contain it", () => {
        const tripStop: ITripStop = sampleWithRequiredData;
        const tripStopCollection: ITripStop[] = [sampleWithPartialData];
        expectedResult = service.addTripStopToCollectionIfMissing(tripStopCollection, tripStop);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(tripStop);
      });

      it('should add only unique TripStop to an array', () => {
        const tripStopArray: ITripStop[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const tripStopCollection: ITripStop[] = [sampleWithRequiredData];
        expectedResult = service.addTripStopToCollectionIfMissing(tripStopCollection, ...tripStopArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const tripStop: ITripStop = sampleWithRequiredData;
        const tripStop2: ITripStop = sampleWithPartialData;
        expectedResult = service.addTripStopToCollectionIfMissing([], tripStop, tripStop2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(tripStop);
        expect(expectedResult).toContain(tripStop2);
      });

      it('should accept null and undefined values', () => {
        const tripStop: ITripStop = sampleWithRequiredData;
        expectedResult = service.addTripStopToCollectionIfMissing([], null, tripStop, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(tripStop);
      });

      it('should return initial array if no TripStop is added', () => {
        const tripStopCollection: ITripStop[] = [sampleWithRequiredData];
        expectedResult = service.addTripStopToCollectionIfMissing(tripStopCollection, undefined, null);
        expect(expectedResult).toEqual(tripStopCollection);
      });
    });

    describe('compareTripStop', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareTripStop(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 14735 };
        const entity2 = null;

        const compareResult1 = service.compareTripStop(entity1, entity2);
        const compareResult2 = service.compareTripStop(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 14735 };
        const entity2 = { id: 23413 };

        const compareResult1 = service.compareTripStop(entity1, entity2);
        const compareResult2 = service.compareTripStop(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 14735 };
        const entity2 = { id: 14735 };

        const compareResult1 = service.compareTripStop(entity1, entity2);
        const compareResult2 = service.compareTripStop(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
