import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DynamicObjectDetailComponent } from './dynamic-object-detail.component';

describe('DynamicObject Management Detail Component', () => {
  let comp: DynamicObjectDetailComponent;
  let fixture: ComponentFixture<DynamicObjectDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DynamicObjectDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./dynamic-object-detail.component').then(m => m.DynamicObjectDetailComponent),
              resolve: { dynamicObject: () => of({ id: 7600 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DynamicObjectDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DynamicObjectDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load dynamicObject on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DynamicObjectDetailComponent);

      // THEN
      expect(instance.dynamicObject()).toEqual(expect.objectContaining({ id: 7600 }));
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
