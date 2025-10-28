import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { DataType } from 'app/entities/enumerations/data-type.model';
import { DynamicObjectService } from '../service/dynamic-object.service';
import { IDynamicObject } from '../dynamic-object.model';
import { DynamicObjectFormGroup, DynamicObjectFormService } from './dynamic-object-form.service';

@Component({
  selector: 'jhi-dynamic-object-update',
  templateUrl: './dynamic-object-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DynamicObjectUpdateComponent implements OnInit {
  isSaving = false;
  dynamicObject: IDynamicObject | null = null;
  dataTypeValues = Object.keys(DataType);

  discrimsSharedCollection: IDiscrim[] = [];
  dynamicDataSharedCollection: IDynamicData[] = [];

  protected dynamicObjectService = inject(DynamicObjectService);
  protected dynamicObjectFormService = inject(DynamicObjectFormService);
  protected discrimService = inject(DiscrimService);
  protected dynamicDataService = inject(DynamicDataService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DynamicObjectFormGroup = this.dynamicObjectFormService.createDynamicObjectFormGroup();

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ dynamicObject }) => {
      this.dynamicObject = dynamicObject;
      if (dynamicObject) {
        this.updateForm(dynamicObject);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const dynamicObject = this.dynamicObjectFormService.getDynamicObject(this.editForm);
    if (dynamicObject.id !== null) {
      this.subscribeToSaveResponse(this.dynamicObjectService.update(dynamicObject));
    } else {
      this.subscribeToSaveResponse(this.dynamicObjectService.create(dynamicObject));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDynamicObject>>): void {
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

  protected updateForm(dynamicObject: IDynamicObject): void {
    this.dynamicObject = dynamicObject;
    this.dynamicObjectFormService.resetForm(this.editForm, dynamicObject);

    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      dynamicObject.discrim,
    );
    this.dynamicDataSharedCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataSharedCollection,
      dynamicObject.dynamicData,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(
        map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.dynamicObject?.discrim)),
      )
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));

    this.dynamicDataService
      .query()
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.dynamicObject?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataSharedCollection = dynamicData));
  }
}
