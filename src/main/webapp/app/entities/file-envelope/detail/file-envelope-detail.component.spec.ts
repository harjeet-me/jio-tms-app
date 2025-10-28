import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { FileEnvelopeDetailComponent } from './file-envelope-detail.component';

describe('FileEnvelope Management Detail Component', () => {
  let comp: FileEnvelopeDetailComponent;
  let fixture: ComponentFixture<FileEnvelopeDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FileEnvelopeDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./file-envelope-detail.component').then(m => m.FileEnvelopeDetailComponent),
              resolve: { fileEnvelope: () => of({ id: 25044 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(FileEnvelopeDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FileEnvelopeDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load fileEnvelope on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', FileEnvelopeDetailComponent);

      // THEN
      expect(instance.fileEnvelope()).toEqual(expect.objectContaining({ id: 25044 }));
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
