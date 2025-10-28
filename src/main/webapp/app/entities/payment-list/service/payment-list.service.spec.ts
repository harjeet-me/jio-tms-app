import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IPaymentList } from '../payment-list.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../payment-list.test-samples';

import { PaymentListService } from './payment-list.service';

const requireRestSample: IPaymentList = {
  ...sampleWithRequiredData,
};

describe('PaymentList Service', () => {
  let service: PaymentListService;
  let httpMock: HttpTestingController;
  let expectedResult: IPaymentList | IPaymentList[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PaymentListService);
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

    it('should create a PaymentList', () => {
      const paymentList = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(paymentList).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PaymentList', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PaymentList', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addPaymentListToCollectionIfMissing', () => {
      it('should add a PaymentList to an empty array', () => {
        const paymentList: IPaymentList = sampleWithRequiredData;
        expectedResult = service.addPaymentListToCollectionIfMissing([], paymentList);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(paymentList);
      });

      it('should not add a PaymentList to an array that contains it', () => {
        const paymentList: IPaymentList = sampleWithRequiredData;
        const paymentListCollection: IPaymentList[] = [
          {
            ...paymentList,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPaymentListToCollectionIfMissing(paymentListCollection, paymentList);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PaymentList to an array that doesn't contain it", () => {
        const paymentList: IPaymentList = sampleWithRequiredData;
        const paymentListCollection: IPaymentList[] = [sampleWithPartialData];
        expectedResult = service.addPaymentListToCollectionIfMissing(paymentListCollection, paymentList);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(paymentList);
      });

      it('should add only unique PaymentList to an array', () => {
        const paymentListArray: IPaymentList[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const paymentListCollection: IPaymentList[] = [sampleWithRequiredData];
        expectedResult = service.addPaymentListToCollectionIfMissing(paymentListCollection, ...paymentListArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const paymentList: IPaymentList = sampleWithRequiredData;
        const paymentList2: IPaymentList = sampleWithPartialData;
        expectedResult = service.addPaymentListToCollectionIfMissing([], paymentList, paymentList2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(paymentList);
        expect(expectedResult).toContain(paymentList2);
      });

      it('should accept null and undefined values', () => {
        const paymentList: IPaymentList = sampleWithRequiredData;
        expectedResult = service.addPaymentListToCollectionIfMissing([], null, paymentList, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(paymentList);
      });

      it('should return initial array if no PaymentList is added', () => {
        const paymentListCollection: IPaymentList[] = [sampleWithRequiredData];
        expectedResult = service.addPaymentListToCollectionIfMissing(paymentListCollection, undefined, null);
        expect(expectedResult).toEqual(paymentListCollection);
      });
    });

    describe('comparePaymentList', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePaymentList(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 9321 };
        const entity2 = null;

        const compareResult1 = service.comparePaymentList(entity1, entity2);
        const compareResult2 = service.comparePaymentList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 9321 };
        const entity2 = { id: 8511 };

        const compareResult1 = service.comparePaymentList(entity1, entity2);
        const compareResult2 = service.comparePaymentList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 9321 };
        const entity2 = { id: 9321 };

        const compareResult1 = service.comparePaymentList(entity1, entity2);
        const compareResult2 = service.comparePaymentList(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
