import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ConsigneeResolve from './route/consignee-routing-resolve.service';

const consigneeRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/consignee.component').then(m => m.ConsigneeComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/consignee-detail.component').then(m => m.ConsigneeDetailComponent),
    resolve: {
      consignee: ConsigneeResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/consignee-update.component').then(m => m.ConsigneeUpdateComponent),
    resolve: {
      consignee: ConsigneeResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/consignee-update.component').then(m => m.ConsigneeUpdateComponent),
    resolve: {
      consignee: ConsigneeResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default consigneeRoute;
