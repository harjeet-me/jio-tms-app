import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { IFileSystem } from '../file-system.model';
import { FileSystemService } from '../service/file-system.service';
import { FileSystemFormService } from './file-system-form.service';

import { FileSystemUpdateComponent } from './file-system-update.component';

describe('FileSystem Management Update Component', () => {
  let comp: FileSystemUpdateComponent;
  let fixture: ComponentFixture<FileSystemUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let fileSystemFormService: FileSystemFormService;
  let fileSystemService: FileSystemService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let discrimService: DiscrimService;
  let fileEnvelopeService: FileEnvelopeService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [FileSystemUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(FileSystemUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(FileSystemUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    fileSystemFormService = TestBed.inject(FileSystemFormService);
    fileSystemService = TestBed.inject(FileSystemService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    discrimService = TestBed.inject(DiscrimService);
    fileEnvelopeService = TestBed.inject(FileEnvelopeService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const fileSystem: IFileSystem = { id: 29154 };
      const dynamicData: IDynamicData = { id: 18156 };
      fileSystem.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const fileSystem: IFileSystem = { id: 29154 };
      const auditInfo: IAuditInfo = { id: 28074 };
      fileSystem.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const fileSystem: IFileSystem = { id: 29154 };
      const discrim: IDiscrim = { id: 683 };
      fileSystem.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call FileEnvelope query and add missing value', () => {
      const fileSystem: IFileSystem = { id: 29154 };
      const fileEnvelope: IFileEnvelope = { id: 25044 };
      fileSystem.fileEnvelope = fileEnvelope;

      const fileEnvelopeCollection: IFileEnvelope[] = [{ id: 25044 }];
      jest.spyOn(fileEnvelopeService, 'query').mockReturnValue(of(new HttpResponse({ body: fileEnvelopeCollection })));
      const additionalFileEnvelopes = [fileEnvelope];
      const expectedCollection: IFileEnvelope[] = [...additionalFileEnvelopes, ...fileEnvelopeCollection];
      jest.spyOn(fileEnvelopeService, 'addFileEnvelopeToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      expect(fileEnvelopeService.query).toHaveBeenCalled();
      expect(fileEnvelopeService.addFileEnvelopeToCollectionIfMissing).toHaveBeenCalledWith(
        fileEnvelopeCollection,
        ...additionalFileEnvelopes.map(expect.objectContaining),
      );
      expect(comp.fileEnvelopesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const fileSystem: IFileSystem = { id: 29154 };
      const dynamicData: IDynamicData = { id: 18156 };
      fileSystem.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      fileSystem.auditInfo = auditInfo;
      const discrim: IDiscrim = { id: 683 };
      fileSystem.discrim = discrim;
      const fileEnvelope: IFileEnvelope = { id: 25044 };
      fileSystem.fileEnvelope = fileEnvelope;

      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.fileEnvelopesSharedCollection).toContainEqual(fileEnvelope);
      expect(comp.fileSystem).toEqual(fileSystem);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFileSystem>>();
      const fileSystem = { id: 11734 };
      jest.spyOn(fileSystemFormService, 'getFileSystem').mockReturnValue(fileSystem);
      jest.spyOn(fileSystemService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: fileSystem }));
      saveSubject.complete();

      // THEN
      expect(fileSystemFormService.getFileSystem).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(fileSystemService.update).toHaveBeenCalledWith(expect.objectContaining(fileSystem));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFileSystem>>();
      const fileSystem = { id: 11734 };
      jest.spyOn(fileSystemFormService, 'getFileSystem').mockReturnValue({ id: null });
      jest.spyOn(fileSystemService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fileSystem: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: fileSystem }));
      saveSubject.complete();

      // THEN
      expect(fileSystemFormService.getFileSystem).toHaveBeenCalled();
      expect(fileSystemService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFileSystem>>();
      const fileSystem = { id: 11734 };
      jest.spyOn(fileSystemService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fileSystem });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(fileSystemService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareDynamicData', () => {
      it('should forward to dynamicDataService', () => {
        const entity = { id: 18156 };
        const entity2 = { id: 11390 };
        jest.spyOn(dynamicDataService, 'compareDynamicData');
        comp.compareDynamicData(entity, entity2);
        expect(dynamicDataService.compareDynamicData).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAuditInfo', () => {
      it('should forward to auditInfoService', () => {
        const entity = { id: 28074 };
        const entity2 = { id: 6043 };
        jest.spyOn(auditInfoService, 'compareAuditInfo');
        comp.compareAuditInfo(entity, entity2);
        expect(auditInfoService.compareAuditInfo).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareDiscrim', () => {
      it('should forward to discrimService', () => {
        const entity = { id: 683 };
        const entity2 = { id: 32388 };
        jest.spyOn(discrimService, 'compareDiscrim');
        comp.compareDiscrim(entity, entity2);
        expect(discrimService.compareDiscrim).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareFileEnvelope', () => {
      it('should forward to fileEnvelopeService', () => {
        const entity = { id: 25044 };
        const entity2 = { id: 15320 };
        jest.spyOn(fileEnvelopeService, 'compareFileEnvelope');
        comp.compareFileEnvelope(entity, entity2);
        expect(fileEnvelopeService.compareFileEnvelope).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
