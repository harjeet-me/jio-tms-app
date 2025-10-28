import { IDynamicData, NewDynamicData } from './dynamic-data.model';

export const sampleWithRequiredData: IDynamicData = {
  id: 24900,
};

export const sampleWithPartialData: IDynamicData = {
  id: 10294,
  desc: 'openly',
};

export const sampleWithFullData: IDynamicData = {
  id: 24153,
  desc: 'since',
};

export const sampleWithNewData: NewDynamicData = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
