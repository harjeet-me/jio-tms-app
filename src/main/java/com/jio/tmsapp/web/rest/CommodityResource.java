package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.Commodity;
import com.jio.tmsapp.repository.CommodityRepository;
import com.jio.tmsapp.service.CommodityService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.Commodity}.
 */
@RestController
@RequestMapping("/api/commodities")
public class CommodityResource {

    private static final Logger LOG = LoggerFactory.getLogger(CommodityResource.class);

    private static final String ENTITY_NAME = "commodity";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CommodityService commodityService;

    private final CommodityRepository commodityRepository;

    public CommodityResource(CommodityService commodityService, CommodityRepository commodityRepository) {
        this.commodityService = commodityService;
        this.commodityRepository = commodityRepository;
    }

    /**
     * {@code POST  /commodities} : Create a new commodity.
     *
     * @param commodity the commodity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new commodity, or with status {@code 400 (Bad Request)} if the commodity has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Commodity> createCommodity(@RequestBody Commodity commodity) throws URISyntaxException {
        LOG.debug("REST request to save Commodity : {}", commodity);
        if (commodity.getId() != null) {
            throw new BadRequestAlertException("A new commodity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        commodity = commodityService.save(commodity);
        return ResponseEntity.created(new URI("/api/commodities/" + commodity.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, commodity.getId().toString()))
            .body(commodity);
    }

    /**
     * {@code PUT  /commodities/:id} : Updates an existing commodity.
     *
     * @param id the id of the commodity to save.
     * @param commodity the commodity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated commodity,
     * or with status {@code 400 (Bad Request)} if the commodity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the commodity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Commodity> updateCommodity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Commodity commodity
    ) throws URISyntaxException {
        LOG.debug("REST request to update Commodity : {}, {}", id, commodity);
        if (commodity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, commodity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!commodityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        commodity = commodityService.update(commodity);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, commodity.getId().toString()))
            .body(commodity);
    }

    /**
     * {@code PATCH  /commodities/:id} : Partial updates given fields of an existing commodity, field will ignore if it is null
     *
     * @param id the id of the commodity to save.
     * @param commodity the commodity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated commodity,
     * or with status {@code 400 (Bad Request)} if the commodity is not valid,
     * or with status {@code 404 (Not Found)} if the commodity is not found,
     * or with status {@code 500 (Internal Server Error)} if the commodity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Commodity> partialUpdateCommodity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Commodity commodity
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Commodity partially : {}, {}", id, commodity);
        if (commodity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, commodity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!commodityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Commodity> result = commodityService.partialUpdate(commodity);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, commodity.getId().toString())
        );
    }

    /**
     * {@code GET  /commodities} : get all the commodities.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of commodities in body.
     */
    @GetMapping("")
    public List<Commodity> getAllCommodities(@RequestParam(name = "filter", required = false) String filter) {
        if ("trip-is-null".equals(filter)) {
            LOG.debug("REST request to get all Commoditys where trip is null");
            return commodityService.findAllWhereTripIsNull();
        }
        LOG.debug("REST request to get all Commodities");
        return commodityService.findAll();
    }

    /**
     * {@code GET  /commodities/:id} : get the "id" commodity.
     *
     * @param id the id of the commodity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the commodity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Commodity> getCommodity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Commodity : {}", id);
        Optional<Commodity> commodity = commodityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(commodity);
    }

    /**
     * {@code DELETE  /commodities/:id} : delete the "id" commodity.
     *
     * @param id the id of the commodity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommodity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Commodity : {}", id);
        commodityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
