package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.ContactList;
import com.jio.tmsapp.repository.ContactListRepository;
import com.jio.tmsapp.service.ContactListService;
import com.jio.tmsapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.jio.tmsapp.domain.ContactList}.
 */
@RestController
@RequestMapping("/api/contact-lists")
public class ContactListResource {

    private static final Logger LOG = LoggerFactory.getLogger(ContactListResource.class);

    private static final String ENTITY_NAME = "contactList";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ContactListService contactListService;

    private final ContactListRepository contactListRepository;

    public ContactListResource(ContactListService contactListService, ContactListRepository contactListRepository) {
        this.contactListService = contactListService;
        this.contactListRepository = contactListRepository;
    }

    /**
     * {@code POST  /contact-lists} : Create a new contactList.
     *
     * @param contactList the contactList to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new contactList, or with status {@code 400 (Bad Request)} if the contactList has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ContactList> createContactList(@RequestBody ContactList contactList) throws URISyntaxException {
        LOG.debug("REST request to save ContactList : {}", contactList);
        if (contactList.getId() != null) {
            throw new BadRequestAlertException("A new contactList cannot already have an ID", ENTITY_NAME, "idexists");
        }
        contactList = contactListService.save(contactList);
        return ResponseEntity.created(new URI("/api/contact-lists/" + contactList.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, contactList.getId().toString()))
            .body(contactList);
    }

    /**
     * {@code PUT  /contact-lists/:id} : Updates an existing contactList.
     *
     * @param id the id of the contactList to save.
     * @param contactList the contactList to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated contactList,
     * or with status {@code 400 (Bad Request)} if the contactList is not valid,
     * or with status {@code 500 (Internal Server Error)} if the contactList couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ContactList> updateContactList(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ContactList contactList
    ) throws URISyntaxException {
        LOG.debug("REST request to update ContactList : {}, {}", id, contactList);
        if (contactList.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, contactList.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!contactListRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        contactList = contactListService.update(contactList);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, contactList.getId().toString()))
            .body(contactList);
    }

    /**
     * {@code PATCH  /contact-lists/:id} : Partial updates given fields of an existing contactList, field will ignore if it is null
     *
     * @param id the id of the contactList to save.
     * @param contactList the contactList to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated contactList,
     * or with status {@code 400 (Bad Request)} if the contactList is not valid,
     * or with status {@code 404 (Not Found)} if the contactList is not found,
     * or with status {@code 500 (Internal Server Error)} if the contactList couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ContactList> partialUpdateContactList(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ContactList contactList
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ContactList partially : {}, {}", id, contactList);
        if (contactList.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, contactList.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!contactListRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ContactList> result = contactListService.partialUpdate(contactList);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, contactList.getId().toString())
        );
    }

    /**
     * {@code GET  /contact-lists} : get all the contactLists.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of contactLists in body.
     */
    @GetMapping("")
    public List<ContactList> getAllContactLists(@RequestParam(name = "filter", required = false) String filter) {
        if ("customer-is-null".equals(filter)) {
            LOG.debug("REST request to get all ContactLists where customer is null");
            return contactListService.findAllWhereCustomerIsNull();
        }

        if ("carrier-is-null".equals(filter)) {
            LOG.debug("REST request to get all ContactLists where carrier is null");
            return contactListService.findAllWhereCarrierIsNull();
        }
        LOG.debug("REST request to get all ContactLists");
        return contactListService.findAll();
    }

    /**
     * {@code GET  /contact-lists/:id} : get the "id" contactList.
     *
     * @param id the id of the contactList to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the contactList, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ContactList> getContactList(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ContactList : {}", id);
        Optional<ContactList> contactList = contactListService.findOne(id);
        return ResponseUtil.wrapOrNotFound(contactList);
    }

    /**
     * {@code DELETE  /contact-lists/:id} : delete the "id" contactList.
     *
     * @param id the id of the contactList to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContactList(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ContactList : {}", id);
        contactListService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
