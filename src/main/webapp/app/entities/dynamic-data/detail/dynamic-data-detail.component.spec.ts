import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DynamicDataDetailComponent } from './dynamic-data-detail.component';

describe('DynamicData Management Detail Component', () => {
  let comp: DynamicDataDetailComponent;
  let fixture: ComponentFixture<DynamicDataDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DynamicDataDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./dynamic-data-detail.component').then(m => m.DynamicDataDetailComponent),
              resolve: { dynamicData: () => of({ id: 18156 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DynamicDataDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DynamicDataDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load dynamicData on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DynamicDataDetailComponent);

      // THEN
      expect(instance.dynamicData()).toEqual(expect.objectContaining({ id: 18156 }));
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
