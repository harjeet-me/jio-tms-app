package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.TripStopList;
import com.jio.tmsapp.repository.TripStopListRepository;
import com.jio.tmsapp.service.TripStopListService;
import com.jio.tmsapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.jio.tmsapp.domain.TripStopList}.
 */
@RestController
@RequestMapping("/api/trip-stop-lists")
public class TripStopListResource {

    private static final Logger LOG = LoggerFactory.getLogger(TripStopListResource.class);

    private static final String ENTITY_NAME = "tripStopList";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TripStopListService tripStopListService;

    private final TripStopListRepository tripStopListRepository;

    public TripStopListResource(TripStopListService tripStopListService, TripStopListRepository tripStopListRepository) {
        this.tripStopListService = tripStopListService;
        this.tripStopListRepository = tripStopListRepository;
    }

    /**
     * {@code POST  /trip-stop-lists} : Create a new tripStopList.
     *
     * @param tripStopList the tripStopList to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tripStopList, or with status {@code 400 (Bad Request)} if the tripStopList has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TripStopList> createTripStopList(@RequestBody TripStopList tripStopList) throws URISyntaxException {
        LOG.debug("REST request to save TripStopList : {}", tripStopList);
        if (tripStopList.getId() != null) {
            throw new BadRequestAlertException("A new tripStopList cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tripStopList = tripStopListService.save(tripStopList);
        return ResponseEntity.created(new URI("/api/trip-stop-lists/" + tripStopList.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tripStopList.getId().toString()))
            .body(tripStopList);
    }

    /**
     * {@code GET  /trip-stop-lists} : get all the tripStopLists.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tripStopLists in body.
     */
    @GetMapping("")
    public List<TripStopList> getAllTripStopLists() {
        LOG.debug("REST request to get all TripStopLists");
        return tripStopListService.findAll();
    }

    /**
     * {@code GET  /trip-stop-lists/:id} : get the "id" tripStopList.
     *
     * @param id the id of the tripStopList to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tripStopList, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TripStopList> getTripStopList(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TripStopList : {}", id);
        Optional<TripStopList> tripStopList = tripStopListService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tripStopList);
    }

    /**
     * {@code DELETE  /trip-stop-lists/:id} : delete the "id" tripStopList.
     *
     * @param id the id of the tripStopList to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTripStopList(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TripStopList : {}", id);
        tripStopListService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
