import dayjs from 'dayjs/esm';

import { ITripStop, NewTripStop } from './trip-stop.model';

export const sampleWithRequiredData: ITripStop = {
  id: 27558,
};

export const sampleWithPartialData: ITripStop = {
  id: 28710,
  equipmentNo: 'for',
};

export const sampleWithFullData: ITripStop = {
  id: 24504,
  equipmentNo: 'distinction why bah',
  tripType: 'PICKUP',
  pickupDate: dayjs('2025-10-28'),
  dropDate: dayjs('2025-10-28'),
  driverInstruction: 'onto toward bungalow',
  driverCharge: 3813.36,
};

export const sampleWithNewData: NewTripStop = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
