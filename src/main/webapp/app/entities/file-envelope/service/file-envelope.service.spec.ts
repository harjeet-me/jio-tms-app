import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IFileEnvelope } from '../file-envelope.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../file-envelope.test-samples';

import { FileEnvelopeService } from './file-envelope.service';

const requireRestSample: IFileEnvelope = {
  ...sampleWithRequiredData,
};

describe('FileEnvelope Service', () => {
  let service: FileEnvelopeService;
  let httpMock: HttpTestingController;
  let expectedResult: IFileEnvelope | IFileEnvelope[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(FileEnvelopeService);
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

    it('should create a FileEnvelope', () => {
      const fileEnvelope = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(fileEnvelope).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a FileEnvelope', () => {
      const fileEnvelope = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(fileEnvelope).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a FileEnvelope', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of FileEnvelope', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a FileEnvelope', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addFileEnvelopeToCollectionIfMissing', () => {
      it('should add a FileEnvelope to an empty array', () => {
        const fileEnvelope: IFileEnvelope = sampleWithRequiredData;
        expectedResult = service.addFileEnvelopeToCollectionIfMissing([], fileEnvelope);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fileEnvelope);
      });

      it('should not add a FileEnvelope to an array that contains it', () => {
        const fileEnvelope: IFileEnvelope = sampleWithRequiredData;
        const fileEnvelopeCollection: IFileEnvelope[] = [
          {
            ...fileEnvelope,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addFileEnvelopeToCollectionIfMissing(fileEnvelopeCollection, fileEnvelope);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a FileEnvelope to an array that doesn't contain it", () => {
        const fileEnvelope: IFileEnvelope = sampleWithRequiredData;
        const fileEnvelopeCollection: IFileEnvelope[] = [sampleWithPartialData];
        expectedResult = service.addFileEnvelopeToCollectionIfMissing(fileEnvelopeCollection, fileEnvelope);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fileEnvelope);
      });

      it('should add only unique FileEnvelope to an array', () => {
        const fileEnvelopeArray: IFileEnvelope[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const fileEnvelopeCollection: IFileEnvelope[] = [sampleWithRequiredData];
        expectedResult = service.addFileEnvelopeToCollectionIfMissing(fileEnvelopeCollection, ...fileEnvelopeArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const fileEnvelope: IFileEnvelope = sampleWithRequiredData;
        const fileEnvelope2: IFileEnvelope = sampleWithPartialData;
        expectedResult = service.addFileEnvelopeToCollectionIfMissing([], fileEnvelope, fileEnvelope2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fileEnvelope);
        expect(expectedResult).toContain(fileEnvelope2);
      });

      it('should accept null and undefined values', () => {
        const fileEnvelope: IFileEnvelope = sampleWithRequiredData;
        expectedResult = service.addFileEnvelopeToCollectionIfMissing([], null, fileEnvelope, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fileEnvelope);
      });

      it('should return initial array if no FileEnvelope is added', () => {
        const fileEnvelopeCollection: IFileEnvelope[] = [sampleWithRequiredData];
        expectedResult = service.addFileEnvelopeToCollectionIfMissing(fileEnvelopeCollection, undefined, null);
        expect(expectedResult).toEqual(fileEnvelopeCollection);
      });
    });

    describe('compareFileEnvelope', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareFileEnvelope(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 25044 };
        const entity2 = null;

        const compareResult1 = service.compareFileEnvelope(entity1, entity2);
        const compareResult2 = service.compareFileEnvelope(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 25044 };
        const entity2 = { id: 15320 };

        const compareResult1 = service.compareFileEnvelope(entity1, entity2);
        const compareResult2 = service.compareFileEnvelope(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 25044 };
        const entity2 = { id: 25044 };

        const compareResult1 = service.compareFileEnvelope(entity1, entity2);
        const compareResult2 = service.compareFileEnvelope(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
