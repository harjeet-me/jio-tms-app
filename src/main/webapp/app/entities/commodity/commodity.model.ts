export interface ICommodity {
  id: number;
  weight?: number | null;
  loadValue?: number | null;
}

export type NewCommodity = Omit<ICommodity, 'id'> & { id: null };
