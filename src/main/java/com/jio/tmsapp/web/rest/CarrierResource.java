package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.Carrier;
import com.jio.tmsapp.repository.CarrierRepository;
import com.jio.tmsapp.service.CarrierService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.Carrier}.
 */
@RestController
@RequestMapping("/api/carriers")
public class CarrierResource {

    private static final Logger LOG = LoggerFactory.getLogger(CarrierResource.class);

    private static final String ENTITY_NAME = "carrier";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CarrierService carrierService;

    private final CarrierRepository carrierRepository;

    public CarrierResource(CarrierService carrierService, CarrierRepository carrierRepository) {
        this.carrierService = carrierService;
        this.carrierRepository = carrierRepository;
    }

    /**
     * {@code POST  /carriers} : Create a new carrier.
     *
     * @param carrier the carrier to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new carrier, or with status {@code 400 (Bad Request)} if the carrier has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Carrier> createCarrier(@RequestBody Carrier carrier) throws URISyntaxException {
        LOG.debug("REST request to save Carrier : {}", carrier);
        if (carrier.getId() != null) {
            throw new BadRequestAlertException("A new carrier cannot already have an ID", ENTITY_NAME, "idexists");
        }
        carrier = carrierService.save(carrier);
        return ResponseEntity.created(new URI("/api/carriers/" + carrier.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, carrier.getId().toString()))
            .body(carrier);
    }

    /**
     * {@code PUT  /carriers/:id} : Updates an existing carrier.
     *
     * @param id the id of the carrier to save.
     * @param carrier the carrier to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated carrier,
     * or with status {@code 400 (Bad Request)} if the carrier is not valid,
     * or with status {@code 500 (Internal Server Error)} if the carrier couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Carrier> updateCarrier(@PathVariable(value = "id", required = false) final Long id, @RequestBody Carrier carrier)
        throws URISyntaxException {
        LOG.debug("REST request to update Carrier : {}, {}", id, carrier);
        if (carrier.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, carrier.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!carrierRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        carrier = carrierService.update(carrier);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, carrier.getId().toString()))
            .body(carrier);
    }

    /**
     * {@code PATCH  /carriers/:id} : Partial updates given fields of an existing carrier, field will ignore if it is null
     *
     * @param id the id of the carrier to save.
     * @param carrier the carrier to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated carrier,
     * or with status {@code 400 (Bad Request)} if the carrier is not valid,
     * or with status {@code 404 (Not Found)} if the carrier is not found,
     * or with status {@code 500 (Internal Server Error)} if the carrier couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Carrier> partialUpdateCarrier(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Carrier carrier
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Carrier partially : {}, {}", id, carrier);
        if (carrier.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, carrier.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!carrierRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Carrier> result = carrierService.partialUpdate(carrier);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, carrier.getId().toString())
        );
    }

    /**
     * {@code GET  /carriers} : get all the carriers.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of carriers in body.
     */
    @GetMapping("")
    public List<Carrier> getAllCarriers() {
        LOG.debug("REST request to get all Carriers");
        return carrierService.findAll();
    }

    /**
     * {@code GET  /carriers/:id} : get the "id" carrier.
     *
     * @param id the id of the carrier to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the carrier, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Carrier> getCarrier(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Carrier : {}", id);
        Optional<Carrier> carrier = carrierService.findOne(id);
        return ResponseUtil.wrapOrNotFound(carrier);
    }

    /**
     * {@code DELETE  /carriers/:id} : delete the "id" carrier.
     *
     * @param id the id of the carrier to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarrier(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Carrier : {}", id);
        carrierService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
