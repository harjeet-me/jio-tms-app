package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.InvoiceReport;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface InvoiceReportRepositoryWithBagRelationships {
    Optional<InvoiceReport> fetchBagRelationships(Optional<InvoiceReport> invoiceReport);

    List<InvoiceReport> fetchBagRelationships(List<InvoiceReport> invoiceReports);

    Page<InvoiceReport> fetchBagRelationships(Page<InvoiceReport> invoiceReports);
}
