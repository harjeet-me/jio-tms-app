import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ProductItemResolve from './route/product-item-routing-resolve.service';

const productItemRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/product-item.component').then(m => m.ProductItemComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/product-item-detail.component').then(m => m.ProductItemDetailComponent),
    resolve: {
      productItem: ProductItemResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/product-item-update.component').then(m => m.ProductItemUpdateComponent),
    resolve: {
      productItem: ProductItemResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/product-item-update.component').then(m => m.ProductItemUpdateComponent),
    resolve: {
      productItem: ProductItemResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default productItemRoute;
