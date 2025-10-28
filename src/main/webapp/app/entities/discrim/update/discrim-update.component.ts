import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDiscrim } from '../discrim.model';
import { DiscrimService } from '../service/discrim.service';
import { DiscrimFormGroup, DiscrimFormService } from './discrim-form.service';

@Component({
  selector: 'jhi-discrim-update',
  templateUrl: './discrim-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DiscrimUpdateComponent implements OnInit {
  isSaving = false;
  discrim: IDiscrim | null = null;

  protected discrimService = inject(DiscrimService);
  protected discrimFormService = inject(DiscrimFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DiscrimFormGroup = this.discrimFormService.createDiscrimFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ discrim }) => {
      this.discrim = discrim;
      if (discrim) {
        this.updateForm(discrim);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const discrim = this.discrimFormService.getDiscrim(this.editForm);
    if (discrim.id !== null) {
      this.subscribeToSaveResponse(this.discrimService.update(discrim));
    } else {
      this.subscribeToSaveResponse(this.discrimService.create(discrim));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDiscrim>>): void {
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

  protected updateForm(discrim: IDiscrim): void {
    this.discrim = discrim;
    this.discrimFormService.resetForm(this.editForm, discrim);
  }
}
