import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IInvoiceReport } from '../invoice-report.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../invoice-report.test-samples';

import { InvoiceReportService, RestInvoiceReport } from './invoice-report.service';

const requireRestSample: RestInvoiceReport = {
  ...sampleWithRequiredData,
  fromDate: sampleWithRequiredData.fromDate?.format(DATE_FORMAT),
  toDate: sampleWithRequiredData.toDate?.format(DATE_FORMAT),
};

describe('InvoiceReport Service', () => {
  let service: InvoiceReportService;
  let httpMock: HttpTestingController;
  let expectedResult: IInvoiceReport | IInvoiceReport[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(InvoiceReportService);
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

    it('should create a InvoiceReport', () => {
      const invoiceReport = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(invoiceReport).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a InvoiceReport', () => {
      const invoiceReport = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(invoiceReport).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a InvoiceReport', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of InvoiceReport', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a InvoiceReport', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addInvoiceReportToCollectionIfMissing', () => {
      it('should add a InvoiceReport to an empty array', () => {
        const invoiceReport: IInvoiceReport = sampleWithRequiredData;
        expectedResult = service.addInvoiceReportToCollectionIfMissing([], invoiceReport);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(invoiceReport);
      });

      it('should not add a InvoiceReport to an array that contains it', () => {
        const invoiceReport: IInvoiceReport = sampleWithRequiredData;
        const invoiceReportCollection: IInvoiceReport[] = [
          {
            ...invoiceReport,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addInvoiceReportToCollectionIfMissing(invoiceReportCollection, invoiceReport);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a InvoiceReport to an array that doesn't contain it", () => {
        const invoiceReport: IInvoiceReport = sampleWithRequiredData;
        const invoiceReportCollection: IInvoiceReport[] = [sampleWithPartialData];
        expectedResult = service.addInvoiceReportToCollectionIfMissing(invoiceReportCollection, invoiceReport);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(invoiceReport);
      });

      it('should add only unique InvoiceReport to an array', () => {
        const invoiceReportArray: IInvoiceReport[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const invoiceReportCollection: IInvoiceReport[] = [sampleWithRequiredData];
        expectedResult = service.addInvoiceReportToCollectionIfMissing(invoiceReportCollection, ...invoiceReportArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const invoiceReport: IInvoiceReport = sampleWithRequiredData;
        const invoiceReport2: IInvoiceReport = sampleWithPartialData;
        expectedResult = service.addInvoiceReportToCollectionIfMissing([], invoiceReport, invoiceReport2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(invoiceReport);
        expect(expectedResult).toContain(invoiceReport2);
      });

      it('should accept null and undefined values', () => {
        const invoiceReport: IInvoiceReport = sampleWithRequiredData;
        expectedResult = service.addInvoiceReportToCollectionIfMissing([], null, invoiceReport, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(invoiceReport);
      });

      it('should return initial array if no InvoiceReport is added', () => {
        const invoiceReportCollection: IInvoiceReport[] = [sampleWithRequiredData];
        expectedResult = service.addInvoiceReportToCollectionIfMissing(invoiceReportCollection, undefined, null);
        expect(expectedResult).toEqual(invoiceReportCollection);
      });
    });

    describe('compareInvoiceReport', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareInvoiceReport(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 11344 };
        const entity2 = null;

        const compareResult1 = service.compareInvoiceReport(entity1, entity2);
        const compareResult2 = service.compareInvoiceReport(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 11344 };
        const entity2 = { id: 8598 };

        const compareResult1 = service.compareInvoiceReport(entity1, entity2);
        const compareResult2 = service.compareInvoiceReport(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 11344 };
        const entity2 = { id: 11344 };

        const compareResult1 = service.compareInvoiceReport(entity1, entity2);
        const compareResult2 = service.compareInvoiceReport(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
