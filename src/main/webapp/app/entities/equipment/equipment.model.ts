import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IInsurance } from 'app/entities/insurance/insurance.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { EquipmentEnum } from 'app/entities/enumerations/equipment-enum.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';

export interface IEquipment {
  id: number;
  enumber?: string | null;
  type?: keyof typeof EquipmentEnum | null;
  ownershiptype?: string | null;
  status?: keyof typeof ToggleStatus | null;
  vin?: string | null;
  make?: string | null;
  model?: string | null;
  description?: string | null;
  year?: string | null;
  yearPurchased?: string | null;
  licensePlateNumber?: string | null;
  licensePlateExp?: dayjs.Dayjs | null;
  inspectionStickerExp?: dayjs.Dayjs | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  insurance?: IInsurance | null;
  discrim?: IDiscrim | null;
}

export type NewEquipment = Omit<IEquipment, 'id'> & { id: null };
