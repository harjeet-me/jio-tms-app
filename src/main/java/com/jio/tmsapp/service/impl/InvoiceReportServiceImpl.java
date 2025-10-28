package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.InvoiceReport;
import com.jio.tmsapp.repository.InvoiceReportRepository;
import com.jio.tmsapp.service.InvoiceReportService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.InvoiceReport}.
 */
@Service
@Transactional
public class InvoiceReportServiceImpl implements InvoiceReportService {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceReportServiceImpl.class);

    private final InvoiceReportRepository invoiceReportRepository;

    public InvoiceReportServiceImpl(InvoiceReportRepository invoiceReportRepository) {
        this.invoiceReportRepository = invoiceReportRepository;
    }

    @Override
    public InvoiceReport save(InvoiceReport invoiceReport) {
        LOG.debug("Request to save InvoiceReport : {}", invoiceReport);
        return invoiceReportRepository.save(invoiceReport);
    }

    @Override
    public InvoiceReport update(InvoiceReport invoiceReport) {
        LOG.debug("Request to update InvoiceReport : {}", invoiceReport);
        return invoiceReportRepository.save(invoiceReport);
    }

    @Override
    public Optional<InvoiceReport> partialUpdate(InvoiceReport invoiceReport) {
        LOG.debug("Request to partially update InvoiceReport : {}", invoiceReport);

        return invoiceReportRepository
            .findById(invoiceReport.getId())
            .map(existingInvoiceReport -> {
                if (invoiceReport.getCustomer() != null) {
                    existingInvoiceReport.setCustomer(invoiceReport.getCustomer());
                }
                if (invoiceReport.getFromDate() != null) {
                    existingInvoiceReport.setFromDate(invoiceReport.getFromDate());
                }
                if (invoiceReport.getToDate() != null) {
                    existingInvoiceReport.setToDate(invoiceReport.getToDate());
                }
                if (invoiceReport.getRemarks() != null) {
                    existingInvoiceReport.setRemarks(invoiceReport.getRemarks());
                }
                if (invoiceReport.getInvoiceReport() != null) {
                    existingInvoiceReport.setInvoiceReport(invoiceReport.getInvoiceReport());
                }
                if (invoiceReport.getInvoiceReportContentType() != null) {
                    existingInvoiceReport.setInvoiceReportContentType(invoiceReport.getInvoiceReportContentType());
                }

                return existingInvoiceReport;
            })
            .map(invoiceReportRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceReport> findAll() {
        LOG.debug("Request to get all InvoiceReports");
        return invoiceReportRepository.findAll();
    }

    public Page<InvoiceReport> findAllWithEagerRelationships(Pageable pageable) {
        return invoiceReportRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InvoiceReport> findOne(Long id) {
        LOG.debug("Request to get InvoiceReport : {}", id);
        return invoiceReportRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete InvoiceReport : {}", id);
        invoiceReportRepository.deleteById(id);
    }
}
