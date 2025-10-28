import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IAccountHistory } from '../account-history.model';
import { AccountHistoryService } from '../service/account-history.service';
import { AccountHistoryFormGroup, AccountHistoryFormService } from './account-history-form.service';

@Component({
  selector: 'jhi-account-history-update',
  templateUrl: './account-history-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AccountHistoryUpdateComponent implements OnInit {
  isSaving = false;
  accountHistory: IAccountHistory | null = null;

  protected accountHistoryService = inject(AccountHistoryService);
  protected accountHistoryFormService = inject(AccountHistoryFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AccountHistoryFormGroup = this.accountHistoryFormService.createAccountHistoryFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ accountHistory }) => {
      this.accountHistory = accountHistory;
      if (accountHistory) {
        this.updateForm(accountHistory);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const accountHistory = this.accountHistoryFormService.getAccountHistory(this.editForm);
    if (accountHistory.id !== null) {
      this.subscribeToSaveResponse(this.accountHistoryService.update(accountHistory));
    } else {
      this.subscribeToSaveResponse(this.accountHistoryService.create(accountHistory));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAccountHistory>>): void {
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

  protected updateForm(accountHistory: IAccountHistory): void {
    this.accountHistory = accountHistory;
    this.accountHistoryFormService.resetForm(this.editForm, accountHistory);
  }
}
