import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ITrip } from 'app/entities/trip/trip.model';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';

export interface IConsignee {
  id: number;
  company?: string | null;
  address?: string | null;
  streetAddress?: string | null;
  city?: string | null;
  stateProvince?: string | null;
  country?: keyof typeof CountryEnum | null;
  postalCode?: string | null;
  email?: string | null;
  phoneNumber?: number | null;
  dot?: string | null;
  mc?: number | null;
  taxId?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  trip?: ITrip | null;
}

export type NewConsignee = Omit<IConsignee, 'id'> & { id: null };
