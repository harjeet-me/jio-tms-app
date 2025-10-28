import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAddressList } from '../address-list.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../address-list.test-samples';

import { AddressListService } from './address-list.service';

const requireRestSample: IAddressList = {
  ...sampleWithRequiredData,
};

describe('AddressList Service', () => {
  let service: AddressListService;
  let httpMock: HttpTestingController;
  let expectedResult: IAddressList | IAddressList[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AddressListService);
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

    it('should create a AddressList', () => {
      const addressList = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(addressList).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AddressList', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AddressList', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAddressListToCollectionIfMissing', () => {
      it('should add a AddressList to an empty array', () => {
        const addressList: IAddressList = sampleWithRequiredData;
        expectedResult = service.addAddressListToCollectionIfMissing([], addressList);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(addressList);
      });

      it('should not add a AddressList to an array that contains it', () => {
        const addressList: IAddressList = sampleWithRequiredData;
        const addressListCollection: IAddressList[] = [
          {
            ...addressList,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAddressListToCollectionIfMissing(addressListCollection, addressList);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AddressList to an array that doesn't contain it", () => {
        const addressList: IAddressList = sampleWithRequiredData;
        const addressListCollection: IAddressList[] = [sampleWithPartialData];
        expectedResult = service.addAddressListToCollectionIfMissing(addressListCollection, addressList);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(addressList);
      });

      it('should add only unique AddressList to an array', () => {
        const addressListArray: IAddressList[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const addressListCollection: IAddressList[] = [sampleWithRequiredData];
        expectedResult = service.addAddressListToCollectionIfMissing(addressListCollection, ...addressListArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const addressList: IAddressList = sampleWithRequiredData;
        const addressList2: IAddressList = sampleWithPartialData;
        expectedResult = service.addAddressListToCollectionIfMissing([], addressList, addressList2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(addressList);
        expect(expectedResult).toContain(addressList2);
      });

      it('should accept null and undefined values', () => {
        const addressList: IAddressList = sampleWithRequiredData;
        expectedResult = service.addAddressListToCollectionIfMissing([], null, addressList, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(addressList);
      });

      it('should return initial array if no AddressList is added', () => {
        const addressListCollection: IAddressList[] = [sampleWithRequiredData];
        expectedResult = service.addAddressListToCollectionIfMissing(addressListCollection, undefined, null);
        expect(expectedResult).toEqual(addressListCollection);
      });
    });

    describe('compareAddressList', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAddressList(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 8123 };
        const entity2 = null;

        const compareResult1 = service.compareAddressList(entity1, entity2);
        const compareResult2 = service.compareAddressList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 8123 };
        const entity2 = { id: 17277 };

        const compareResult1 = service.compareAddressList(entity1, entity2);
        const compareResult2 = service.compareAddressList(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 8123 };
        const entity2 = { id: 8123 };

        const compareResult1 = service.compareAddressList(entity1, entity2);
        const compareResult2 = service.compareAddressList(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
