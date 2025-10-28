import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IAuditInfo } from '../audit-info.model';
import { AuditInfoService } from '../service/audit-info.service';
import { AuditInfoFormGroup, AuditInfoFormService } from './audit-info-form.service';

@Component({
  selector: 'jhi-audit-info-update',
  templateUrl: './audit-info-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AuditInfoUpdateComponent implements OnInit {
  isSaving = false;
  auditInfo: IAuditInfo | null = null;

  protected auditInfoService = inject(AuditInfoService);
  protected auditInfoFormService = inject(AuditInfoFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AuditInfoFormGroup = this.auditInfoFormService.createAuditInfoFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ auditInfo }) => {
      this.auditInfo = auditInfo;
      if (auditInfo) {
        this.updateForm(auditInfo);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const auditInfo = this.auditInfoFormService.getAuditInfo(this.editForm);
    if (auditInfo.id !== null) {
      this.subscribeToSaveResponse(this.auditInfoService.update(auditInfo));
    } else {
      this.subscribeToSaveResponse(this.auditInfoService.create(auditInfo));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAuditInfo>>): void {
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

  protected updateForm(auditInfo: IAuditInfo): void {
    this.auditInfo = auditInfo;
    this.auditInfoFormService.resetForm(this.editForm, auditInfo);
  }
}
