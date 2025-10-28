import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { TripStopListDetailComponent } from './trip-stop-list-detail.component';

describe('TripStopList Management Detail Component', () => {
  let comp: TripStopListDetailComponent;
  let fixture: ComponentFixture<TripStopListDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TripStopListDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./trip-stop-list-detail.component').then(m => m.TripStopListDetailComponent),
              resolve: { tripStopList: () => of({ id: 6023 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(TripStopListDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TripStopListDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load tripStopList on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', TripStopListDetailComponent);

      // THEN
      expect(instance.tripStopList()).toEqual(expect.objectContaining({ id: 6023 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
