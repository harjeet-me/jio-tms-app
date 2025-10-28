import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ITrip } from 'app/entities/trip/trip.model';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';
import { SelectStatus } from 'app/entities/enumerations/select-status.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';

export interface IShipper {
  id: number;
  company?: string | null;
  address?: string | null;
  streetAddress?: string | null;
  city?: string | null;
  stateProvince?: string | null;
  country?: keyof typeof CountryEnum | null;
  postalCode?: string | null;
  email?: string | null;
  phone?: number | null;
  dot?: string | null;
  mc?: number | null;
  taxId?: string | null;
  shippingNotes?: string | null;
  appointment?: keyof typeof SelectStatus | null;
  status?: keyof typeof ToggleStatus | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  trip?: ITrip | null;
}

export type NewShipper = Omit<IShipper, 'id'> & { id: null };
