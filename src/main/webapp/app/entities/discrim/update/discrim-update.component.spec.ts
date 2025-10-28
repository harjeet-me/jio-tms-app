import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { DiscrimService } from '../service/discrim.service';
import { IDiscrim } from '../discrim.model';
import { DiscrimFormService } from './discrim-form.service';

import { DiscrimUpdateComponent } from './discrim-update.component';

describe('Discrim Management Update Component', () => {
  let comp: DiscrimUpdateComponent;
  let fixture: ComponentFixture<DiscrimUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let discrimFormService: DiscrimFormService;
  let discrimService: DiscrimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DiscrimUpdateComponent],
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
      .overrideTemplate(DiscrimUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DiscrimUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    discrimFormService = TestBed.inject(DiscrimFormService);
    discrimService = TestBed.inject(DiscrimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const discrim: IDiscrim = { id: 32388 };

      activatedRoute.data = of({ discrim });
      comp.ngOnInit();

      expect(comp.discrim).toEqual(discrim);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDiscrim>>();
      const discrim = { id: 683 };
      jest.spyOn(discrimFormService, 'getDiscrim').mockReturnValue(discrim);
      jest.spyOn(discrimService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ discrim });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: discrim }));
      saveSubject.complete();

      // THEN
      expect(discrimFormService.getDiscrim).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(discrimService.update).toHaveBeenCalledWith(expect.objectContaining(discrim));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDiscrim>>();
      const discrim = { id: 683 };
      jest.spyOn(discrimFormService, 'getDiscrim').mockReturnValue({ id: null });
      jest.spyOn(discrimService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ discrim: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: discrim }));
      saveSubject.complete();

      // THEN
      expect(discrimFormService.getDiscrim).toHaveBeenCalled();
      expect(discrimService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDiscrim>>();
      const discrim = { id: 683 };
      jest.spyOn(discrimService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ discrim });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(discrimService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
