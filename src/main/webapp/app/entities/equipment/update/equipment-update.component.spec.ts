import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IInsurance } from 'app/entities/insurance/insurance.model';
import { InsuranceService } from 'app/entities/insurance/service/insurance.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IEquipment } from '../equipment.model';
import { EquipmentService } from '../service/equipment.service';
import { EquipmentFormService } from './equipment-form.service';

import { EquipmentUpdateComponent } from './equipment-update.component';

describe('Equipment Management Update Component', () => {
  let comp: EquipmentUpdateComponent;
  let fixture: ComponentFixture<EquipmentUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let equipmentFormService: EquipmentFormService;
  let equipmentService: EquipmentService;
  let dynamicDataService: DynamicDataService;
  let auditInfoService: AuditInfoService;
  let insuranceService: InsuranceService;
  let discrimService: DiscrimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [EquipmentUpdateComponent],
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
      .overrideTemplate(EquipmentUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(EquipmentUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    equipmentFormService = TestBed.inject(EquipmentFormService);
    equipmentService = TestBed.inject(EquipmentService);
    dynamicDataService = TestBed.inject(DynamicDataService);
    auditInfoService = TestBed.inject(AuditInfoService);
    insuranceService = TestBed.inject(InsuranceService);
    discrimService = TestBed.inject(DiscrimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call dynamicData query and add missing value', () => {
      const equipment: IEquipment = { id: 27075 };
      const dynamicData: IDynamicData = { id: 18156 };
      equipment.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const expectedCollection: IDynamicData[] = [dynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(dynamicDataCollection, dynamicData);
      expect(comp.dynamicDataCollection).toEqual(expectedCollection);
    });

    it('should call auditInfo query and add missing value', () => {
      const equipment: IEquipment = { id: 27075 };
      const auditInfo: IAuditInfo = { id: 28074 };
      equipment.auditInfo = auditInfo;

      const auditInfoCollection: IAuditInfo[] = [{ id: 28074 }];
      jest.spyOn(auditInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: auditInfoCollection })));
      const expectedCollection: IAuditInfo[] = [auditInfo, ...auditInfoCollection];
      jest.spyOn(auditInfoService, 'addAuditInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      expect(auditInfoService.query).toHaveBeenCalled();
      expect(auditInfoService.addAuditInfoToCollectionIfMissing).toHaveBeenCalledWith(auditInfoCollection, auditInfo);
      expect(comp.auditInfosCollection).toEqual(expectedCollection);
    });

    it('should call insurance query and add missing value', () => {
      const equipment: IEquipment = { id: 27075 };
      const insurance: IInsurance = { id: 10155 };
      equipment.insurance = insurance;

      const insuranceCollection: IInsurance[] = [{ id: 10155 }];
      jest.spyOn(insuranceService, 'query').mockReturnValue(of(new HttpResponse({ body: insuranceCollection })));
      const expectedCollection: IInsurance[] = [insurance, ...insuranceCollection];
      jest.spyOn(insuranceService, 'addInsuranceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      expect(insuranceService.query).toHaveBeenCalled();
      expect(insuranceService.addInsuranceToCollectionIfMissing).toHaveBeenCalledWith(insuranceCollection, insurance);
      expect(comp.insurancesCollection).toEqual(expectedCollection);
    });

    it('should call Discrim query and add missing value', () => {
      const equipment: IEquipment = { id: 27075 };
      const discrim: IDiscrim = { id: 683 };
      equipment.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const equipment: IEquipment = { id: 27075 };
      const dynamicData: IDynamicData = { id: 18156 };
      equipment.dynamicData = dynamicData;
      const auditInfo: IAuditInfo = { id: 28074 };
      equipment.auditInfo = auditInfo;
      const insurance: IInsurance = { id: 10155 };
      equipment.insurance = insurance;
      const discrim: IDiscrim = { id: 683 };
      equipment.discrim = discrim;

      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      expect(comp.dynamicDataCollection).toContainEqual(dynamicData);
      expect(comp.auditInfosCollection).toContainEqual(auditInfo);
      expect(comp.insurancesCollection).toContainEqual(insurance);
      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.equipment).toEqual(equipment);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEquipment>>();
      const equipment = { id: 169 };
      jest.spyOn(equipmentFormService, 'getEquipment').mockReturnValue(equipment);
      jest.spyOn(equipmentService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: equipment }));
      saveSubject.complete();

      // THEN
      expect(equipmentFormService.getEquipment).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(equipmentService.update).toHaveBeenCalledWith(expect.objectContaining(equipment));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEquipment>>();
      const equipment = { id: 169 };
      jest.spyOn(equipmentFormService, 'getEquipment').mockReturnValue({ id: null });
      jest.spyOn(equipmentService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ equipment: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: equipment }));
      saveSubject.complete();

      // THEN
      expect(equipmentFormService.getEquipment).toHaveBeenCalled();
      expect(equipmentService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEquipment>>();
      const equipment = { id: 169 };
      jest.spyOn(equipmentService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ equipment });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(equipmentService.update).toHaveBeenCalled();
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

    describe('compareInsurance', () => {
      it('should forward to insuranceService', () => {
        const entity = { id: 10155 };
        const entity2 = { id: 13270 };
        jest.spyOn(insuranceService, 'compareInsurance');
        comp.compareInsurance(entity, entity2);
        expect(insuranceService.compareInsurance).toHaveBeenCalledWith(entity, entity2);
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
