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
import { ICommodity } from 'app/entities/commodity/commodity.model';
import { CommodityService } from 'app/entities/commodity/service/commodity.service';
import { IConversation } from 'app/entities/conversation/conversation.model';
import { ConversationService } from 'app/entities/conversation/service/conversation.service';
import { IFileEnvelope } from 'app/entities/file-envelope/file-envelope.model';
import { FileEnvelopeService } from 'app/entities/file-envelope/service/file-envelope.service';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { DiscrimService } from 'app/entities/discrim/service/discrim.service';
import { ICarrier } from 'app/entities/carrier/carrier.model';
import { CarrierService } from 'app/entities/carrier/service/carrier.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IEquipment } from 'app/entities/equipment/equipment.model';
import { EquipmentService } from 'app/entities/equipment/service/equipment.service';
import { StatusEnum } from 'app/entities/enumerations/status-enum.model';
import { COVEREDBY } from 'app/entities/enumerations/coveredby.model';
import { LoadType } from 'app/entities/enumerations/load-type.model';
import { SizeEnum } from 'app/entities/enumerations/size-enum.model';
import { TripService } from '../service/trip.service';
import { ITrip } from '../trip.model';
import { TripFormGroup, TripFormService } from './trip-form.service';

@Component({
  selector: 'jhi-trip-update',
  templateUrl: './trip-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class TripUpdateComponent implements OnInit {
  isSaving = false;
  trip: ITrip | null = null;
  statusEnumValues = Object.keys(StatusEnum);
  cOVEREDBYValues = Object.keys(COVEREDBY);
  loadTypeValues = Object.keys(LoadType);
  sizeEnumValues = Object.keys(SizeEnum);

  dynamicDataCollection: IDynamicData[] = [];
  auditInfosCollection: IAuditInfo[] = [];
  commoditiesCollection: ICommodity[] = [];
  conversationsCollection: IConversation[] = [];
  filesCollection: IFileEnvelope[] = [];
  discrimsSharedCollection: IDiscrim[] = [];
  carriersSharedCollection: ICarrier[] = [];
  customersSharedCollection: ICustomer[] = [];
  equipmentSharedCollection: IEquipment[] = [];

  protected tripService = inject(TripService);
  protected tripFormService = inject(TripFormService);
  protected dynamicDataService = inject(DynamicDataService);
  protected auditInfoService = inject(AuditInfoService);
  protected commodityService = inject(CommodityService);
  protected conversationService = inject(ConversationService);
  protected fileEnvelopeService = inject(FileEnvelopeService);
  protected discrimService = inject(DiscrimService);
  protected carrierService = inject(CarrierService);
  protected customerService = inject(CustomerService);
  protected equipmentService = inject(EquipmentService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TripFormGroup = this.tripFormService.createTripFormGroup();

  compareDynamicData = (o1: IDynamicData | null, o2: IDynamicData | null): boolean => this.dynamicDataService.compareDynamicData(o1, o2);

  compareAuditInfo = (o1: IAuditInfo | null, o2: IAuditInfo | null): boolean => this.auditInfoService.compareAuditInfo(o1, o2);

  compareCommodity = (o1: ICommodity | null, o2: ICommodity | null): boolean => this.commodityService.compareCommodity(o1, o2);

  compareConversation = (o1: IConversation | null, o2: IConversation | null): boolean =>
    this.conversationService.compareConversation(o1, o2);

  compareFileEnvelope = (o1: IFileEnvelope | null, o2: IFileEnvelope | null): boolean =>
    this.fileEnvelopeService.compareFileEnvelope(o1, o2);

  compareDiscrim = (o1: IDiscrim | null, o2: IDiscrim | null): boolean => this.discrimService.compareDiscrim(o1, o2);

  compareCarrier = (o1: ICarrier | null, o2: ICarrier | null): boolean => this.carrierService.compareCarrier(o1, o2);

  compareCustomer = (o1: ICustomer | null, o2: ICustomer | null): boolean => this.customerService.compareCustomer(o1, o2);

  compareEquipment = (o1: IEquipment | null, o2: IEquipment | null): boolean => this.equipmentService.compareEquipment(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ trip }) => {
      this.trip = trip;
      if (trip) {
        this.updateForm(trip);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const trip = this.tripFormService.getTrip(this.editForm);
    if (trip.id !== null) {
      this.subscribeToSaveResponse(this.tripService.update(trip));
    } else {
      this.subscribeToSaveResponse(this.tripService.create(trip));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ITrip>>): void {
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

  protected updateForm(trip: ITrip): void {
    this.trip = trip;
    this.tripFormService.resetForm(this.editForm, trip);

    this.dynamicDataCollection = this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(
      this.dynamicDataCollection,
      trip.dynamicData,
    );
    this.auditInfosCollection = this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(
      this.auditInfosCollection,
      trip.auditInfo,
    );
    this.commoditiesCollection = this.commodityService.addCommodityToCollectionIfMissing<ICommodity>(
      this.commoditiesCollection,
      trip.commodity,
    );
    this.conversationsCollection = this.conversationService.addConversationToCollectionIfMissing<IConversation>(
      this.conversationsCollection,
      trip.conversation,
    );
    this.filesCollection = this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(this.filesCollection, trip.files);
    this.discrimsSharedCollection = this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(
      this.discrimsSharedCollection,
      trip.discrim,
    );
    this.carriersSharedCollection = this.carrierService.addCarrierToCollectionIfMissing<ICarrier>(
      this.carriersSharedCollection,
      trip.carrier,
    );
    this.customersSharedCollection = this.customerService.addCustomerToCollectionIfMissing<ICustomer>(
      this.customersSharedCollection,
      trip.customer,
    );
    this.equipmentSharedCollection = this.equipmentService.addEquipmentToCollectionIfMissing<IEquipment>(
      this.equipmentSharedCollection,
      trip.equipment,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dynamicDataService
      .query({ filter: 'trip-is-null' })
      .pipe(map((res: HttpResponse<IDynamicData[]>) => res.body ?? []))
      .pipe(
        map((dynamicData: IDynamicData[]) =>
          this.dynamicDataService.addDynamicDataToCollectionIfMissing<IDynamicData>(dynamicData, this.trip?.dynamicData),
        ),
      )
      .subscribe((dynamicData: IDynamicData[]) => (this.dynamicDataCollection = dynamicData));

    this.auditInfoService
      .query({ filter: 'trip-is-null' })
      .pipe(map((res: HttpResponse<IAuditInfo[]>) => res.body ?? []))
      .pipe(
        map((auditInfos: IAuditInfo[]) =>
          this.auditInfoService.addAuditInfoToCollectionIfMissing<IAuditInfo>(auditInfos, this.trip?.auditInfo),
        ),
      )
      .subscribe((auditInfos: IAuditInfo[]) => (this.auditInfosCollection = auditInfos));

    this.commodityService
      .query({ filter: 'trip-is-null' })
      .pipe(map((res: HttpResponse<ICommodity[]>) => res.body ?? []))
      .pipe(
        map((commodities: ICommodity[]) =>
          this.commodityService.addCommodityToCollectionIfMissing<ICommodity>(commodities, this.trip?.commodity),
        ),
      )
      .subscribe((commodities: ICommodity[]) => (this.commoditiesCollection = commodities));

    this.conversationService
      .query({ filter: 'trip-is-null' })
      .pipe(map((res: HttpResponse<IConversation[]>) => res.body ?? []))
      .pipe(
        map((conversations: IConversation[]) =>
          this.conversationService.addConversationToCollectionIfMissing<IConversation>(conversations, this.trip?.conversation),
        ),
      )
      .subscribe((conversations: IConversation[]) => (this.conversationsCollection = conversations));

    this.fileEnvelopeService
      .query({ filter: 'trip-is-null' })
      .pipe(map((res: HttpResponse<IFileEnvelope[]>) => res.body ?? []))
      .pipe(
        map((fileEnvelopes: IFileEnvelope[]) =>
          this.fileEnvelopeService.addFileEnvelopeToCollectionIfMissing<IFileEnvelope>(fileEnvelopes, this.trip?.files),
        ),
      )
      .subscribe((fileEnvelopes: IFileEnvelope[]) => (this.filesCollection = fileEnvelopes));

    this.discrimService
      .query()
      .pipe(map((res: HttpResponse<IDiscrim[]>) => res.body ?? []))
      .pipe(map((discrims: IDiscrim[]) => this.discrimService.addDiscrimToCollectionIfMissing<IDiscrim>(discrims, this.trip?.discrim)))
      .subscribe((discrims: IDiscrim[]) => (this.discrimsSharedCollection = discrims));

    this.carrierService
      .query()
      .pipe(map((res: HttpResponse<ICarrier[]>) => res.body ?? []))
      .pipe(map((carriers: ICarrier[]) => this.carrierService.addCarrierToCollectionIfMissing<ICarrier>(carriers, this.trip?.carrier)))
      .subscribe((carriers: ICarrier[]) => (this.carriersSharedCollection = carriers));

    this.customerService
      .query()
      .pipe(map((res: HttpResponse<ICustomer[]>) => res.body ?? []))
      .pipe(
        map((customers: ICustomer[]) => this.customerService.addCustomerToCollectionIfMissing<ICustomer>(customers, this.trip?.customer)),
      )
      .subscribe((customers: ICustomer[]) => (this.customersSharedCollection = customers));

    this.equipmentService
      .query()
      .pipe(map((res: HttpResponse<IEquipment[]>) => res.body ?? []))
      .pipe(
        map((equipment: IEquipment[]) =>
          this.equipmentService.addEquipmentToCollectionIfMissing<IEquipment>(equipment, this.trip?.equipment),
        ),
      )
      .subscribe((equipment: IEquipment[]) => (this.equipmentSharedCollection = equipment));
  }
}
