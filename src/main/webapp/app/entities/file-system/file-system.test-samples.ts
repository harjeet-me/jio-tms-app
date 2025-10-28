import { IFileSystem, NewFileSystem } from './file-system.model';

export const sampleWithRequiredData: IFileSystem = {
  id: 21550,
};

export const sampleWithPartialData: IFileSystem = {
  id: 15924,
  name: 'absent snoop even',
  ext: true,
  extDirctory: 'section absent',
  url: 'https://orderly-warming.name',
};

export const sampleWithFullData: IFileSystem = {
  id: 20038,
  name: 'out',
  data: '../fake-data/blob/hipster.png',
  dataContentType: 'unknown',
  ext: true,
  extDirctory: 'hm including sunder',
  url: 'https://upset-brief.net',
};

export const sampleWithNewData: NewFileSystem = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
