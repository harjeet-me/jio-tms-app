import dayjs from 'dayjs/esm';

import { IEquipment, NewEquipment } from './equipment.model';

export const sampleWithRequiredData: IEquipment = {
  id: 22961,
};

export const sampleWithPartialData: IEquipment = {
  id: 22405,
  type: 'CONTAINER',
  ownershiptype: 'dental',
  status: 'ACTIVE',
  vin: 'energetically intrepid',
  description: 'drat despite arbitrate',
  licensePlateExp: dayjs('2025-10-28'),
  inspectionStickerExp: dayjs('2025-10-28'),
};

export const sampleWithFullData: IEquipment = {
  id: 25969,
  enumber: 'trick',
  type: 'CHASIS',
  ownershiptype: 'yieldingly onto pessimistic',
  status: 'INACTIVE',
  vin: 'uh-huh regularly er',
  make: 'while ferret',
  model: 'rural before',
  description: 'wherever same',
  year: 'so',
  yearPurchased: 'psst',
  licensePlateNumber: 'fabricate ouch like',
  licensePlateExp: dayjs('2025-10-28'),
  inspectionStickerExp: dayjs('2025-10-28'),
};

export const sampleWithNewData: NewEquipment = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
