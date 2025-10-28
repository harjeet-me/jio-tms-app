package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Contact;
import com.jio.tmsapp.repository.ContactRepository;
import com.jio.tmsapp.service.ContactService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Contact}.
 */
@Service
@Transactional
public class ContactServiceImpl implements ContactService {

    private static final Logger LOG = LoggerFactory.getLogger(ContactServiceImpl.class);

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public Contact save(Contact contact) {
        LOG.debug("Request to save Contact : {}", contact);
        return contactRepository.save(contact);
    }

    @Override
    public Contact update(Contact contact) {
        LOG.debug("Request to update Contact : {}", contact);
        return contactRepository.save(contact);
    }

    @Override
    public Optional<Contact> partialUpdate(Contact contact) {
        LOG.debug("Request to partially update Contact : {}", contact);

        return contactRepository
            .findById(contact.getId())
            .map(existingContact -> {
                if (contact.getFirstName() != null) {
                    existingContact.setFirstName(contact.getFirstName());
                }
                if (contact.getLastName() != null) {
                    existingContact.setLastName(contact.getLastName());
                }
                if (contact.getContactDesignation() != null) {
                    existingContact.setContactDesignation(contact.getContactDesignation());
                }
                if (contact.getEmail() != null) {
                    existingContact.setEmail(contact.getEmail());
                }
                if (contact.getPhoneNumber() != null) {
                    existingContact.setPhoneNumber(contact.getPhoneNumber());
                }
                if (contact.getRemarks() != null) {
                    existingContact.setRemarks(contact.getRemarks());
                }
                if (contact.getPreferredTime() != null) {
                    existingContact.setPreferredTime(contact.getPreferredTime());
                }

                return existingContact;
            })
            .map(contactRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contact> findAll() {
        LOG.debug("Request to get all Contacts");
        return contactRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Contact> findOne(Long id) {
        LOG.debug("Request to get Contact : {}", id);
        return contactRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Contact : {}", id);
        contactRepository.deleteById(id);
    }
}
