import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { CountryEnum } from 'app/entities/enumerations/country-enum.model';
import { ToggleStatus } from 'app/entities/enumerations/toggle-status.model';
import { CURRENCY } from 'app/entities/enumerations/currency.model';

export interface ICompanyProfile {
  id: number;
  active?: boolean | null;
  company?: string | null;
  address?: string | null;
  streetAddress?: string | null;
  city?: string | null;
  stateProvince?: string | null;
  country?: keyof typeof CountryEnum | null;
  postalCode?: string | null;
  email?: string | null;
  website?: string | null;
  phoneNumber?: number | null;
  dot?: string | null;
  mc?: number | null;
  companyLogo?: string | null;
  companyLogoContentType?: string | null;
  profileStatus?: keyof typeof ToggleStatus | null;
  preffredCurrency?: keyof typeof CURRENCY | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
}

export type NewCompanyProfile = Omit<ICompanyProfile, 'id'> & { id: null };
