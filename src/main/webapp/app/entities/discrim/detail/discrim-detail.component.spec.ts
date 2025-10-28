import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DiscrimDetailComponent } from './discrim-detail.component';

describe('Discrim Management Detail Component', () => {
  let comp: DiscrimDetailComponent;
  let fixture: ComponentFixture<DiscrimDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DiscrimDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./discrim-detail.component').then(m => m.DiscrimDetailComponent),
              resolve: { discrim: () => of({ id: 683 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DiscrimDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DiscrimDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load discrim on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DiscrimDetailComponent);

      // THEN
      expect(instance.discrim()).toEqual(expect.objectContaining({ id: 683 }));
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
