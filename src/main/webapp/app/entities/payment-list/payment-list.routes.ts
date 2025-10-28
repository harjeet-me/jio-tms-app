import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import PaymentListResolve from './route/payment-list-routing-resolve.service';

const paymentListRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/payment-list.component').then(m => m.PaymentListComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/payment-list-detail.component').then(m => m.PaymentListDetailComponent),
    resolve: {
      paymentList: PaymentListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/payment-list-update.component').then(m => m.PaymentListUpdateComponent),
    resolve: {
      paymentList: PaymentListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default paymentListRoute;
