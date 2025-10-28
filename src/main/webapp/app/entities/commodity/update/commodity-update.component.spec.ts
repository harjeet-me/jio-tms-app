import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { CommodityService } from '../service/commodity.service';
import { ICommodity } from '../commodity.model';
import { CommodityFormService } from './commodity-form.service';

import { CommodityUpdateComponent } from './commodity-update.component';

describe('Commodity Management Update Component', () => {
  let comp: CommodityUpdateComponent;
  let fixture: ComponentFixture<CommodityUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let commodityFormService: CommodityFormService;
  let commodityService: CommodityService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [CommodityUpdateComponent],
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
      .overrideTemplate(CommodityUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(CommodityUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    commodityFormService = TestBed.inject(CommodityFormService);
    commodityService = TestBed.inject(CommodityService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const commodity: ICommodity = { id: 25592 };

      activatedRoute.data = of({ commodity });
      comp.ngOnInit();

      expect(comp.commodity).toEqual(commodity);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICommodity>>();
      const commodity = { id: 5861 };
      jest.spyOn(commodityFormService, 'getCommodity').mockReturnValue(commodity);
      jest.spyOn(commodityService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ commodity });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: commodity }));
      saveSubject.complete();

      // THEN
      expect(commodityFormService.getCommodity).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(commodityService.update).toHaveBeenCalledWith(expect.objectContaining(commodity));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICommodity>>();
      const commodity = { id: 5861 };
      jest.spyOn(commodityFormService, 'getCommodity').mockReturnValue({ id: null });
      jest.spyOn(commodityService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ commodity: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: commodity }));
      saveSubject.complete();

      // THEN
      expect(commodityFormService.getCommodity).toHaveBeenCalled();
      expect(commodityService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICommodity>>();
      const commodity = { id: 5861 };
      jest.spyOn(commodityService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ commodity });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(commodityService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
