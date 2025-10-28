import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'jiotmsApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'file-envelope',
    data: { pageTitle: 'jiotmsApp.fileEnvelope.home.title' },
    loadChildren: () => import('./file-envelope/file-envelope.routes'),
  },
  {
    path: 'file-system',
    data: { pageTitle: 'jiotmsApp.fileSystem.home.title' },
    loadChildren: () => import('./file-system/file-system.routes'),
  },
  {
    path: 'email',
    data: { pageTitle: 'jiotmsApp.email.home.title' },
    loadChildren: () => import('./email/email.routes'),
  },
  {
    path: 'conversation',
    data: { pageTitle: 'jiotmsApp.conversation.home.title' },
    loadChildren: () => import('./conversation/conversation.routes'),
  },
  {
    path: 'message',
    data: { pageTitle: 'jiotmsApp.message.home.title' },
    loadChildren: () => import('./message/message.routes'),
  },
  {
    path: 'dynamic-data',
    data: { pageTitle: 'jiotmsApp.dynamicData.home.title' },
    loadChildren: () => import('./dynamic-data/dynamic-data.routes'),
  },
  {
    path: 'dynamic-object',
    data: { pageTitle: 'jiotmsApp.dynamicObject.home.title' },
    loadChildren: () => import('./dynamic-object/dynamic-object.routes'),
  },
  {
    path: 'audit-info',
    data: { pageTitle: 'jiotmsApp.auditInfo.home.title' },
    loadChildren: () => import('./audit-info/audit-info.routes'),
  },
  {
    path: 'discrim',
    data: { pageTitle: 'jiotmsApp.discrim.home.title' },
    loadChildren: () => import('./discrim/discrim.routes'),
  },
  {
    path: 'address-list',
    data: { pageTitle: 'jiotmsApp.addressList.home.title' },
    loadChildren: () => import('./address-list/address-list.routes'),
  },
  {
    path: 'company-profile',
    data: { pageTitle: 'jiotmsApp.companyProfile.home.title' },
    loadChildren: () => import('./company-profile/company-profile.routes'),
  },
  {
    path: 'customer',
    data: { pageTitle: 'jiotmsApp.customer.home.title' },
    loadChildren: () => import('./customer/customer.routes'),
  },
  {
    path: 'commodity',
    data: { pageTitle: 'jiotmsApp.commodity.home.title' },
    loadChildren: () => import('./commodity/commodity.routes'),
  },
  {
    path: 'trip',
    data: { pageTitle: 'jiotmsApp.trip.home.title' },
    loadChildren: () => import('./trip/trip.routes'),
  },
  {
    path: 'invoice',
    data: { pageTitle: 'jiotmsApp.invoice.home.title' },
    loadChildren: () => import('./invoice/invoice.routes'),
  },
  {
    path: 'payment-list',
    data: { pageTitle: 'jiotmsApp.paymentList.home.title' },
    loadChildren: () => import('./payment-list/payment-list.routes'),
  },
  {
    path: 'payment',
    data: { pageTitle: 'jiotmsApp.payment.home.title' },
    loadChildren: () => import('./payment/payment.routes'),
  },
  {
    path: 'invoice-report',
    data: { pageTitle: 'jiotmsApp.invoiceReport.home.title' },
    loadChildren: () => import('./invoice-report/invoice-report.routes'),
  },
  {
    path: 'invoice-item',
    data: { pageTitle: 'jiotmsApp.invoiceItem.home.title' },
    loadChildren: () => import('./invoice-item/invoice-item.routes'),
  },
  {
    path: 'product-item',
    data: { pageTitle: 'jiotmsApp.productItem.home.title' },
    loadChildren: () => import('./product-item/product-item.routes'),
  },
  {
    path: 'accounting-profile',
    data: { pageTitle: 'jiotmsApp.accountingProfile.home.title' },
    loadChildren: () => import('./accounting-profile/accounting-profile.routes'),
  },
  {
    path: 'transaction',
    data: { pageTitle: 'jiotmsApp.transaction.home.title' },
    loadChildren: () => import('./transaction/transaction.routes'),
  },
  {
    path: 'trip-stop-list',
    data: { pageTitle: 'jiotmsApp.tripStopList.home.title' },
    loadChildren: () => import('./trip-stop-list/trip-stop-list.routes'),
  },
  {
    path: 'trip-stop',
    data: { pageTitle: 'jiotmsApp.tripStop.home.title' },
    loadChildren: () => import('./trip-stop/trip-stop.routes'),
  },
  {
    path: 'equipment',
    data: { pageTitle: 'jiotmsApp.equipment.home.title' },
    loadChildren: () => import('./equipment/equipment.routes'),
  },
  {
    path: 'insurance',
    data: { pageTitle: 'jiotmsApp.insurance.home.title' },
    loadChildren: () => import('./insurance/insurance.routes'),
  },
  {
    path: 'contact-list',
    data: { pageTitle: 'jiotmsApp.contactList.home.title' },
    loadChildren: () => import('./contact-list/contact-list.routes'),
  },
  {
    path: 'contact',
    data: { pageTitle: 'jiotmsApp.contact.home.title' },
    loadChildren: () => import('./contact/contact.routes'),
  },
  {
    path: 'driver',
    data: { pageTitle: 'jiotmsApp.driver.home.title' },
    loadChildren: () => import('./driver/driver.routes'),
  },
  {
    path: 'carrier',
    data: { pageTitle: 'jiotmsApp.carrier.home.title' },
    loadChildren: () => import('./carrier/carrier.routes'),
  },
  {
    path: 'location',
    data: { pageTitle: 'jiotmsApp.location.home.title' },
    loadChildren: () => import('./location/location.routes'),
  },
  {
    path: 'shipper',
    data: { pageTitle: 'jiotmsApp.shipper.home.title' },
    loadChildren: () => import('./shipper/shipper.routes'),
  },
  {
    path: 'consignee',
    data: { pageTitle: 'jiotmsApp.consignee.home.title' },
    loadChildren: () => import('./consignee/consignee.routes'),
  },
  {
    path: 'invoice-history',
    data: { pageTitle: 'jiotmsApp.invoiceHistory.home.title' },
    loadChildren: () => import('./invoice-history/invoice-history.routes'),
  },
  {
    path: 'account-history',
    data: { pageTitle: 'jiotmsApp.accountHistory.home.title' },
    loadChildren: () => import('./account-history/account-history.routes'),
  },
  {
    path: 'report',
    data: { pageTitle: 'jiotmsApp.report.home.title' },
    loadChildren: () => import('./report/report.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
