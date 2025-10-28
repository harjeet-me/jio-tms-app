package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.ContactList;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.ContactList}.
 */
public interface ContactListService {
    /**
     * Save a contactList.
     *
     * @param contactList the entity to save.
     * @return the persisted entity.
     */
    ContactList save(ContactList contactList);

    /**
     * Updates a contactList.
     *
     * @param contactList the entity to update.
     * @return the persisted entity.
     */
    ContactList update(ContactList contactList);

    /**
     * Partially updates a contactList.
     *
     * @param contactList the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ContactList> partialUpdate(ContactList contactList);

    /**
     * Get all the contactLists.
     *
     * @return the list of entities.
     */
    List<ContactList> findAll();

    /**
     * Get all the ContactList where Customer is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<ContactList> findAllWhereCustomerIsNull();
    /**
     * Get all the ContactList where Carrier is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<ContactList> findAllWhereCarrierIsNull();

    /**
     * Get the "id" contactList.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ContactList> findOne(Long id);

    /**
     * Delete the "id" contactList.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
