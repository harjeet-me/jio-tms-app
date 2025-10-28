import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ShipperResolve from './route/shipper-routing-resolve.service';

const shipperRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/shipper.component').then(m => m.ShipperComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/shipper-detail.component').then(m => m.ShipperDetailComponent),
    resolve: {
      shipper: ShipperResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/shipper-update.component').then(m => m.ShipperUpdateComponent),
    resolve: {
      shipper: ShipperResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/shipper-update.component').then(m => m.ShipperUpdateComponent),
    resolve: {
      shipper: ShipperResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default shipperRoute;
