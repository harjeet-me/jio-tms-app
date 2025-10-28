package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.InvoiceHistory;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.InvoiceHistory}.
 */
public interface InvoiceHistoryService {
    /**
     * Save a invoiceHistory.
     *
     * @param invoiceHistory the entity to save.
     * @return the persisted entity.
     */
    InvoiceHistory save(InvoiceHistory invoiceHistory);

    /**
     * Updates a invoiceHistory.
     *
     * @param invoiceHistory the entity to update.
     * @return the persisted entity.
     */
    InvoiceHistory update(InvoiceHistory invoiceHistory);

    /**
     * Partially updates a invoiceHistory.
     *
     * @param invoiceHistory the entity to update partially.
     * @return the persisted entity.
     */
    Optional<InvoiceHistory> partialUpdate(InvoiceHistory invoiceHistory);

    /**
     * Get all the invoiceHistories.
     *
     * @return the list of entities.
     */
    List<InvoiceHistory> findAll();

    /**
     * Get the "id" invoiceHistory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<InvoiceHistory> findOne(Long id);

    /**
     * Delete the "id" invoiceHistory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
