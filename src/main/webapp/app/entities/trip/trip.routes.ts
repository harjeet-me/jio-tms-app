import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import TripResolve from './route/trip-routing-resolve.service';

const tripRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/trip.component').then(m => m.TripComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/trip-detail.component').then(m => m.TripDetailComponent),
    resolve: {
      trip: TripResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/trip-update.component').then(m => m.TripUpdateComponent),
    resolve: {
      trip: TripResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/trip-update.component').then(m => m.TripUpdateComponent),
    resolve: {
      trip: TripResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default tripRoute;
