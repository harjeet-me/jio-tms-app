package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Conversation;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Conversation}.
 */
public interface ConversationService {
    /**
     * Save a conversation.
     *
     * @param conversation the entity to save.
     * @return the persisted entity.
     */
    Conversation save(Conversation conversation);

    /**
     * Updates a conversation.
     *
     * @param conversation the entity to update.
     * @return the persisted entity.
     */
    Conversation update(Conversation conversation);

    /**
     * Partially updates a conversation.
     *
     * @param conversation the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Conversation> partialUpdate(Conversation conversation);

    /**
     * Get all the conversations.
     *
     * @return the list of entities.
     */
    List<Conversation> findAll();

    /**
     * Get all the Conversation where Customer is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Conversation> findAllWhereCustomerIsNull();
    /**
     * Get all the Conversation where Trip is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Conversation> findAllWhereTripIsNull();
    /**
     * Get all the Conversation where Invoice is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Conversation> findAllWhereInvoiceIsNull();
    /**
     * Get all the Conversation where Driver is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Conversation> findAllWhereDriverIsNull();

    /**
     * Get the "id" conversation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Conversation> findOne(Long id);

    /**
     * Delete the "id" conversation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
