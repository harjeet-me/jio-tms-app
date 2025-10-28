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
import { IAccountingProfile } from '../accounting-profile.model';
import { AccountingProfileService } from '../service/accounting-profile.service';
import { AccountingProfileFormService } from './accounting-profile-form.service';

import { AccountingProfileUpdateComponent } from './accounting-profile-update.component';

describe('AccountingProfile Management Update Component', () => {
  let comp: AccountingProfileUpdateComponent;
  let fixture: ComponentFixture<AccountingProfileUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let accountingProfileFormService: AccountingProfileFormService;
  let accountingProfileService: AccountingProfileService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let discrimService: DiscrimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AccountingProfileUpdateComponent],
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
      .overrideTemplate(AccountingProfileUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AccountingProfileUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    accountingProfileFormService = TestBed.inject(AccountingProfileFormService);
    accountingProfileService = TestBed.inject(AccountingProfileService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    discrimService = TestBed.inject(DiscrimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const accountingProfile: IAccountingProfile = { id: 17038 };
      const dynamicData: IDynamicData = { id: 18156 };
      accountingProfile.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ accountingProfile });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const accountingProfile: IAccountingProfile = { id: 17038 };
      const auditInfo: IAuditInfo = { id: 28074 };
      accountingProfile.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ accountingProfile });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const accountingProfile: IAccountingProfile = { id: 17038 };
      const discrim: IDiscrim = { id: 683 };
      accountingProfile.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ accountingProfile });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const accountingProfile: IAccountingProfile = { id: 17038 };
      const dynamicData: IDynamicData = { id: 18156 };
      accountingProfile.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      accountingProfile.auditInfo = auditInfo;
      const discrim: IDiscrim = { id: 683 };
      accountingProfile.discrim = discrim;

      activatedRoute.data = of({ accountingProfile });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.accountingProfile).toEqual(accountingProfile);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAccountingProfile>>();
      const accountingProfile = { id: 9762 };
      jest.spyOn(accountingProfileFormService, 'getAccountingProfile').mockReturnValue(accountingProfile);
      jest.spyOn(accountingProfileService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ accountingProfile });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: accountingProfile }));
      saveSubject.complete();

      // THEN
      expect(accountingProfileFormService.getAccountingProfile).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(accountingProfileService.update).toHaveBeenCalledWith(expect.objectContaining(accountingProfile));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAccountingProfile>>();
      const accountingProfile = { id: 9762 };
      jest.spyOn(accountingProfileFormService, 'getAccountingProfile').mockReturnValue({ id: null });
      jest.spyOn(accountingProfileService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ accountingProfile: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: accountingProfile }));
      saveSubject.complete();

      // THEN
      expect(accountingProfileFormService.getAccountingProfile).toHaveBeenCalled();
      expect(accountingProfileService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAccountingProfile>>();
      const accountingProfile = { id: 9762 };
      jest.spyOn(accountingProfileService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ accountingProfile });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(accountingProfileService.update).toHaveBeenCalled();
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
  });
});
