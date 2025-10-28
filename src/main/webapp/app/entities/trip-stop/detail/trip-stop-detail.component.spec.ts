import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { TripStopDetailComponent } from './trip-stop-detail.component';

describe('TripStop Management Detail Component', () => {
  let comp: TripStopDetailComponent;
  let fixture: ComponentFixture<TripStopDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TripStopDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./trip-stop-detail.component').then(m => m.TripStopDetailComponent),
              resolve: { tripStop: () => of({ id: 14735 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(TripStopDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TripStopDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load tripStop on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', TripStopDetailComponent);

      // THEN
      expect(instance.tripStop()).toEqual(expect.objectContaining({ id: 14735 }));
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
