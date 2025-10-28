import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IInvoiceReport, NewInvoiceReport } from '../invoice-report.model';

export type PartialUpdateInvoiceReport = Partial<IInvoiceReport> & Pick<IInvoiceReport, 'id'>;

type RestOf<T extends IInvoiceReport | NewInvoiceReport> = Omit<T, 'fromDate' | 'toDate'> & {
  fromDate?: string | null;
  toDate?: string | null;
};

export type RestInvoiceReport = RestOf<IInvoiceReport>;

export type NewRestInvoiceReport = RestOf<NewInvoiceReport>;

export type PartialUpdateRestInvoiceReport = RestOf<PartialUpdateInvoiceReport>;

export type EntityResponseType = HttpResponse<IInvoiceReport>;
export type EntityArrayResponseType = HttpResponse<IInvoiceReport[]>;

@Injectable({ providedIn: 'root' })
export class InvoiceReportService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/invoice-reports');

  create(invoiceReport: NewInvoiceReport): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(invoiceReport);
    return this.http
      .post<RestInvoiceReport>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(invoiceReport: IInvoiceReport): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(invoiceReport);
    return this.http
      .put<RestInvoiceReport>(`${this.resourceUrl}/${this.getInvoiceReportIdentifier(invoiceReport)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(invoiceReport: PartialUpdateInvoiceReport): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(invoiceReport);
    return this.http
      .patch<RestInvoiceReport>(`${this.resourceUrl}/${this.getInvoiceReportIdentifier(invoiceReport)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestInvoiceReport>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestInvoiceReport[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getInvoiceReportIdentifier(invoiceReport: Pick<IInvoiceReport, 'id'>): number {
    return invoiceReport.id;
  }

  compareInvoiceReport(o1: Pick<IInvoiceReport, 'id'> | null, o2: Pick<IInvoiceReport, 'id'> | null): boolean {
    return o1 && o2 ? this.getInvoiceReportIdentifier(o1) === this.getInvoiceReportIdentifier(o2) : o1 === o2;
  }

  addInvoiceReportToCollectionIfMissing<Type extends Pick<IInvoiceReport, 'id'>>(
    invoiceReportCollection: Type[],
    ...invoiceReportsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const invoiceReports: Type[] = invoiceReportsToCheck.filter(isPresent);
    if (invoiceReports.length > 0) {
      const invoiceReportCollectionIdentifiers = invoiceReportCollection.map(invoiceReportItem =>
        this.getInvoiceReportIdentifier(invoiceReportItem),
      );
      const invoiceReportsToAdd = invoiceReports.filter(invoiceReportItem => {
        const invoiceReportIdentifier = this.getInvoiceReportIdentifier(invoiceReportItem);
        if (invoiceReportCollectionIdentifiers.includes(invoiceReportIdentifier)) {
          return false;
        }
        invoiceReportCollectionIdentifiers.push(invoiceReportIdentifier);
        return true;
      });
      return [...invoiceReportsToAdd, ...invoiceReportCollection];
    }
    return invoiceReportCollection;
  }

  protected convertDateFromClient<T extends IInvoiceReport | NewInvoiceReport | PartialUpdateInvoiceReport>(invoiceReport: T): RestOf<T> {
    return {
      ...invoiceReport,
      fromDate: invoiceReport.fromDate?.format(DATE_FORMAT) ?? null,
      toDate: invoiceReport.toDate?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restInvoiceReport: RestInvoiceReport): IInvoiceReport {
    return {
      ...restInvoiceReport,
      fromDate: restInvoiceReport.fromDate ? dayjs(restInvoiceReport.fromDate) : undefined,
      toDate: restInvoiceReport.toDate ? dayjs(restInvoiceReport.toDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestInvoiceReport>): HttpResponse<IInvoiceReport> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestInvoiceReport[]>): HttpResponse<IInvoiceReport[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
