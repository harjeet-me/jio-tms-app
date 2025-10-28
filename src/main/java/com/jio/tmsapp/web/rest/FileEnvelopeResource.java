package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.FileEnvelope;
import com.jio.tmsapp.repository.FileEnvelopeRepository;
import com.jio.tmsapp.service.FileEnvelopeService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.FileEnvelope}.
 */
@RestController
@RequestMapping("/api/file-envelopes")
public class FileEnvelopeResource {

    private static final Logger LOG = LoggerFactory.getLogger(FileEnvelopeResource.class);

    private static final String ENTITY_NAME = "fileEnvelope";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FileEnvelopeService fileEnvelopeService;

    private final FileEnvelopeRepository fileEnvelopeRepository;

    public FileEnvelopeResource(FileEnvelopeService fileEnvelopeService, FileEnvelopeRepository fileEnvelopeRepository) {
        this.fileEnvelopeService = fileEnvelopeService;
        this.fileEnvelopeRepository = fileEnvelopeRepository;
    }

    /**
     * {@code POST  /file-envelopes} : Create a new fileEnvelope.
     *
     * @param fileEnvelope the fileEnvelope to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fileEnvelope, or with status {@code 400 (Bad Request)} if the fileEnvelope has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FileEnvelope> createFileEnvelope(@RequestBody FileEnvelope fileEnvelope) throws URISyntaxException {
        LOG.debug("REST request to save FileEnvelope : {}", fileEnvelope);
        if (fileEnvelope.getId() != null) {
            throw new BadRequestAlertException("A new fileEnvelope cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fileEnvelope = fileEnvelopeService.save(fileEnvelope);
        return ResponseEntity.created(new URI("/api/file-envelopes/" + fileEnvelope.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fileEnvelope.getId().toString()))
            .body(fileEnvelope);
    }

    /**
     * {@code PUT  /file-envelopes/:id} : Updates an existing fileEnvelope.
     *
     * @param id the id of the fileEnvelope to save.
     * @param fileEnvelope the fileEnvelope to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fileEnvelope,
     * or with status {@code 400 (Bad Request)} if the fileEnvelope is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fileEnvelope couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FileEnvelope> updateFileEnvelope(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody FileEnvelope fileEnvelope
    ) throws URISyntaxException {
        LOG.debug("REST request to update FileEnvelope : {}, {}", id, fileEnvelope);
        if (fileEnvelope.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fileEnvelope.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fileEnvelopeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fileEnvelope = fileEnvelopeService.update(fileEnvelope);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fileEnvelope.getId().toString()))
            .body(fileEnvelope);
    }

    /**
     * {@code PATCH  /file-envelopes/:id} : Partial updates given fields of an existing fileEnvelope, field will ignore if it is null
     *
     * @param id the id of the fileEnvelope to save.
     * @param fileEnvelope the fileEnvelope to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fileEnvelope,
     * or with status {@code 400 (Bad Request)} if the fileEnvelope is not valid,
     * or with status {@code 404 (Not Found)} if the fileEnvelope is not found,
     * or with status {@code 500 (Internal Server Error)} if the fileEnvelope couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FileEnvelope> partialUpdateFileEnvelope(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody FileEnvelope fileEnvelope
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update FileEnvelope partially : {}, {}", id, fileEnvelope);
        if (fileEnvelope.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fileEnvelope.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fileEnvelopeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FileEnvelope> result = fileEnvelopeService.partialUpdate(fileEnvelope);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fileEnvelope.getId().toString())
        );
    }

    /**
     * {@code GET  /file-envelopes} : get all the fileEnvelopes.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of fileEnvelopes in body.
     */
    @GetMapping("")
    public List<FileEnvelope> getAllFileEnvelopes(
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("email-is-null".equals(filter)) {
            LOG.debug("REST request to get all FileEnvelopes where email is null");
            return fileEnvelopeService.findAllWhereEmailIsNull();
        }

        if ("customer-is-null".equals(filter)) {
            LOG.debug("REST request to get all FileEnvelopes where customer is null");
            return fileEnvelopeService.findAllWhereCustomerIsNull();
        }

        if ("trip-is-null".equals(filter)) {
            LOG.debug("REST request to get all FileEnvelopes where trip is null");
            return fileEnvelopeService.findAllWhereTripIsNull();
        }

        if ("invoice-is-null".equals(filter)) {
            LOG.debug("REST request to get all FileEnvelopes where invoice is null");
            return fileEnvelopeService.findAllWhereInvoiceIsNull();
        }

        if ("driver-is-null".equals(filter)) {
            LOG.debug("REST request to get all FileEnvelopes where driver is null");
            return fileEnvelopeService.findAllWhereDriverIsNull();
        }
        LOG.debug("REST request to get all FileEnvelopes");
        return fileEnvelopeService.findAll();
    }

    /**
     * {@code GET  /file-envelopes/:id} : get the "id" fileEnvelope.
     *
     * @param id the id of the fileEnvelope to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fileEnvelope, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FileEnvelope> getFileEnvelope(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FileEnvelope : {}", id);
        Optional<FileEnvelope> fileEnvelope = fileEnvelopeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fileEnvelope);
    }

    /**
     * {@code DELETE  /file-envelopes/:id} : delete the "id" fileEnvelope.
     *
     * @param id the id of the fileEnvelope to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFileEnvelope(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FileEnvelope : {}", id);
        fileEnvelopeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
