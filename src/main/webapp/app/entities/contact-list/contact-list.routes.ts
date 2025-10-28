import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ContactListResolve from './route/contact-list-routing-resolve.service';

const contactListRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/contact-list.component').then(m => m.ContactListComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/contact-list-detail.component').then(m => m.ContactListDetailComponent),
    resolve: {
      contactList: ContactListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/contact-list-update.component').then(m => m.ContactListUpdateComponent),
    resolve: {
      contactList: ContactListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/contact-list-update.component').then(m => m.ContactListUpdateComponent),
    resolve: {
      contactList: ContactListResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default contactListRoute;
