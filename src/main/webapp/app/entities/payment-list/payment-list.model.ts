export interface IPaymentList {
  id: number;
}

export type NewPaymentList = Omit<IPaymentList, 'id'> & { id: null };
