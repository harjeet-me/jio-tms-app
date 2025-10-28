package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.FileEnvelope;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.FileEnvelope}.
 */
public interface FileEnvelopeService {
    /**
     * Save a fileEnvelope.
     *
     * @param fileEnvelope the entity to save.
     * @return the persisted entity.
     */
    FileEnvelope save(FileEnvelope fileEnvelope);

    /**
     * Updates a fileEnvelope.
     *
     * @param fileEnvelope the entity to update.
     * @return the persisted entity.
     */
    FileEnvelope update(FileEnvelope fileEnvelope);

    /**
     * Partially updates a fileEnvelope.
     *
     * @param fileEnvelope the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FileEnvelope> partialUpdate(FileEnvelope fileEnvelope);

    /**
     * Get all the fileEnvelopes.
     *
     * @return the list of entities.
     */
    List<FileEnvelope> findAll();

    /**
     * Get all the FileEnvelope where Email is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<FileEnvelope> findAllWhereEmailIsNull();
    /**
     * Get all the FileEnvelope where Customer is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<FileEnvelope> findAllWhereCustomerIsNull();
    /**
     * Get all the FileEnvelope where Trip is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<FileEnvelope> findAllWhereTripIsNull();
    /**
     * Get all the FileEnvelope where Invoice is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<FileEnvelope> findAllWhereInvoiceIsNull();
    /**
     * Get all the FileEnvelope where Driver is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<FileEnvelope> findAllWhereDriverIsNull();

    /**
     * Get all the fileEnvelopes with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FileEnvelope> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" fileEnvelope.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FileEnvelope> findOne(Long id);

    /**
     * Delete the "id" fileEnvelope.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
