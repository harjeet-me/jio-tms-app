import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { CommodityDetailComponent } from './commodity-detail.component';

describe('Commodity Management Detail Component', () => {
  let comp: CommodityDetailComponent;
  let fixture: ComponentFixture<CommodityDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CommodityDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./commodity-detail.component').then(m => m.CommodityDetailComponent),
              resolve: { commodity: () => of({ id: 5861 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(CommodityDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CommodityDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load commodity on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', CommodityDetailComponent);

      // THEN
      expect(instance.commodity()).toEqual(expect.objectContaining({ id: 5861 }));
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
