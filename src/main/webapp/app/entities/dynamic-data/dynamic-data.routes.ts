import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import DynamicDataResolve from './route/dynamic-data-routing-resolve.service';

const dynamicDataRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/dynamic-data.component').then(m => m.DynamicDataComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/dynamic-data-detail.component').then(m => m.DynamicDataDetailComponent),
    resolve: {
      dynamicData: DynamicDataResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/dynamic-data-update.component').then(m => m.DynamicDataUpdateComponent),
    resolve: {
      dynamicData: DynamicDataResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/dynamic-data-update.component').then(m => m.DynamicDataUpdateComponent),
    resolve: {
      dynamicData: DynamicDataResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default dynamicDataRoute;
