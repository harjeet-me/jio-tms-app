import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import DynamicObjectResolve from './route/dynamic-object-routing-resolve.service';

const dynamicObjectRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/dynamic-object.component').then(m => m.DynamicObjectComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/dynamic-object-detail.component').then(m => m.DynamicObjectDetailComponent),
    resolve: {
      dynamicObject: DynamicObjectResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/dynamic-object-update.component').then(m => m.DynamicObjectUpdateComponent),
    resolve: {
      dynamicObject: DynamicObjectResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/dynamic-object-update.component').then(m => m.DynamicObjectUpdateComponent),
    resolve: {
      dynamicObject: DynamicObjectResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default dynamicObjectRoute;
