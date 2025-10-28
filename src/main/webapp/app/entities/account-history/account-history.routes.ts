import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AccountHistoryResolve from './route/account-history-routing-resolve.service';

const accountHistoryRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/account-history.component').then(m => m.AccountHistoryComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/account-history-detail.component').then(m => m.AccountHistoryDetailComponent),
    resolve: {
      accountHistory: AccountHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/account-history-update.component').then(m => m.AccountHistoryUpdateComponent),
    resolve: {
      accountHistory: AccountHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/account-history-update.component').then(m => m.AccountHistoryUpdateComponent),
    resolve: {
      accountHistory: AccountHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default accountHistoryRoute;
