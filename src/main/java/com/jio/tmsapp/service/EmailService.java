package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Email;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Email}.
 */
public interface EmailService {
    /**
     * Save a email.
     *
     * @param email the entity to save.
     * @return the persisted entity.
     */
    Email save(Email email);

    /**
     * Updates a email.
     *
     * @param email the entity to update.
     * @return the persisted entity.
     */
    Email update(Email email);

    /**
     * Partially updates a email.
     *
     * @param email the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Email> partialUpdate(Email email);

    /**
     * Get all the emails.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<Email> findAll(Pageable pageable);

    /**
     * Get all the emails with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<Email> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" email.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Email> findOne(Long id);

    /**
     * Delete the "id" email.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
