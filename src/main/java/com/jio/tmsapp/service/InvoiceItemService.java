package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.InvoiceItem;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.InvoiceItem}.
 */
public interface InvoiceItemService {
    /**
     * Save a invoiceItem.
     *
     * @param invoiceItem the entity to save.
     * @return the persisted entity.
     */
    InvoiceItem save(InvoiceItem invoiceItem);

    /**
     * Updates a invoiceItem.
     *
     * @param invoiceItem the entity to update.
     * @return the persisted entity.
     */
    InvoiceItem update(InvoiceItem invoiceItem);

    /**
     * Partially updates a invoiceItem.
     *
     * @param invoiceItem the entity to update partially.
     * @return the persisted entity.
     */
    Optional<InvoiceItem> partialUpdate(InvoiceItem invoiceItem);

    /**
     * Get all the invoiceItems.
     *
     * @return the list of entities.
     */
    List<InvoiceItem> findAll();

    /**
     * Get the "id" invoiceItem.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<InvoiceItem> findOne(Long id);

    /**
     * Delete the "id" invoiceItem.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
