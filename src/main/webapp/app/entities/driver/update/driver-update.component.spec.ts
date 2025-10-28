import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { IConversation } from 'app/entities/conversation/conversation.model';
import { ConversationService } from 'app/entities/conversation/service/conversation.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IDriver } from '../driver.model';
import { DriverService } from '../service/driver.service';
import { DriverFormService } from './driver-form.service';

import { DriverUpdateComponent } from './driver-update.component';

describe('Driver Management Update Component', () => {
  let comp: DriverUpdateComponent;
  let fixture: ComponentFixture<DriverUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let driverFormService: DriverFormService;
  let driverService: DriverService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let fileEnvelopeService: FileEnvelopeService;
  let conversationService: ConversationService;
  let discrimService: DiscrimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DriverUpdateComponent],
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
      .overrideTemplate(DriverUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DriverUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    driverFormService = TestBed.inject(DriverFormService);
    driverService = TestBed.inject(DriverService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    fileEnvelopeService = TestBed.inject(FileEnvelopeService);
    conversationService = TestBed.inject(ConversationService);
    discrimService = TestBed.inject(DiscrimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const driver: IDriver = { id: 7800 };
      const dynamicData: IDynamicData = { id: 18156 };
      driver.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const driver: IDriver = { id: 7800 };
      const auditInfo: IAuditInfo = { id: 28074 };
      driver.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call files query and add missing value', () => {
      const driver: IDriver = { id: 7800 };
      const files: IFileEnvelope = { id: 25044 };
      driver.files = files;

      const filesCollection: IFileEnvelope[] = [{ id: 25044 }];
      jest.spyOn(fileEnvelopeService, 'query').mockReturnValue(of(new HttpResponse({ body: filesCollection })));
      const expectedCollection: IFileEnvelope[] = [files, ...filesCollection];
      jest.spyOn(fileEnvelopeService, 'addFileEnvelopeToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      expect(fileEnvelopeService.query).toHaveBeenCalled();
      expect(fileEnvelopeService.addFileEnvelopeToCollectionIfMissing).toHaveBeenCalledWith(filesCollection, files);
      expect(comp.filesCollection).toEqual(expectedCollection);
    });

    it('should call conversation query and add missing value', () => {
      const driver: IDriver = { id: 7800 };
      const conversation: IConversation = { id: 5450 };
      driver.conversation = conversation;

      const conversationCollection: IConversation[] = [{ id: 5450 }];
      jest.spyOn(conversationService, 'query').mockReturnValue(of(new HttpResponse({ body: conversationCollection })));
      const expectedCollection: IConversation[] = [conversation, ...conversationCollection];
      jest.spyOn(conversationService, 'addConversationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      expect(conversationService.query).toHaveBeenCalled();
      expect(conversationService.addConversationToCollectionIfMissing).toHaveBeenCalledWith(conversationCollection, conversation);
      expect(comp.conversationsCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const driver: IDriver = { id: 7800 };
      const discrim: IDiscrim = { id: 683 };
      driver.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const driver: IDriver = { id: 7800 };
      const dynamicData: IDynamicData = { id: 18156 };
      driver.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      driver.auditInfo = auditInfo;
      const files: IFileEnvelope = { id: 25044 };
      driver.files = files;
      const conversation: IConversation = { id: 5450 };
      driver.conversation = conversation;
      const discrim: IDiscrim = { id: 683 };
      driver.discrim = discrim;

      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.filesCollection).toContainEqual(files);
      expect(comp.conversationsCollection).toContainEqual(conversation);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.driver).toEqual(driver);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDriver>>();
      const driver = { id: 27475 };
      jest.spyOn(driverFormService, 'getDriver').mockReturnValue(driver);
      jest.spyOn(driverService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: driver }));
      saveSubject.complete();

      // THEN
      expect(driverFormService.getDriver).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(driverService.update).toHaveBeenCalledWith(expect.objectContaining(driver));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDriver>>();
      const driver = { id: 27475 };
      jest.spyOn(driverFormService, 'getDriver').mockReturnValue({ id: null });
      jest.spyOn(driverService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ driver: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: driver }));
      saveSubject.complete();

      // THEN
      expect(driverFormService.getDriver).toHaveBeenCalled();
      expect(driverService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDriver>>();
      const driver = { id: 27475 };
      jest.spyOn(driverService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ driver });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(driverService.update).toHaveBeenCalled();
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

    describe('compareFileEnvelope', () => {
      it('should forward to fileEnvelopeService', () => {
        const entity = { id: 25044 };
        const entity2 = { id: 15320 };
        jest.spyOn(fileEnvelopeService, 'compareFileEnvelope');
        comp.compareFileEnvelope(entity, entity2);
        expect(fileEnvelopeService.compareFileEnvelope).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareConversation', () => {
      it('should forward to conversationService', () => {
        const entity = { id: 5450 };
        const entity2 = { id: 10029 };
        jest.spyOn(conversationService, 'compareConversation');
        comp.compareConversation(entity, entity2);
        expect(conversationService.compareConversation).toHaveBeenCalledWith(entity, entity2);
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
  });
});
