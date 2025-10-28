import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { AccountHistoryService } from '../service/account-history.service';
import { IAccountHistory } from '../account-history.model';
import { AccountHistoryFormService } from './account-history-form.service';

import { AccountHistoryUpdateComponent } from './account-history-update.component';

describe('AccountHistory Management Update Component', () => {
  let comp: AccountHistoryUpdateComponent;
  let fixture: ComponentFixture<AccountHistoryUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let accountHistoryFormService: AccountHistoryFormService;
  let accountHistoryService: AccountHistoryService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AccountHistoryUpdateComponent],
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
      .overrideTemplate(AccountHistoryUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AccountHistoryUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    accountHistoryFormService = TestBed.inject(AccountHistoryFormService);
    accountHistoryService = TestBed.inject(AccountHistoryService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const accountHistory: IAccountHistory = { id: 16962 };

      activatedRoute.data = of({ accountHistory });
      comp.ngOnInit();

      expect(comp.accountHistory).toEqual(accountHistory);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAccountHistory>>();
      const accountHistory = { id: 6042 };
      jest.spyOn(accountHistoryFormService, 'getAccountHistory').mockReturnValue(accountHistory);
      jest.spyOn(accountHistoryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ accountHistory });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: accountHistory }));
      saveSubject.complete();

      // THEN
      expect(accountHistoryFormService.getAccountHistory).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(accountHistoryService.update).toHaveBeenCalledWith(expect.objectContaining(accountHistory));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAccountHistory>>();
      const accountHistory = { id: 6042 };
      jest.spyOn(accountHistoryFormService, 'getAccountHistory').mockReturnValue({ id: null });
      jest.spyOn(accountHistoryService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ accountHistory: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: accountHistory }));
      saveSubject.complete();

      // THEN
      expect(accountHistoryFormService.getAccountHistory).toHaveBeenCalled();
      expect(accountHistoryService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAccountHistory>>();
      const accountHistory = { id: 6042 };
      jest.spyOn(accountHistoryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ accountHistory });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(accountHistoryService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
