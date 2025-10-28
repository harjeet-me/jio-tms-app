import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IEquipment, NewEquipment } from '../equipment.model';

export type PartialUpdateEquipment = Partial<IEquipment> & Pick<IEquipment, 'id'>;

type RestOf<T extends IEquipment | NewEquipment> = Omit<T, 'licensePlateExp' | 'inspectionStickerExp'> & {
  licensePlateExp?: string | null;
  inspectionStickerExp?: string | null;
};

export type RestEquipment = RestOf<IEquipment>;

export type NewRestEquipment = RestOf<NewEquipment>;

export type PartialUpdateRestEquipment = RestOf<PartialUpdateEquipment>;

export type EntityResponseType = HttpResponse<IEquipment>;
export type EntityArrayResponseType = HttpResponse<IEquipment[]>;

@Injectable({ providedIn: 'root' })
export class EquipmentService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/equipment');

  create(equipment: NewEquipment): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(equipment);
    return this.http
      .post<RestEquipment>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(equipment: IEquipment): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(equipment);
    return this.http
      .put<RestEquipment>(`${this.resourceUrl}/${this.getEquipmentIdentifier(equipment)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(equipment: PartialUpdateEquipment): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(equipment);
    return this.http
      .patch<RestEquipment>(`${this.resourceUrl}/${this.getEquipmentIdentifier(equipment)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestEquipment>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestEquipment[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getEquipmentIdentifier(equipment: Pick<IEquipment, 'id'>): number {
    return equipment.id;
  }

  compareEquipment(o1: Pick<IEquipment, 'id'> | null, o2: Pick<IEquipment, 'id'> | null): boolean {
    return o1 && o2 ? this.getEquipmentIdentifier(o1) === this.getEquipmentIdentifier(o2) : o1 === o2;
  }

  addEquipmentToCollectionIfMissing<Type extends Pick<IEquipment, 'id'>>(
    equipmentCollection: Type[],
    ...equipmentToCheck: (Type | null | undefined)[]
  ): Type[] {
    const equipment: Type[] = equipmentToCheck.filter(isPresent);
    if (equipment.length > 0) {
      const equipmentCollectionIdentifiers = equipmentCollection.map(equipmentItem => this.getEquipmentIdentifier(equipmentItem));
      const equipmentToAdd = equipment.filter(equipmentItem => {
        const equipmentIdentifier = this.getEquipmentIdentifier(equipmentItem);
        if (equipmentCollectionIdentifiers.includes(equipmentIdentifier)) {
          return false;
        }
        equipmentCollectionIdentifiers.push(equipmentIdentifier);
        return true;
      });
      return [...equipmentToAdd, ...equipmentCollection];
    }
    return equipmentCollection;
  }

  protected convertDateFromClient<T extends IEquipment | NewEquipment | PartialUpdateEquipment>(equipment: T): RestOf<T> {
    return {
      ...equipment,
      licensePlateExp: equipment.licensePlateExp?.format(DATE_FORMAT) ?? null,
      inspectionStickerExp: equipment.inspectionStickerExp?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restEquipment: RestEquipment): IEquipment {
    return {
      ...restEquipment,
      licensePlateExp: restEquipment.licensePlateExp ? dayjs(restEquipment.licensePlateExp) : undefined,
      inspectionStickerExp: restEquipment.inspectionStickerExp ? dayjs(restEquipment.inspectionStickerExp) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestEquipment>): HttpResponse<IEquipment> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestEquipment[]>): HttpResponse<IEquipment[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
