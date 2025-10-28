import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import TripStopResolve from './route/trip-stop-routing-resolve.service';

const tripStopRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/trip-stop.component').then(m => m.TripStopComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/trip-stop-detail.component').then(m => m.TripStopDetailComponent),
    resolve: {
      tripStop: TripStopResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/trip-stop-update.component').then(m => m.TripStopUpdateComponent),
    resolve: {
      tripStop: TripStopResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/trip-stop-update.component').then(m => m.TripStopUpdateComponent),
    resolve: {
      tripStop: TripStopResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default tripStopRoute;
