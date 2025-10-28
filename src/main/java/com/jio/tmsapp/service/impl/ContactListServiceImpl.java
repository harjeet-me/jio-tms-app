package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.ContactList;
import com.jio.tmsapp.repository.ContactListRepository;
import com.jio.tmsapp.service.ContactListService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.ContactList}.
 */
@Service
@Transactional
public class ContactListServiceImpl implements ContactListService {

    private static final Logger LOG = LoggerFactory.getLogger(ContactListServiceImpl.class);

    private final ContactListRepository contactListRepository;

    public ContactListServiceImpl(ContactListRepository contactListRepository) {
        this.contactListRepository = contactListRepository;
    }

    @Override
    public ContactList save(ContactList contactList) {
        LOG.debug("Request to save ContactList : {}", contactList);
        return contactListRepository.save(contactList);
    }

    @Override
    public ContactList update(ContactList contactList) {
        LOG.debug("Request to update ContactList : {}", contactList);
        return contactListRepository.save(contactList);
    }

    @Override
    public Optional<ContactList> partialUpdate(ContactList contactList) {
        LOG.debug("Request to partially update ContactList : {}", contactList);

        return contactListRepository
            .findById(contactList.getId())
            .map(existingContactList -> {
                if (contactList.getName() != null) {
                    existingContactList.setName(contactList.getName());
                }

                return existingContactList;
            })
            .map(contactListRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactList> findAll() {
        LOG.debug("Request to get all ContactLists");
        return contactListRepository.findAll();
    }

    /**
     *  Get all the contactLists where Customer is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<ContactList> findAllWhereCustomerIsNull() {
        LOG.debug("Request to get all contactLists where Customer is null");
        return StreamSupport.stream(contactListRepository.findAll().spliterator(), false)
            .filter(contactList -> contactList.getCustomer() == null)
            .toList();
    }

    /**
     *  Get all the contactLists where Carrier is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<ContactList> findAllWhereCarrierIsNull() {
        LOG.debug("Request to get all contactLists where Carrier is null");
        return StreamSupport.stream(contactListRepository.findAll().spliterator(), false)
            .filter(contactList -> contactList.getCarrier() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContactList> findOne(Long id) {
        LOG.debug("Request to get ContactList : {}", id);
        return contactListRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ContactList : {}", id);
        contactListRepository.deleteById(id);
    }
}
