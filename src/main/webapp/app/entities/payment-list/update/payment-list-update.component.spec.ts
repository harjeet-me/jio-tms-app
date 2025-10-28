import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { PaymentListService } from '../service/payment-list.service';
import { IPaymentList } from '../payment-list.model';
import { PaymentListFormService } from './payment-list-form.service';

import { PaymentListUpdateComponent } from './payment-list-update.component';

describe('PaymentList Management Update Component', () => {
  let comp: PaymentListUpdateComponent;
  let fixture: ComponentFixture<PaymentListUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let paymentListFormService: PaymentListFormService;
  let paymentListService: PaymentListService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [PaymentListUpdateComponent],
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
      .overrideTemplate(PaymentListUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(PaymentListUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    paymentListFormService = TestBed.inject(PaymentListFormService);
    paymentListService = TestBed.inject(PaymentListService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const paymentList: IPaymentList = { id: 8511 };

      activatedRoute.data = of({ paymentList });
      comp.ngOnInit();

      expect(comp.paymentList).toEqual(paymentList);
    });
  });

  describe('save', () => {
    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPaymentList>>();
      const paymentList = { id: 9321 };
      jest.spyOn(paymentListFormService, 'getPaymentList').mockReturnValue({ id: null });
      jest.spyOn(paymentListService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentList: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: paymentList }));
      saveSubject.complete();

      // THEN
      expect(paymentListFormService.getPaymentList).toHaveBeenCalled();
      expect(paymentListService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });
  });
});
