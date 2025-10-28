import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import FileSystemResolve from './route/file-system-routing-resolve.service';

const fileSystemRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/file-system.component').then(m => m.FileSystemComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/file-system-detail.component').then(m => m.FileSystemDetailComponent),
    resolve: {
      fileSystem: FileSystemResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/file-system-update.component').then(m => m.FileSystemUpdateComponent),
    resolve: {
      fileSystem: FileSystemResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/file-system-update.component').then(m => m.FileSystemUpdateComponent),
    resolve: {
      fileSystem: FileSystemResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default fileSystemRoute;
