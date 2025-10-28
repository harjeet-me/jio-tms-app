import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import CarrierResolve from './route/carrier-routing-resolve.service';

const carrierRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/carrier.component').then(m => m.CarrierComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/carrier-detail.component').then(m => m.CarrierDetailComponent),
    resolve: {
      carrier: CarrierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/carrier-update.component').then(m => m.CarrierUpdateComponent),
    resolve: {
      carrier: CarrierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/carrier-update.component').then(m => m.CarrierUpdateComponent),
    resolve: {
      carrier: CarrierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default carrierRoute;
