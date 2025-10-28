export interface IAccountHistory {
  id: number;
  enityName?: string | null;
  entityLink?: string | null;
  action?: string | null;
}

export type NewAccountHistory = Omit<IAccountHistory, 'id'> & { id: null };
