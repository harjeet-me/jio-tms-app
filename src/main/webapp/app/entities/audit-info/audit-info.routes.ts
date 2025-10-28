import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AuditInfoResolve from './route/audit-info-routing-resolve.service';

const auditInfoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/audit-info.component').then(m => m.AuditInfoComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/audit-info-detail.component').then(m => m.AuditInfoDetailComponent),
    resolve: {
      auditInfo: AuditInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/audit-info-update.component').then(m => m.AuditInfoUpdateComponent),
    resolve: {
      auditInfo: AuditInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/audit-info-update.component').then(m => m.AuditInfoUpdateComponent),
    resolve: {
      auditInfo: AuditInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default auditInfoRoute;
