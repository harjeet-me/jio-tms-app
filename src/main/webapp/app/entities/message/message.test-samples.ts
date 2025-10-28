import { IMessage, NewMessage } from './message.model';

export const sampleWithRequiredData: IMessage = {
  id: 10168,
};

export const sampleWithPartialData: IMessage = {
  id: 8831,
  to: 'phooey vainly',
  subject: 'although with',
};

export const sampleWithFullData: IMessage = {
  id: 2775,
  to: 'exalt besmirch scent',
  from: 'chatter label hexagon',
  subject: 'minus midst to',
  inbound: false,
  body: 'until whoa',
};

export const sampleWithNewData: NewMessage = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
