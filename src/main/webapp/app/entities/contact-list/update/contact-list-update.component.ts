import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { ContactListService } from '../service/contact-list.service';
import { IContactList } from '../contact-list.model';
import { ContactListFormGroup, ContactListFormService } from './contact-list-form.service';

@Component({
  selector: 'jhi-contact-list-update',
  templateUrl: './contact-list-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ContactListUpdateComponent implements OnInit {
  isSaving = false;
  contactList: IContactList | null = null;

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  discrimsSharedCollection: IDiscrim[] = [];

  protected contactListService = inject(ContactListService);
  protected contactListFormService = inject(ContactListFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected discrimService = inject(DiscrimService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ContactListFormGroup = this.contactListFormService.createContactListFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ contactList }) => {
      this.contactList = contactList;
      if (contactList) {
        this.updateForm(contactList);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const contactList = this.contactListFormService.getContactList(this.editForm);
    if (contactList.id !== null) {
      this.subscribeToSaveResponse(this.contactListService.update(contactList));
    } else {
      this.subscribeToSaveResponse(this.contactListService.create(contactList));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IContactList>>): void {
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

  protected updateForm(contactList: IContactList): void {
    this.contactList = contactList;
    this.contactListFormService.resetForm(this.editForm, contactList);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      contactList.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      contactList.auditInfo,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      contactList.discrim,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'contactlist-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.contactList?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'contactlist-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.contactList?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(
        map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.contactList?.discrim)),
      )
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));
  }
}
