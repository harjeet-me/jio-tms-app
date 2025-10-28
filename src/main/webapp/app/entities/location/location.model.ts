import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IAddressList } from 'app/entities/address-list/address-list.model';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';

export interface ILocation {
  id: number;
  company?: string | null;
  address?: string | null;
  streetAddress?: string | null;
  city?: string | null;
  stateProvince?: string | null;
  country?: keyof typeof CountryEnum | null;
  postalCode?: string | null;
  latitude?: number | null;
  longitude?: number | null;
  addressType?: string | null;
  validFor?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  addressList?: IAddressList | null;
}

export type NewLocation = Omit<ILocation, 'id'> & { id: null };
