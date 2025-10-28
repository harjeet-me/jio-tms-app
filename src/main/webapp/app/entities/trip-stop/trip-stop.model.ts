import dayjs from 'dayjs/esm';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { IAuditInfo } from 'app/entities/audit-info/audit-info.model';
import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { ITrip } from 'app/entities/trip/trip.model';
import { IDriver } from 'app/entities/driver/driver.model';
import { ILocation } from 'app/entities/location/location.model';
import { TripType } from 'app/entities/enumerations/trip-type.model';

export interface ITripStop {
  id: number;
  equipmentNo?: string | null;
  tripType?: keyof typeof TripType | null;
  pickupDate?: dayjs.Dayjs | null;
  dropDate?: dayjs.Dayjs | null;
  driverInstruction?: string | null;
  driverCharge?: number | null;
  dynamicData?: IDynamicData | null;
  auditInfo?: IAuditInfo | null;
  discrim?: IDiscrim | null;
  trip?: ITrip | null;
  driver?: IDriver | null;
  pickupLocation?: ILocation | null;
  dropLocation?: ILocation | null;
}

export type NewTripStop = Omit<ITripStop, 'id'> & { id: null };
