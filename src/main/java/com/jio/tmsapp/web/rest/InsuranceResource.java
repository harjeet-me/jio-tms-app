package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.Insurance;
import com.jio.tmsapp.repository.InsuranceRepository;
import com.jio.tmsapp.service.InsuranceService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.Insurance}.
 */
@RestController
@RequestMapping("/api/insurances")
public class InsuranceResource {

    private static final Logger LOG = LoggerFactory.getLogger(InsuranceResource.class);

    private static final String ENTITY_NAME = "insurance";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final InsuranceService insuranceService;

    private final InsuranceRepository insuranceRepository;

    public InsuranceResource(InsuranceService insuranceService, InsuranceRepository insuranceRepository) {
        this.insuranceService = insuranceService;
        this.insuranceRepository = insuranceRepository;
    }

    /**
     * {@code POST  /insurances} : Create a new insurance.
     *
     * @param insurance the insurance to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new insurance, or with status {@code 400 (Bad Request)} if the insurance has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Insurance> createInsurance(@RequestBody Insurance insurance) throws URISyntaxException {
        LOG.debug("REST request to save Insurance : {}", insurance);
        if (insurance.getId() != null) {
            throw new BadRequestAlertException("A new insurance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        insurance = insuranceService.save(insurance);
        return ResponseEntity.created(new URI("/api/insurances/" + insurance.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, insurance.getId().toString()))
            .body(insurance);
    }

    /**
     * {@code PUT  /insurances/:id} : Updates an existing insurance.
     *
     * @param id the id of the insurance to save.
     * @param insurance the insurance to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated insurance,
     * or with status {@code 400 (Bad Request)} if the insurance is not valid,
     * or with status {@code 500 (Internal Server Error)} if the insurance couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Insurance> updateInsurance(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Insurance insurance
    ) throws URISyntaxException {
        LOG.debug("REST request to update Insurance : {}, {}", id, insurance);
        if (insurance.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, insurance.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!insuranceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        insurance = insuranceService.update(insurance);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, insurance.getId().toString()))
            .body(insurance);
    }

    /**
     * {@code PATCH  /insurances/:id} : Partial updates given fields of an existing insurance, field will ignore if it is null
     *
     * @param id the id of the insurance to save.
     * @param insurance the insurance to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated insurance,
     * or with status {@code 400 (Bad Request)} if the insurance is not valid,
     * or with status {@code 404 (Not Found)} if the insurance is not found,
     * or with status {@code 500 (Internal Server Error)} if the insurance couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Insurance> partialUpdateInsurance(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Insurance insurance
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Insurance partially : {}, {}", id, insurance);
        if (insurance.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, insurance.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!insuranceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Insurance> result = insuranceService.partialUpdate(insurance);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, insurance.getId().toString())
        );
    }

    /**
     * {@code GET  /insurances} : get all the insurances.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of insurances in body.
     */
    @GetMapping("")
    public List<Insurance> getAllInsurances(@RequestParam(name = "filter", required = false) String filter) {
        if ("equipment-is-null".equals(filter)) {
            LOG.debug("REST request to get all Insurances where equipment is null");
            return insuranceService.findAllWhereEquipmentIsNull();
        }

        if ("carrier-is-null".equals(filter)) {
            LOG.debug("REST request to get all Insurances where carrier is null");
            return insuranceService.findAllWhereCarrierIsNull();
        }
        LOG.debug("REST request to get all Insurances");
        return insuranceService.findAll();
    }

    /**
     * {@code GET  /insurances/:id} : get the "id" insurance.
     *
     * @param id the id of the insurance to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the insurance, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Insurance> getInsurance(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Insurance : {}", id);
        Optional<Insurance> insurance = insuranceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(insurance);
    }

    /**
     * {@code DELETE  /insurances/:id} : delete the "id" insurance.
     *
     * @param id the id of the insurance to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInsurance(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Insurance : {}", id);
        insuranceService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
