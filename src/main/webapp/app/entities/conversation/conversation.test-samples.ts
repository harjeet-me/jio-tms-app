import { IConversation, NewConversation } from './conversation.model';

export const sampleWithRequiredData: IConversation = {
  id: 7736,
};

export const sampleWithPartialData: IConversation = {
  id: 26992,
};

export const sampleWithFullData: IConversation = {
  id: 18032,
  type: 'EMAIL',
};

export const sampleWithNewData: NewConversation = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
