import { IFileEnvelope, NewFileEnvelope } from './file-envelope.model';

export const sampleWithRequiredData: IFileEnvelope = {
  id: 26554,
};

export const sampleWithPartialData: IFileEnvelope = {
  id: 1762,
  name: 'westernize instead atop',
  desc: 'mmm spear',
};

export const sampleWithFullData: IFileEnvelope = {
  id: 23618,
  name: 'gee bad bah',
  desc: 'perfectly duster pfft',
};

export const sampleWithNewData: NewFileEnvelope = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
