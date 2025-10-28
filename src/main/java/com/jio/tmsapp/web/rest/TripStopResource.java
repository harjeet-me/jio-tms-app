package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.TripStop;
import com.jio.tmsapp.repository.TripStopRepository;
import com.jio.tmsapp.service.TripStopService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.TripStop}.
 */
@RestController
@RequestMapping("/api/trip-stops")
public class TripStopResource {

    private static final Logger LOG = LoggerFactory.getLogger(TripStopResource.class);

    private static final String ENTITY_NAME = "tripStop";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TripStopService tripStopService;

    private final TripStopRepository tripStopRepository;

    public TripStopResource(TripStopService tripStopService, TripStopRepository tripStopRepository) {
        this.tripStopService = tripStopService;
        this.tripStopRepository = tripStopRepository;
    }

    /**
     * {@code POST  /trip-stops} : Create a new tripStop.
     *
     * @param tripStop the tripStop to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tripStop, or with status {@code 400 (Bad Request)} if the tripStop has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TripStop> createTripStop(@RequestBody TripStop tripStop) throws URISyntaxException {
        LOG.debug("REST request to save TripStop : {}", tripStop);
        if (tripStop.getId() != null) {
            throw new BadRequestAlertException("A new tripStop cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tripStop = tripStopService.save(tripStop);
        return ResponseEntity.created(new URI("/api/trip-stops/" + tripStop.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tripStop.getId().toString()))
            .body(tripStop);
    }

    /**
     * {@code PUT  /trip-stops/:id} : Updates an existing tripStop.
     *
     * @param id the id of the tripStop to save.
     * @param tripStop the tripStop to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tripStop,
     * or with status {@code 400 (Bad Request)} if the tripStop is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tripStop couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TripStop> updateTripStop(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TripStop tripStop
    ) throws URISyntaxException {
        LOG.debug("REST request to update TripStop : {}, {}", id, tripStop);
        if (tripStop.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tripStop.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tripStopRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tripStop = tripStopService.update(tripStop);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tripStop.getId().toString()))
            .body(tripStop);
    }

    /**
     * {@code PATCH  /trip-stops/:id} : Partial updates given fields of an existing tripStop, field will ignore if it is null
     *
     * @param id the id of the tripStop to save.
     * @param tripStop the tripStop to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tripStop,
     * or with status {@code 400 (Bad Request)} if the tripStop is not valid,
     * or with status {@code 404 (Not Found)} if the tripStop is not found,
     * or with status {@code 500 (Internal Server Error)} if the tripStop couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TripStop> partialUpdateTripStop(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TripStop tripStop
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TripStop partially : {}, {}", id, tripStop);
        if (tripStop.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tripStop.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tripStopRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TripStop> result = tripStopService.partialUpdate(tripStop);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tripStop.getId().toString())
        );
    }

    /**
     * {@code GET  /trip-stops} : get all the tripStops.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tripStops in body.
     */
    @GetMapping("")
    public List<TripStop> getAllTripStops(@RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload) {
        LOG.debug("REST request to get all TripStops");
        return tripStopService.findAll();
    }

    /**
     * {@code GET  /trip-stops/:id} : get the "id" tripStop.
     *
     * @param id the id of the tripStop to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tripStop, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TripStop> getTripStop(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TripStop : {}", id);
        Optional<TripStop> tripStop = tripStopService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tripStop);
    }

    /**
     * {@code DELETE  /trip-stops/:id} : delete the "id" tripStop.
     *
     * @param id the id of the tripStop to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTripStop(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TripStop : {}", id);
        tripStopService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
