package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.InvoiceReport;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.InvoiceReport}.
 */
public interface InvoiceReportService {
    /**
     * Save a invoiceReport.
     *
     * @param invoiceReport the entity to save.
     * @return the persisted entity.
     */
    InvoiceReport save(InvoiceReport invoiceReport);

    /**
     * Updates a invoiceReport.
     *
     * @param invoiceReport the entity to update.
     * @return the persisted entity.
     */
    InvoiceReport update(InvoiceReport invoiceReport);

    /**
     * Partially updates a invoiceReport.
     *
     * @param invoiceReport the entity to update partially.
     * @return the persisted entity.
     */
    Optional<InvoiceReport> partialUpdate(InvoiceReport invoiceReport);

    /**
     * Get all the invoiceReports.
     *
     * @return the list of entities.
     */
    List<InvoiceReport> findAll();

    /**
     * Get all the invoiceReports with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<InvoiceReport> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" invoiceReport.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<InvoiceReport> findOne(Long id);

    /**
     * Delete the "id" invoiceReport.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
