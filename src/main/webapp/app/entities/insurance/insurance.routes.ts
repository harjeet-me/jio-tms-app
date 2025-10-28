import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import InsuranceResolve from './route/insurance-routing-resolve.service';

const insuranceRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/insurance.component').then(m => m.InsuranceComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/insurance-detail.component').then(m => m.InsuranceDetailComponent),
    resolve: {
      insurance: InsuranceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/insurance-update.component').then(m => m.InsuranceUpdateComponent),
    resolve: {
      insurance: InsuranceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/insurance-update.component').then(m => m.InsuranceUpdateComponent),
    resolve: {
      insurance: InsuranceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default insuranceRoute;
