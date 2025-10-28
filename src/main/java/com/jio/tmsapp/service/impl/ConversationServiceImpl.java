package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Conversation;
import com.jio.tmsapp.repository.ConversationRepository;
import com.jio.tmsapp.service.ConversationService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Conversation}.
 */
@Service
@Transactional
public class ConversationServiceImpl implements ConversationService {

    private static final Logger LOG = LoggerFactory.getLogger(ConversationServiceImpl.class);

    private final ConversationRepository conversationRepository;

    public ConversationServiceImpl(ConversationRepository conversationRepository) {
        this.conversationRepository = conversationRepository;
    }

    @Override
    public Conversation save(Conversation conversation) {
        LOG.debug("Request to save Conversation : {}", conversation);
        return conversationRepository.save(conversation);
    }

    @Override
    public Conversation update(Conversation conversation) {
        LOG.debug("Request to update Conversation : {}", conversation);
        return conversationRepository.save(conversation);
    }

    @Override
    public Optional<Conversation> partialUpdate(Conversation conversation) {
        LOG.debug("Request to partially update Conversation : {}", conversation);

        return conversationRepository
            .findById(conversation.getId())
            .map(existingConversation -> {
                if (conversation.getType() != null) {
                    existingConversation.setType(conversation.getType());
                }

                return existingConversation;
            })
            .map(conversationRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Conversation> findAll() {
        LOG.debug("Request to get all Conversations");
        return conversationRepository.findAll();
    }

    /**
     *  Get all the conversations where Customer is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Conversation> findAllWhereCustomerIsNull() {
        LOG.debug("Request to get all conversations where Customer is null");
        return StreamSupport.stream(conversationRepository.findAll().spliterator(), false)
            .filter(conversation -> conversation.getCustomer() == null)
            .toList();
    }

    /**
     *  Get all the conversations where Trip is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Conversation> findAllWhereTripIsNull() {
        LOG.debug("Request to get all conversations where Trip is null");
        return StreamSupport.stream(conversationRepository.findAll().spliterator(), false)
            .filter(conversation -> conversation.getTrip() == null)
            .toList();
    }

    /**
     *  Get all the conversations where Invoice is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Conversation> findAllWhereInvoiceIsNull() {
        LOG.debug("Request to get all conversations where Invoice is null");
        return StreamSupport.stream(conversationRepository.findAll().spliterator(), false)
            .filter(conversation -> conversation.getInvoice() == null)
            .toList();
    }

    /**
     *  Get all the conversations where Driver is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Conversation> findAllWhereDriverIsNull() {
        LOG.debug("Request to get all conversations where Driver is null");
        return StreamSupport.stream(conversationRepository.findAll().spliterator(), false)
            .filter(conversation -> conversation.getDriver() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Conversation> findOne(Long id) {
        LOG.debug("Request to get Conversation : {}", id);
        return conversationRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Conversation : {}", id);
        conversationRepository.deleteById(id);
    }
}
