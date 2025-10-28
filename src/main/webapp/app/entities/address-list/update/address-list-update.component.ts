import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IAddressList } from '../address-list.model';
import { AddressListService } from '../service/address-list.service';
import { AddressListFormGroup, AddressListFormService } from './address-list-form.service';

@Component({
  selector: 'jhi-address-list-update',
  templateUrl: './address-list-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AddressListUpdateComponent implements OnInit {
  isSaving = false;
  addressList: IAddressList | null = null;

  protected addressListService = inject(AddressListService);
  protected addressListFormService = inject(AddressListFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AddressListFormGroup = this.addressListFormService.createAddressListFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ addressList }) => {
      this.addressList = addressList;
      if (addressList) {
        this.updateForm(addressList);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const addressList = this.addressListFormService.getAddressList(this.editForm);
    this.subscribeToSaveResponse(this.addressListService.create(addressList));
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAddressList>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(addressList: IAddressList): void {
    this.addressList = addressList;
    this.addressListFormService.resetForm(this.editForm, addressList);
  }
}
