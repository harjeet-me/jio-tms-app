export interface IAddressList {
  id: number;
}

export type NewAddressList = Omit<IAddressList, 'id'> & { id: null };
