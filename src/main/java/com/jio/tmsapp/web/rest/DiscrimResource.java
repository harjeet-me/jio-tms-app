package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.Discrim;
import com.jio.tmsapp.repository.DiscrimRepository;
import com.jio.tmsapp.service.DiscrimService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.Discrim}.
 */
@RestController
@RequestMapping("/api/discrims")
public class DiscrimResource {

    private static final Logger LOG = LoggerFactory.getLogger(DiscrimResource.class);

    private static final String ENTITY_NAME = "discrim";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DiscrimService discrimService;

    private final DiscrimRepository discrimRepository;

    public DiscrimResource(DiscrimService discrimService, DiscrimRepository discrimRepository) {
        this.discrimService = discrimService;
        this.discrimRepository = discrimRepository;
    }

    /**
     * {@code POST  /discrims} : Create a new discrim.
     *
     * @param discrim the discrim to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new discrim, or with status {@code 400 (Bad Request)} if the discrim has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Discrim> createDiscrim(@RequestBody Discrim discrim) throws URISyntaxException {
        LOG.debug("REST request to save Discrim : {}", discrim);
        if (discrim.getId() != null) {
            throw new BadRequestAlertException("A new discrim cannot already have an ID", ENTITY_NAME, "idexists");
        }
        discrim = discrimService.save(discrim);
        return ResponseEntity.created(new URI("/api/discrims/" + discrim.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, discrim.getId().toString()))
            .body(discrim);
    }

    /**
     * {@code PUT  /discrims/:id} : Updates an existing discrim.
     *
     * @param id the id of the discrim to save.
     * @param discrim the discrim to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated discrim,
     * or with status {@code 400 (Bad Request)} if the discrim is not valid,
     * or with status {@code 500 (Internal Server Error)} if the discrim couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Discrim> updateDiscrim(@PathVariable(value = "id", required = false) final Long id, @RequestBody Discrim discrim)
        throws URISyntaxException {
        LOG.debug("REST request to update Discrim : {}, {}", id, discrim);
        if (discrim.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, discrim.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!discrimRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        discrim = discrimService.update(discrim);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, discrim.getId().toString()))
            .body(discrim);
    }

    /**
     * {@code PATCH  /discrims/:id} : Partial updates given fields of an existing discrim, field will ignore if it is null
     *
     * @param id the id of the discrim to save.
     * @param discrim the discrim to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated discrim,
     * or with status {@code 400 (Bad Request)} if the discrim is not valid,
     * or with status {@code 404 (Not Found)} if the discrim is not found,
     * or with status {@code 500 (Internal Server Error)} if the discrim couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Discrim> partialUpdateDiscrim(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Discrim discrim
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Discrim partially : {}, {}", id, discrim);
        if (discrim.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, discrim.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!discrimRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Discrim> result = discrimService.partialUpdate(discrim);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, discrim.getId().toString())
        );
    }

    /**
     * {@code GET  /discrims} : get all the discrims.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of discrims in body.
     */
    @GetMapping("")
    public List<Discrim> getAllDiscrims() {
        LOG.debug("REST request to get all Discrims");
        return discrimService.findAll();
    }

    /**
     * {@code GET  /discrims/:id} : get the "id" discrim.
     *
     * @param id the id of the discrim to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the discrim, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Discrim> getDiscrim(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Discrim : {}", id);
        Optional<Discrim> discrim = discrimService.findOne(id);
        return ResponseUtil.wrapOrNotFound(discrim);
    }

    /**
     * {@code DELETE  /discrims/:id} : delete the "id" discrim.
     *
     * @param id the id of the discrim to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscrim(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Discrim : {}", id);
        discrimService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
