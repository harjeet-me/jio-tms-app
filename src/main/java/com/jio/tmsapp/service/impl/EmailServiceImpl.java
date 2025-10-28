package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Email;
import com.jio.tmsapp.repository.EmailRepository;
import com.jio.tmsapp.service.EmailService;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Email}.
 */
@Service
@Transactional
public class EmailServiceImpl implements EmailService {

    private static final Logger LOG = LoggerFactory.getLogger(EmailServiceImpl.class);

    private final EmailRepository emailRepository;

    public EmailServiceImpl(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }

    @Override
    public Email save(Email email) {
        LOG.debug("Request to save Email : {}", email);
        return emailRepository.save(email);
    }

    @Override
    public Email update(Email email) {
        LOG.debug("Request to update Email : {}", email);
        return emailRepository.save(email);
    }

    @Override
    public Optional<Email> partialUpdate(Email email) {
        LOG.debug("Request to partially update Email : {}", email);

        return emailRepository
            .findById(email.getId())
            .map(existingEmail -> {
                if (email.getUserto() != null) {
                    existingEmail.setUserto(email.getUserto());
                }
                if (email.getUsercc() != null) {
                    existingEmail.setUsercc(email.getUsercc());
                }
                if (email.getUserbcc() != null) {
                    existingEmail.setUserbcc(email.getUserbcc());
                }
                if (email.getSubject() != null) {
                    existingEmail.setSubject(email.getSubject());
                }
                if (email.getMessage() != null) {
                    existingEmail.setMessage(email.getMessage());
                }
                if (email.getMultipart() != null) {
                    existingEmail.setMultipart(email.getMultipart());
                }
                if (email.getHtmlBody() != null) {
                    existingEmail.setHtmlBody(email.getHtmlBody());
                }
                if (email.getAttachment() != null) {
                    existingEmail.setAttachment(email.getAttachment());
                }
                if (email.getAttachmentContentType() != null) {
                    existingEmail.setAttachmentContentType(email.getAttachmentContentType());
                }
                if (email.getStatus() != null) {
                    existingEmail.setStatus(email.getStatus());
                }
                if (email.getCreated() != null) {
                    existingEmail.setCreated(email.getCreated());
                }

                return existingEmail;
            })
            .map(emailRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Email> findAll(Pageable pageable) {
        LOG.debug("Request to get all Emails");
        return emailRepository.findAll(pageable);
    }

    public Page<Email> findAllWithEagerRelationships(Pageable pageable) {
        return emailRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Email> findOne(Long id) {
        LOG.debug("Request to get Email : {}", id);
        return emailRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Email : {}", id);
        emailRepository.deleteById(id);
    }
}
