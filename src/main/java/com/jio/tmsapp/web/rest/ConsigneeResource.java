package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.Consignee;
import com.jio.tmsapp.repository.ConsigneeRepository;
import com.jio.tmsapp.service.ConsigneeService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.Consignee}.
 */
@RestController
@RequestMapping("/api/consignees")
public class ConsigneeResource {

    private static final Logger LOG = LoggerFactory.getLogger(ConsigneeResource.class);

    private static final String ENTITY_NAME = "consignee";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ConsigneeService consigneeService;

    private final ConsigneeRepository consigneeRepository;

    public ConsigneeResource(ConsigneeService consigneeService, ConsigneeRepository consigneeRepository) {
        this.consigneeService = consigneeService;
        this.consigneeRepository = consigneeRepository;
    }

    /**
     * {@code POST  /consignees} : Create a new consignee.
     *
     * @param consignee the consignee to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new consignee, or with status {@code 400 (Bad Request)} if the consignee has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Consignee> createConsignee(@RequestBody Consignee consignee) throws URISyntaxException {
        LOG.debug("REST request to save Consignee : {}", consignee);
        if (consignee.getId() != null) {
            throw new BadRequestAlertException("A new consignee cannot already have an ID", ENTITY_NAME, "idexists");
        }
        consignee = consigneeService.save(consignee);
        return ResponseEntity.created(new URI("/api/consignees/" + consignee.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, consignee.getId().toString()))
            .body(consignee);
    }

    /**
     * {@code PUT  /consignees/:id} : Updates an existing consignee.
     *
     * @param id the id of the consignee to save.
     * @param consignee the consignee to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated consignee,
     * or with status {@code 400 (Bad Request)} if the consignee is not valid,
     * or with status {@code 500 (Internal Server Error)} if the consignee couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Consignee> updateConsignee(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Consignee consignee
    ) throws URISyntaxException {
        LOG.debug("REST request to update Consignee : {}, {}", id, consignee);
        if (consignee.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, consignee.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!consigneeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        consignee = consigneeService.update(consignee);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, consignee.getId().toString()))
            .body(consignee);
    }

    /**
     * {@code PATCH  /consignees/:id} : Partial updates given fields of an existing consignee, field will ignore if it is null
     *
     * @param id the id of the consignee to save.
     * @param consignee the consignee to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated consignee,
     * or with status {@code 400 (Bad Request)} if the consignee is not valid,
     * or with status {@code 404 (Not Found)} if the consignee is not found,
     * or with status {@code 500 (Internal Server Error)} if the consignee couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Consignee> partialUpdateConsignee(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Consignee consignee
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Consignee partially : {}, {}", id, consignee);
        if (consignee.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, consignee.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!consigneeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Consignee> result = consigneeService.partialUpdate(consignee);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, consignee.getId().toString())
        );
    }

    /**
     * {@code GET  /consignees} : get all the consignees.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of consignees in body.
     */
    @GetMapping("")
    public List<Consignee> getAllConsignees() {
        LOG.debug("REST request to get all Consignees");
        return consigneeService.findAll();
    }

    /**
     * {@code GET  /consignees/:id} : get the "id" consignee.
     *
     * @param id the id of the consignee to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the consignee, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Consignee> getConsignee(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Consignee : {}", id);
        Optional<Consignee> consignee = consigneeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(consignee);
    }

    /**
     * {@code DELETE  /consignees/:id} : delete the "id" consignee.
     *
     * @param id the id of the consignee to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConsignee(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Consignee : {}", id);
        consigneeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
