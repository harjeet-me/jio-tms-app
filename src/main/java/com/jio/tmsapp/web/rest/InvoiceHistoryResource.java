package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.InvoiceHistory;
import com.jio.tmsapp.repository.InvoiceHistoryRepository;
import com.jio.tmsapp.service.InvoiceHistoryService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.InvoiceHistory}.
 */
@RestController
@RequestMapping("/api/invoice-histories")
public class InvoiceHistoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceHistoryResource.class);

    private static final String ENTITY_NAME = "invoiceHistory";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final InvoiceHistoryService invoiceHistoryService;

    private final InvoiceHistoryRepository invoiceHistoryRepository;

    public InvoiceHistoryResource(InvoiceHistoryService invoiceHistoryService, InvoiceHistoryRepository invoiceHistoryRepository) {
        this.invoiceHistoryService = invoiceHistoryService;
        this.invoiceHistoryRepository = invoiceHistoryRepository;
    }

    /**
     * {@code POST  /invoice-histories} : Create a new invoiceHistory.
     *
     * @param invoiceHistory the invoiceHistory to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new invoiceHistory, or with status {@code 400 (Bad Request)} if the invoiceHistory has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<InvoiceHistory> createInvoiceHistory(@RequestBody InvoiceHistory invoiceHistory) throws URISyntaxException {
        LOG.debug("REST request to save InvoiceHistory : {}", invoiceHistory);
        if (invoiceHistory.getId() != null) {
            throw new BadRequestAlertException("A new invoiceHistory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        invoiceHistory = invoiceHistoryService.save(invoiceHistory);
        return ResponseEntity.created(new URI("/api/invoice-histories/" + invoiceHistory.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, invoiceHistory.getId().toString()))
            .body(invoiceHistory);
    }

    /**
     * {@code PUT  /invoice-histories/:id} : Updates an existing invoiceHistory.
     *
     * @param id the id of the invoiceHistory to save.
     * @param invoiceHistory the invoiceHistory to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated invoiceHistory,
     * or with status {@code 400 (Bad Request)} if the invoiceHistory is not valid,
     * or with status {@code 500 (Internal Server Error)} if the invoiceHistory couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InvoiceHistory> updateInvoiceHistory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InvoiceHistory invoiceHistory
    ) throws URISyntaxException {
        LOG.debug("REST request to update InvoiceHistory : {}, {}", id, invoiceHistory);
        if (invoiceHistory.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, invoiceHistory.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!invoiceHistoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        invoiceHistory = invoiceHistoryService.update(invoiceHistory);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, invoiceHistory.getId().toString()))
            .body(invoiceHistory);
    }

    /**
     * {@code PATCH  /invoice-histories/:id} : Partial updates given fields of an existing invoiceHistory, field will ignore if it is null
     *
     * @param id the id of the invoiceHistory to save.
     * @param invoiceHistory the invoiceHistory to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated invoiceHistory,
     * or with status {@code 400 (Bad Request)} if the invoiceHistory is not valid,
     * or with status {@code 404 (Not Found)} if the invoiceHistory is not found,
     * or with status {@code 500 (Internal Server Error)} if the invoiceHistory couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<InvoiceHistory> partialUpdateInvoiceHistory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InvoiceHistory invoiceHistory
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update InvoiceHistory partially : {}, {}", id, invoiceHistory);
        if (invoiceHistory.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, invoiceHistory.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!invoiceHistoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<InvoiceHistory> result = invoiceHistoryService.partialUpdate(invoiceHistory);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, invoiceHistory.getId().toString())
        );
    }

    /**
     * {@code GET  /invoice-histories} : get all the invoiceHistories.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of invoiceHistories in body.
     */
    @GetMapping("")
    public List<InvoiceHistory> getAllInvoiceHistories() {
        LOG.debug("REST request to get all InvoiceHistories");
        return invoiceHistoryService.findAll();
    }

    /**
     * {@code GET  /invoice-histories/:id} : get the "id" invoiceHistory.
     *
     * @param id the id of the invoiceHistory to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the invoiceHistory, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InvoiceHistory> getInvoiceHistory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get InvoiceHistory : {}", id);
        Optional<InvoiceHistory> invoiceHistory = invoiceHistoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(invoiceHistory);
    }

    /**
     * {@code DELETE  /invoice-histories/:id} : delete the "id" invoiceHistory.
     *
     * @param id the id of the invoiceHistory to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoiceHistory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete InvoiceHistory : {}", id);
        invoiceHistoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
