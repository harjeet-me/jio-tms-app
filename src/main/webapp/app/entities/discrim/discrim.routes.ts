import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import DiscrimResolve from './route/discrim-routing-resolve.service';

const discrimRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/discrim.component').then(m => m.DiscrimComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/discrim-detail.component').then(m => m.DiscrimDetailComponent),
    resolve: {
      discrim: DiscrimResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/discrim-update.component').then(m => m.DiscrimUpdateComponent),
    resolve: {
      discrim: DiscrimResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/discrim-update.component').then(m => m.DiscrimUpdateComponent),
    resolve: {
      discrim: DiscrimResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default discrimRoute;
