import { IDiscrim } from 'app/entities/discrim/discrim.model';
import { IDynamicData } from 'app/entities/dynamic-data/dynamic-data.model';
import { DataType } from 'app/entities/enumerations/data-type.model';

export interface IDynamicObject {
  id: number;
  dataKey?: string | null;
  dataValue?: string | null;
  valueDataType?: keyof typeof DataType | null;
  discrim?: IDiscrim | null;
  dynamicData?: IDynamicData | null;
}

export type NewDynamicObject = Omit<IDynamicObject, 'id'> & { id: null };
