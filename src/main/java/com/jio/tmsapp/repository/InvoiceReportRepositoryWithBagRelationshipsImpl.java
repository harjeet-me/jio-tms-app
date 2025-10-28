package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.InvoiceReport;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

/**
 * Utility repository to load bag relationships based on https://vladmihalcea.com/hibernate-multiplebagfetchexception/
 */
public class InvoiceReportRepositoryWithBagRelationshipsImpl implements InvoiceReportRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String INVOICEREPORTS_PARAMETER = "invoiceReports";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<InvoiceReport> fetchBagRelationships(Optional<InvoiceReport> invoiceReport) {
        return invoiceReport.map(this::fetchInvoices);
    }

    @Override
    public Page<InvoiceReport> fetchBagRelationships(Page<InvoiceReport> invoiceReports) {
        return new PageImpl<>(
            fetchBagRelationships(invoiceReports.getContent()),
            invoiceReports.getPageable(),
            invoiceReports.getTotalElements()
        );
    }

    @Override
    public List<InvoiceReport> fetchBagRelationships(List<InvoiceReport> invoiceReports) {
        return Optional.of(invoiceReports).map(this::fetchInvoices).orElse(Collections.emptyList());
    }

    InvoiceReport fetchInvoices(InvoiceReport result) {
        return entityManager
            .createQuery(
                "select invoiceReport from InvoiceReport invoiceReport left join fetch invoiceReport.invoices where invoiceReport.id = :id",
                InvoiceReport.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<InvoiceReport> fetchInvoices(List<InvoiceReport> invoiceReports) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, invoiceReports.size()).forEach(index -> order.put(invoiceReports.get(index).getId(), index));
        List<InvoiceReport> result = entityManager
            .createQuery(
                "select invoiceReport from InvoiceReport invoiceReport left join fetch invoiceReport.invoices where invoiceReport in :invoiceReports",
                InvoiceReport.class
            )
            .setParameter(INVOICEREPORTS_PARAMETER, invoiceReports)
            .getResultList();
        Collections.sort(result, (o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
