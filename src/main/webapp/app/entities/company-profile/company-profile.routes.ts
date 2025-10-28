import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import CompanyProfileResolve from './route/company-profile-routing-resolve.service';

const companyProfileRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/company-profile.component').then(m => m.CompanyProfileComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/company-profile-detail.component').then(m => m.CompanyProfileDetailComponent),
    resolve: {
      companyProfile: CompanyProfileResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/company-profile-update.component').then(m => m.CompanyProfileUpdateComponent),
    resolve: {
      companyProfile: CompanyProfileResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/company-profile-update.component').then(m => m.CompanyProfileUpdateComponent),
    resolve: {
      companyProfile: CompanyProfileResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default companyProfileRoute;
