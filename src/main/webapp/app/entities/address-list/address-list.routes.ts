import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AddressListResolve from './route/address-list-routing-resolve.service';

const addressListRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/address-list.component').then(m => m.AddressListComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/address-list-detail.component').then(m => m.AddressListDetailComponent),
    resolve: {
      addressList: AddressListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/address-list-update.component').then(m => m.AddressListUpdateComponent),
    resolve: {
      addressList: AddressListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default addressListRoute;
