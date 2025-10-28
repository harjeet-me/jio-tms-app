import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AccountingProfileResolve from './route/accounting-profile-routing-resolve.service';

const accountingProfileRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/accounting-profile.component').then(m => m.AccountingProfileComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/accounting-profile-detail.component').then(m => m.AccountingProfileDetailComponent),
    resolve: {
      accountingProfile: AccountingProfileResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/accounting-profile-update.component').then(m => m.AccountingProfileUpdateComponent),
    resolve: {
      accountingProfile: AccountingProfileResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/accounting-profile-update.component').then(m => m.AccountingProfileUpdateComponent),
    resolve: {
      accountingProfile: AccountingProfileResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default accountingProfileRoute;
