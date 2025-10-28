import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import TripStopListResolve from './route/trip-stop-list-routing-resolve.service';

const tripStopListRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/trip-stop-list.component').then(m => m.TripStopListComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/trip-stop-list-detail.component').then(m => m.TripStopListDetailComponent),
    resolve: {
      tripStopList: TripStopListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/trip-stop-list-update.component').then(m => m.TripStopListUpdateComponent),
    resolve: {
      tripStopList: TripStopListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default tripStopListRoute;
