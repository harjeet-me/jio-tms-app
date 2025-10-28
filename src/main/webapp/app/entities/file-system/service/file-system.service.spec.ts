import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IFileSystem } from '../file-system.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../file-system.test-samples';

import { FileSystemService } from './file-system.service';

const requireRestSample: IFileSystem = {
  ...sampleWithRequiredData,
};

describe('FileSystem Service', () => {
  let service: FileSystemService;
  let httpMock: HttpTestingController;
  let expectedResult: IFileSystem | IFileSystem[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(FileSystemService);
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

    it('should create a FileSystem', () => {
      const fileSystem = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(fileSystem).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a FileSystem', () => {
      const fileSystem = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(fileSystem).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a FileSystem', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of FileSystem', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a FileSystem', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addFileSystemToCollectionIfMissing', () => {
      it('should add a FileSystem to an empty array', () => {
        const fileSystem: IFileSystem = sampleWithRequiredData;
        expectedResult = service.addFileSystemToCollectionIfMissing([], fileSystem);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fileSystem);
      });

      it('should not add a FileSystem to an array that contains it', () => {
        const fileSystem: IFileSystem = sampleWithRequiredData;
        const fileSystemCollection: IFileSystem[] = [
          {
            ...fileSystem,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addFileSystemToCollectionIfMissing(fileSystemCollection, fileSystem);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a FileSystem to an array that doesn't contain it", () => {
        const fileSystem: IFileSystem = sampleWithRequiredData;
        const fileSystemCollection: IFileSystem[] = [sampleWithPartialData];
        expectedResult = service.addFileSystemToCollectionIfMissing(fileSystemCollection, fileSystem);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fileSystem);
      });

      it('should add only unique FileSystem to an array', () => {
        const fileSystemArray: IFileSystem[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const fileSystemCollection: IFileSystem[] = [sampleWithRequiredData];
        expectedResult = service.addFileSystemToCollectionIfMissing(fileSystemCollection, ...fileSystemArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const fileSystem: IFileSystem = sampleWithRequiredData;
        const fileSystem2: IFileSystem = sampleWithPartialData;
        expectedResult = service.addFileSystemToCollectionIfMissing([], fileSystem, fileSystem2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(fileSystem);
        expect(expectedResult).toContain(fileSystem2);
      });

      it('should accept null and undefined values', () => {
        const fileSystem: IFileSystem = sampleWithRequiredData;
        expectedResult = service.addFileSystemToCollectionIfMissing([], null, fileSystem, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(fileSystem);
      });

      it('should return initial array if no FileSystem is added', () => {
        const fileSystemCollection: IFileSystem[] = [sampleWithRequiredData];
        expectedResult = service.addFileSystemToCollectionIfMissing(fileSystemCollection, undefined, null);
        expect(expectedResult).toEqual(fileSystemCollection);
      });
    });

    describe('compareFileSystem', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareFileSystem(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 11734 };
        const entity2 = null;

        const compareResult1 = service.compareFileSystem(entity1, entity2);
        const compareResult2 = service.compareFileSystem(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 11734 };
        const entity2 = { id: 29154 };

        const compareResult1 = service.compareFileSystem(entity1, entity2);
        const compareResult2 = service.compareFileSystem(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 11734 };
        const entity2 = { id: 11734 };

        const compareResult1 = service.compareFileSystem(entity1, entity2);
        const compareResult2 = service.compareFileSystem(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
