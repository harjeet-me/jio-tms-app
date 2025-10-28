package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Message;
import com.jio.tmsapp.repository.MessageRepository;
import com.jio.tmsapp.service.MessageService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Message}.
 */
@Service
@Transactional
public class MessageServiceImpl implements MessageService {

    private static final Logger LOG = LoggerFactory.getLogger(MessageServiceImpl.class);

    private final MessageRepository messageRepository;

    public MessageServiceImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public Message save(Message message) {
        LOG.debug("Request to save Message : {}", message);
        return messageRepository.save(message);
    }

    @Override
    public Message update(Message message) {
        LOG.debug("Request to update Message : {}", message);
        return messageRepository.save(message);
    }

    @Override
    public Optional<Message> partialUpdate(Message message) {
        LOG.debug("Request to partially update Message : {}", message);

        return messageRepository
            .findById(message.getId())
            .map(existingMessage -> {
                if (message.getTo() != null) {
                    existingMessage.setTo(message.getTo());
                }
                if (message.getFrom() != null) {
                    existingMessage.setFrom(message.getFrom());
                }
                if (message.getSubject() != null) {
                    existingMessage.setSubject(message.getSubject());
                }
                if (message.getInbound() != null) {
                    existingMessage.setInbound(message.getInbound());
                }
                if (message.getBody() != null) {
                    existingMessage.setBody(message.getBody());
                }

                return existingMessage;
            })
            .map(messageRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Message> findAll() {
        LOG.debug("Request to get all Messages");
        return messageRepository.findAll();
    }

    /**
     *  Get all the messages where Conversation is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Message> findAllWhereConversationIsNull() {
        LOG.debug("Request to get all messages where Conversation is null");
        return StreamSupport.stream(messageRepository.findAll().spliterator(), false)
            .filter(message -> message.getConversation() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Message> findOne(Long id) {
        LOG.debug("Request to get Message : {}", id);
        return messageRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Message : {}", id);
        messageRepository.deleteById(id);
    }
}
