export interface ITripStopList {
  id: number;
}

export type NewTripStopList = Omit<ITripStopList, 'id'> & { id: null };
