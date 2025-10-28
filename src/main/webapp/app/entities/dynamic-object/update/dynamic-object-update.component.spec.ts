import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IDynamicObject } from '../dynamic-object.model';
import { DynamicObjectService } from '../service/dynamic-object.service';
import { DynamicObjectFormService } from './dynamic-object-form.service';

import { DynamicObjectUpdateComponent } from './dynamic-object-update.component';

describe('DynamicObject Management Update Component', () => {
  let comp: DynamicObjectUpdateComponent;
  let fixture: ComponentFixture<DynamicObjectUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let dynamicObjectFormService: DynamicObjectFormService;
  let dynamicObjectService: DynamicObjectService;
  let discrimService: DiscrimService;
  let dynamicDataService: DynamicDataService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DynamicObjectUpdateComponent],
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
      .overrideTemplate(DynamicObjectUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DynamicObjectUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    dynamicObjectFormService = TestBed.inject(DynamicObjectFormService);
    dynamicObjectService = TestBed.inject(DynamicObjectService);
    discrimService = TestBed.inject(DiscrimService);
    dynamicDataService = TestBed.inject(DynamicDataService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Discrim query and add missing value', () => {
      const dynamicObject: IDynamicObject = { id: 29564 };
      const discrim: IDiscrim = { id: 683 };
      dynamicObject.discrim = discrim;

      const discrimCollection: IDiscrim[] = [{ id: 683 }];
      jest.spyOn(discrimService, 'query').mockReturnValue(of(new HttpResponse({ body: discrimCollection })));
      const additionalDiscrims = [discrim];
      const expectedCollection: IDiscrim[] = [...additionalDiscrims, ...discrimCollection];
      jest.spyOn(discrimService, 'addDiscrimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ dynamicObject });
      comp.ngOnInit();

      expect(discrimService.query).toHaveBeenCalled();
      expect(discrimService.addDiscrimToCollectionIfMissing).toHaveBeenCalledWith(
        discrimCollection,
        ...additionalDiscrims.map(expect.objectContaining),
      );
      expect(comp.discrimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call DynamicData query and add missing value', () => {
      const dynamicObject: IDynamicObject = { id: 29564 };
      const dynamicData: IDynamicData = { id: 18156 };
      dynamicObject.dynamicData = dynamicData;

      const dynamicDataCollection: IDynamicData[] = [{ id: 18156 }];
      jest.spyOn(dynamicDataService, 'query').mockReturnValue(of(new HttpResponse({ body: dynamicDataCollection })));
      const additionalDynamicData = [dynamicData];
      const expectedCollection: IDynamicData[] = [...additionalDynamicData, ...dynamicDataCollection];
      jest.spyOn(dynamicDataService, 'addDynamicDataToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ dynamicObject });
      comp.ngOnInit();

      expect(dynamicDataService.query).toHaveBeenCalled();
      expect(dynamicDataService.addDynamicDataToCollectionIfMissing).toHaveBeenCalledWith(
        dynamicDataCollection,
        ...additionalDynamicData.map(expect.objectContaining),
      );
      expect(comp.dynamicDataSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const dynamicObject: IDynamicObject = { id: 29564 };
      const discrim: IDiscrim = { id: 683 };
      dynamicObject.discrim = discrim;
      const dynamicData: IDynamicData = { id: 18156 };
      dynamicObject.dynamicData = dynamicData;

      activatedRoute.data = of({ dynamicObject });
      comp.ngOnInit();

      expect(comp.discrimsSharedCollection).toContainEqual(discrim);
      expect(comp.dynamicDataSharedCollection).toContainEqual(dynamicData);
      expect(comp.dynamicObject).toEqual(dynamicObject);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDynamicObject>>();
      const dynamicObject = { id: 7600 };
      jest.spyOn(dynamicObjectFormService, 'getDynamicObject').mockReturnValue(dynamicObject);
      jest.spyOn(dynamicObjectService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dynamicObject });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: dynamicObject }));
      saveSubject.complete();

      // THEN
      expect(dynamicObjectFormService.getDynamicObject).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(dynamicObjectService.update).toHaveBeenCalledWith(expect.objectContaining(dynamicObject));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDynamicObject>>();
      const dynamicObject = { id: 7600 };
      jest.spyOn(dynamicObjectFormService, 'getDynamicObject').mockReturnValue({ id: null });
      jest.spyOn(dynamicObjectService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dynamicObject: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: dynamicObject }));
      saveSubject.complete();

      // THEN
      expect(dynamicObjectFormService.getDynamicObject).toHaveBeenCalled();
      expect(dynamicObjectService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDynamicObject>>();
      const dynamicObject = { id: 7600 };
      jest.spyOn(dynamicObjectService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dynamicObject });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(dynamicObjectService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareDiscrim', () => {
      it('should forward to discrimService', () => {
        const entity = { id: 683 };
        const entity2 = { id: 32388 };
        jest.spyOn(discrimService, 'compareDiscrim');
        comp.compareDiscrim(entity, entity2);
        expect(discrimService.compareDiscrim).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareDynamicData', () => {
      it('should forward to dynamicDataService', () => {
        const entity = { id: 18156 };
        const entity2 = { id: 11390 };
        jest.spyOn(dynamicDataService, 'compareDynamicData');
        comp.compareDynamicData(entity, entity2);
        expect(dynamicDataService.compareDynamicData).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
