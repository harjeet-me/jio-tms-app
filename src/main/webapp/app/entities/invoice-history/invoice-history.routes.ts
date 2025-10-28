import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import InvoiceHistoryResolve from './route/invoice-history-routing-resolve.service';

const invoiceHistoryRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/invoice-history.component').then(m => m.InvoiceHistoryComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/invoice-history-detail.component').then(m => m.InvoiceHistoryDetailComponent),
    resolve: {
      invoiceHistory: InvoiceHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/invoice-history-update.component').then(m => m.InvoiceHistoryUpdateComponent),
    resolve: {
      invoiceHistory: InvoiceHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/invoice-history-update.component').then(m => m.InvoiceHistoryUpdateComponent),
    resolve: {
      invoiceHistory: InvoiceHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default invoiceHistoryRoute;
