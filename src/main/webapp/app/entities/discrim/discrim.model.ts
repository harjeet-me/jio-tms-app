export interface IDiscrim {
  id: number;
  name?: string | null;
}

export type NewDiscrim = Omit<IDiscrim, 'id'> & { id: null };
