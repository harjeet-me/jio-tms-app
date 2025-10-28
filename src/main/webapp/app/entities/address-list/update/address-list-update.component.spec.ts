import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { AddressListService } from '../service/address-list.service';
import { IAddressList } from '../address-list.model';
import { AddressListFormService } from './address-list-form.service';

import { AddressListUpdateComponent } from './address-list-update.component';

describe('AddressList Management Update Component', () => {
  let comp: AddressListUpdateComponent;
  let fixture: ComponentFixture<AddressListUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let addressListFormService: AddressListFormService;
  let addressListService: AddressListService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AddressListUpdateComponent],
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
      .overrideTemplate(AddressListUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AddressListUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    addressListFormService = TestBed.inject(AddressListFormService);
    addressListService = TestBed.inject(AddressListService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const addressList: IAddressList = { id: 17277 };

      activatedRoute.data = of({ addressList });
      comp.ngOnInit();

      expect(comp.addressList).toEqual(addressList);
    });
  });

  describe('save', () => {
    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAddressList>>();
      const addressList = { id: 8123 };
      jest.spyOn(addressListFormService, 'getAddressList').mockReturnValue({ id: null });
      jest.spyOn(addressListService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ addressList: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: addressList }));
      saveSubject.complete();

      // THEN
      expect(addressListFormService.getAddressList).toHaveBeenCalled();
      expect(addressListService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });
  });
});
