import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IContactList } from 'app/entities/contact-list/contact-list.model';
import { Designation } from 'app/entities/enumerations/designation.model';

export interface IContact {
  id: number;
  firstName?: string | null;
  lastName?: string | null;
  contactDesignation?: keyof typeof Designation | null;
  email?: string | null;
  phoneNumber?: number | null;
  remarks?: string | null;
  preferredTime?: string | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  contactList?: IContactList | null;
}

export type NewContact = Omit<IContact, 'id'> & { id: null };
