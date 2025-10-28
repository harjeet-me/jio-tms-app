package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.Shipper;
import com.jio.tmsapp.repository.ShipperRepository;
import com.jio.tmsapp.service.ShipperService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.Shipper}.
 */
@RestController
@RequestMapping("/api/shippers")
public class ShipperResource {

    private static final Logger LOG = LoggerFactory.getLogger(ShipperResource.class);

    private static final String ENTITY_NAME = "shipper";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ShipperService shipperService;

    private final ShipperRepository shipperRepository;

    public ShipperResource(ShipperService shipperService, ShipperRepository shipperRepository) {
        this.shipperService = shipperService;
        this.shipperRepository = shipperRepository;
    }

    /**
     * {@code POST  /shippers} : Create a new shipper.
     *
     * @param shipper the shipper to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new shipper, or with status {@code 400 (Bad Request)} if the shipper has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Shipper> createShipper(@RequestBody Shipper shipper) throws URISyntaxException {
        LOG.debug("REST request to save Shipper : {}", shipper);
        if (shipper.getId() != null) {
            throw new BadRequestAlertException("A new shipper cannot already have an ID", ENTITY_NAME, "idexists");
        }
        shipper = shipperService.save(shipper);
        return ResponseEntity.created(new URI("/api/shippers/" + shipper.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, shipper.getId().toString()))
            .body(shipper);
    }

    /**
     * {@code PUT  /shippers/:id} : Updates an existing shipper.
     *
     * @param id the id of the shipper to save.
     * @param shipper the shipper to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated shipper,
     * or with status {@code 400 (Bad Request)} if the shipper is not valid,
     * or with status {@code 500 (Internal Server Error)} if the shipper couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Shipper> updateShipper(@PathVariable(value = "id", required = false) final Long id, @RequestBody Shipper shipper)
        throws URISyntaxException {
        LOG.debug("REST request to update Shipper : {}, {}", id, shipper);
        if (shipper.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, shipper.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!shipperRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        shipper = shipperService.update(shipper);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, shipper.getId().toString()))
            .body(shipper);
    }

    /**
     * {@code PATCH  /shippers/:id} : Partial updates given fields of an existing shipper, field will ignore if it is null
     *
     * @param id the id of the shipper to save.
     * @param shipper the shipper to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated shipper,
     * or with status {@code 400 (Bad Request)} if the shipper is not valid,
     * or with status {@code 404 (Not Found)} if the shipper is not found,
     * or with status {@code 500 (Internal Server Error)} if the shipper couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Shipper> partialUpdateShipper(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Shipper shipper
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Shipper partially : {}, {}", id, shipper);
        if (shipper.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, shipper.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!shipperRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Shipper> result = shipperService.partialUpdate(shipper);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, shipper.getId().toString())
        );
    }

    /**
     * {@code GET  /shippers} : get all the shippers.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of shippers in body.
     */
    @GetMapping("")
    public List<Shipper> getAllShippers() {
        LOG.debug("REST request to get all Shippers");
        return shipperService.findAll();
    }

    /**
     * {@code GET  /shippers/:id} : get the "id" shipper.
     *
     * @param id the id of the shipper to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the shipper, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Shipper> getShipper(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Shipper : {}", id);
        Optional<Shipper> shipper = shipperService.findOne(id);
        return ResponseUtil.wrapOrNotFound(shipper);
    }

    /**
     * {@code DELETE  /shippers/:id} : delete the "id" shipper.
     *
     * @param id the id of the shipper to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipper(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Shipper : {}", id);
        shipperService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
