import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import CommodityResolve from './route/commodity-routing-resolve.service';

const commodityRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/commodity.component').then(m => m.CommodityComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/commodity-detail.component').then(m => m.CommodityDetailComponent),
    resolve: {
      commodity: CommodityResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/commodity-update.component').then(m => m.CommodityUpdateComponent),
    resolve: {
      commodity: CommodityResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/commodity-update.component').then(m => m.CommodityUpdateComponent),
    resolve: {
      commodity: CommodityResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default commodityRoute;
