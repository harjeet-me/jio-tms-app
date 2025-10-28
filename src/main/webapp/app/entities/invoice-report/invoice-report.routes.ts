import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import InvoiceReportResolve from './route/invoice-report-routing-resolve.service';

const invoiceReportRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/invoice-report.component').then(m => m.InvoiceReportComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/invoice-report-detail.component').then(m => m.InvoiceReportDetailComponent),
    resolve: {
      invoiceReport: InvoiceReportResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/invoice-report-update.component').then(m => m.InvoiceReportUpdateComponent),
    resolve: {
      invoiceReport: InvoiceReportResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/invoice-report-update.component').then(m => m.InvoiceReportUpdateComponent),
    resolve: {
      invoiceReport: InvoiceReportResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default invoiceReportRoute;
