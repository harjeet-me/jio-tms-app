import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ICommodity } from '../commodity.model';
import { CommodityService } from '../service/commodity.service';
import { CommodityFormGroup, CommodityFormService } from './commodity-form.service';

@Component({
  selector: 'jhi-commodity-update',
  templateUrl: './commodity-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class CommodityUpdateComponent implements OnInit {
  isSaving = false;
  commodity: ICommodity | null = null;

  protected commodityService = inject(CommodityService);
  protected commodityFormService = inject(CommodityFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CommodityFormGroup = this.commodityFormService.createCommodityFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ commodity }) => {
      this.commodity = commodity;
      if (commodity) {
        this.updateForm(commodity);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const commodity = this.commodityFormService.getCommodity(this.editForm);
    if (commodity.id !== null) {
      this.subscribeToSaveResponse(this.commodityService.update(commodity));
    } else {
      this.subscribeToSaveResponse(this.commodityService.create(commodity));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ICommodity>>): void {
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

  protected updateForm(commodity: ICommodity): void {
    this.commodity = commodity;
    this.commodityFormService.resetForm(this.editForm, commodity);
  }
}
