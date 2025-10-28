import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IMessage } from '../message.model';
import { MessageService } from '../service/message.service';
import { MessageFormService } from './message-form.service';

import { MessageUpdateComponent } from './message-update.component';

describe('Message Management Update Component', () => {
  let comp: MessageUpdateComponent;
  let fixture: ComponentFixture<MessageUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let messageFormService: MessageFormService;
  let messageService: MessageService;
  let auditInfoService: AuditInfoService;
  let discrimService: DiscrimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [MessageUpdateComponent],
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
      .overrideTemplate(MessageUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(MessageUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    messageFormService = TestBed.inject(MessageFormService);
    messageService = TestBed.inject(MessageService);
    auditInfoService = TestBed.inject(AuditInfoService);
    discrimService = TestBed.inject(DiscrimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call auditInfo query and add missing value', () => {
      const message: IMessage = { id: 11110 };
      const auditInfo: IAuditInfo = { id: 28074 };
      message.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ message });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const message: IMessage = { id: 11110 };
      const discrim: IDiscrim = { id: 683 };
      message.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ message });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const message: IMessage = { id: 11110 };
      const auditInfo: IAuditInfo = { id: 28074 };
      message.auditInfo = auditInfo;
      const discrim: IDiscrim = { id: 683 };
      message.discrim = discrim;

      activatedRoute.data = of({ message });
      comp.ngOnInit();

      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.message).toEqual(message);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMessage>>();
      const message = { id: 6456 };
      jest.spyOn(messageFormService, 'getMessage').mockReturnValue(message);
      jest.spyOn(messageService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ message });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: message }));
      saveSubject.complete();

      // THEN
      expect(messageFormService.getMessage).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(messageService.update).toHaveBeenCalledWith(expect.objectContaining(message));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMessage>>();
      const message = { id: 6456 };
      jest.spyOn(messageFormService, 'getMessage').mockReturnValue({ id: null });
      jest.spyOn(messageService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ message: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: message }));
      saveSubject.complete();

      // THEN
      expect(messageFormService.getMessage).toHaveBeenCalled();
      expect(messageService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMessage>>();
      const message = { id: 6456 };
      jest.spyOn(messageService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ message });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(messageService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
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
  });
});
