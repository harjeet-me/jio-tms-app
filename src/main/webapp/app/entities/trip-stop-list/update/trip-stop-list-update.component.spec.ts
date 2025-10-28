import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { TripStopListService } from '../service/trip-stop-list.service';
import { ITripStopList } from '../trip-stop-list.model';
import { TripStopListFormService } from './trip-stop-list-form.service';

import { TripStopListUpdateComponent } from './trip-stop-list-update.component';

describe('TripStopList Management Update Component', () => {
  let comp: TripStopListUpdateComponent;
  let fixture: ComponentFixture<TripStopListUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let tripStopListFormService: TripStopListFormService;
  let tripStopListService: TripStopListService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TripStopListUpdateComponent],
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
      .overrideTemplate(TripStopListUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(TripStopListUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    tripStopListFormService = TestBed.inject(TripStopListFormService);
    tripStopListService = TestBed.inject(TripStopListService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const tripStopList: ITripStopList = { id: 26102 };

      activatedRoute.data = of({ tripStopList });
      comp.ngOnInit();

      expect(comp.tripStopList).toEqual(tripStopList);
    });
  });

  describe('save', () => {
    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITripStopList>>();
      const tripStopList = { id: 6023 };
      jest.spyOn(tripStopListFormService, 'getTripStopList').mockReturnValue({ id: null });
      jest.spyOn(tripStopListService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ tripStopList: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: tripStopList }));
      saveSubject.complete();

      // THEN
      expect(tripStopListFormService.getTripStopList).toHaveBeenCalled();
      expect(tripStopListService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });
  });
});
