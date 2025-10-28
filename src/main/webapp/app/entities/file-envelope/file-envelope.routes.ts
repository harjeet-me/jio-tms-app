import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import FileEnvelopeResolve from './route/file-envelope-routing-resolve.service';

const fileEnvelopeRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/file-envelope.component').then(m => m.FileEnvelopeComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/file-envelope-detail.component').then(m => m.FileEnvelopeDetailComponent),
    resolve: {
      fileEnvelope: FileEnvelopeResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/file-envelope-update.component').then(m => m.FileEnvelopeUpdateComponent),
    resolve: {
      fileEnvelope: FileEnvelopeResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/file-envelope-update.component').then(m => m.FileEnvelopeUpdateComponent),
    resolve: {
      fileEnvelope: FileEnvelopeResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default fileEnvelopeRoute;
