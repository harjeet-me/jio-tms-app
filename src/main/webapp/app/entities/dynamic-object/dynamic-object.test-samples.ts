import { IDynamicObject, NewDynamicObject } from './dynamic-object.model';

export const sampleWithRequiredData: IDynamicObject = {
  id: 20083,
};

export const sampleWithPartialData: IDynamicObject = {
  id: 1737,
  dataKey: 'ouch negative',
};

export const sampleWithFullData: IDynamicObject = {
  id: 19148,
  dataKey: 'brr infinite',
  dataValue: 'depart yum',
  valueDataType: 'DFloat',
};

export const sampleWithNewData: NewDynamicObject = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
