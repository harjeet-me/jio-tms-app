import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { AuditInfoService } from '../service/audit-info.service';
import { IAuditInfo } from '../audit-info.model';
import { AuditInfoFormService } from './audit-info-form.service';

import { AuditInfoUpdateComponent } from './audit-info-update.component';

describe('AuditInfo Management Update Component', () => {
  let comp: AuditInfoUpdateComponent;
  let fixture: ComponentFixture<AuditInfoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let auditInfoFormService: AuditInfoFormService;
  let auditInfoService: AuditInfoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AuditInfoUpdateComponent],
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
      .overrideTemplate(AuditInfoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AuditInfoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    auditInfoFormService = TestBed.inject(AuditInfoFormService);
    auditInfoService = TestBed.inject(AuditInfoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const auditInfo: IAuditInfo = { id: 6043 };

      activatedRoute.data = of({ auditInfo });
      comp.ngOnInit();

      expect(comp.auditInfo).toEqual(auditInfo);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAuditInfo>>();
      const auditInfo = { id: 28074 };
      jest.spyOn(auditInfoFormService, 'getAuditInfo').mockReturnValue(auditInfo);
      jest.spyOn(auditInfoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ auditInfo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: auditInfo }));
      saveSubject.complete();

      // THEN
      expect(auditInfoFormService.getAuditInfo).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(auditInfoService.update).toHaveBeenCalledWith(expect.objectContaining(auditInfo));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAuditInfo>>();
      const auditInfo = { id: 28074 };
      jest.spyOn(auditInfoFormService, 'getAuditInfo').mockReturnValue({ id: null });
      jest.spyOn(auditInfoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ auditInfo: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: auditInfo }));
      saveSubject.complete();

      // THEN
      expect(auditInfoFormService.getAuditInfo).toHaveBeenCalled();
      expect(auditInfoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAuditInfo>>();
      const auditInfo = { id: 28074 };
      jest.spyOn(auditInfoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ auditInfo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(auditInfoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
