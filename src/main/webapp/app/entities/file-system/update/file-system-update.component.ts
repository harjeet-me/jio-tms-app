import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AlertError } from 'app/shared/alert/alert-error.model';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DynamicDataService } from 'app/entities/dynamic-data/service/dynamic-data.service';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { AuditInfoService } from 'app/entities/audit-info/service/audit-info.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { FileSystemService } from '../service/file-system.service';
import { IFileSystem } from '../file-system.model';
import { FileSystemFormGroup, FileSystemFormService } from './file-system-form.service';

@Component({
  selector: 'jhi-file-system-update',
  templateUrl: './file-system-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class FileSystemUpdateComponent implements OnInit {
  isSaving = false;
  fileSystem: IFileSystem | null = null;

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  discrimsSharedCollection: IDiscrim[] = [];
  fileEnvelopesSharedCollection: IFileEnvelope[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected fileSystemService = inject(FileSystemService);
  protected fileSystemFormService = inject(FileSystemFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected discrimService = inject(DiscrimService);
  protected fileEnvelopeService = inject(FileEnvelopeService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: FileSystemFormGroup = this.fileSystemFormService.createFileSystemFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  compareFileEnvelope = (o1: IFileEnvelope | null, o2: IFileEnvelope | null): boolean =>
    this.fileEnvelopeService.compareFileEnvelope(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ fileSystem }) => {
      this.fileSystem = fileSystem;
      if (fileSystem) {
        this.updateForm(fileSystem);
      }

      this.loadRelationshipsOptions();
    });
  }

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  setFileData(event: Event, field: string, isImage: boolean): void {
    this.dataUtils.loadFileToForm(event, this.editForm, field, isImage).subscribe({
      error: (err: FileLoadError) =>
        this.eventManager.broadcast(new EventWithContent<AlertError>('jiotmsApp.error', { ...err, key: `error.file.${err.key}` })),
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const fileSystem = this.fileSystemFormService.getFileSystem(this.editForm);
    if (fileSystem.id !== null) {
      this.subscribeToSaveResponse(this.fileSystemService.update(fileSystem));
    } else {
      this.subscribeToSaveResponse(this.fileSystemService.create(fileSystem));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IFileSystem>>): void {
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

  protected updateForm(fileSystem: IFileSystem): void {
    this.fileSystem = fileSystem;
    this.fileSystemFormService.resetForm(this.editForm, fileSystem);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      fileSystem.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      fileSystem.auditInfo,
    );
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      fileSystem.discrim,
    );
    this.fileEnvelopesSharedCollection = this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(
      this.fileEnvelopesSharedCollection,
      fileSystem.fileEnvelope,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'filesystem-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.fileSystem?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'filesystem-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.fileSystem?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(
        map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.fileSystem?.discrim)),
      )
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));

    this.fileEnvelopeService
      .query()
      .pipe(map((res: HttpResponse<IFileEnvelope[]>) => res.body ?? []))
      .pipe(
        map((fileEnvelopes: IFileEnvelope[]) =>
          this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(fileEnvelopes, this.fileSystem?.fileEnvelope),
        ),
      )
      .subscribe((fileEnvelopes: IFileEnvelope[]) => (this.fileEnvelopesSharedCollection = fileEnvelopes));
  }
}
