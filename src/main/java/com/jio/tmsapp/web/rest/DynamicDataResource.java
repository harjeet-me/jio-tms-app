package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.DynamicData;
import com.jio.tmsapp.repository.DynamicDataRepository;
import com.jio.tmsapp.service.DynamicDataService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.DynamicData}.
 */
@RestController
@RequestMapping("/api/dynamic-data")
public class DynamicDataResource {

    private static final Logger LOG = LoggerFactory.getLogger(DynamicDataResource.class);

    private static final String ENTITY_NAME = "dynamicData";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DynamicDataService dynamicDataService;

    private final DynamicDataRepository dynamicDataRepository;

    public DynamicDataResource(DynamicDataService dynamicDataService, DynamicDataRepository dynamicDataRepository) {
        this.dynamicDataService = dynamicDataService;
        this.dynamicDataRepository = dynamicDataRepository;
    }

    /**
     * {@code POST  /dynamic-data} : Create a new dynamicData.
     *
     * @param dynamicData the dynamicData to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dynamicData, or with status {@code 400 (Bad Request)} if the dynamicData has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DynamicData> createDynamicData(@RequestBody DynamicData dynamicData) throws URISyntaxException {
        LOG.debug("REST request to save DynamicData : {}", dynamicData);
        if (dynamicData.getId() != null) {
            throw new BadRequestAlertException("A new dynamicData cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dynamicData = dynamicDataService.save(dynamicData);
        return ResponseEntity.created(new URI("/api/dynamic-data/" + dynamicData.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dynamicData.getId().toString()))
            .body(dynamicData);
    }

    /**
     * {@code PUT  /dynamic-data/:id} : Updates an existing dynamicData.
     *
     * @param id the id of the dynamicData to save.
     * @param dynamicData the dynamicData to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dynamicData,
     * or with status {@code 400 (Bad Request)} if the dynamicData is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dynamicData couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DynamicData> updateDynamicData(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DynamicData dynamicData
    ) throws URISyntaxException {
        LOG.debug("REST request to update DynamicData : {}, {}", id, dynamicData);
        if (dynamicData.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dynamicData.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dynamicDataRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dynamicData = dynamicDataService.update(dynamicData);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dynamicData.getId().toString()))
            .body(dynamicData);
    }

    /**
     * {@code PATCH  /dynamic-data/:id} : Partial updates given fields of an existing dynamicData, field will ignore if it is null
     *
     * @param id the id of the dynamicData to save.
     * @param dynamicData the dynamicData to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dynamicData,
     * or with status {@code 400 (Bad Request)} if the dynamicData is not valid,
     * or with status {@code 404 (Not Found)} if the dynamicData is not found,
     * or with status {@code 500 (Internal Server Error)} if the dynamicData couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DynamicData> partialUpdateDynamicData(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DynamicData dynamicData
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DynamicData partially : {}, {}", id, dynamicData);
        if (dynamicData.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dynamicData.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dynamicDataRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DynamicData> result = dynamicDataService.partialUpdate(dynamicData);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dynamicData.getId().toString())
        );
    }

    /**
     * {@code GET  /dynamic-data} : get all the dynamicData.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of dynamicData in body.
     */
    @GetMapping("")
    public List<DynamicData> getAllDynamicData(@RequestParam(name = "filter", required = false) String filter) {
        if ("fileenvelope-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where fileEnvelope is null");
            return dynamicDataService.findAllWhereFileEnvelopeIsNull();
        }

        if ("filesystem-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where fileSystem is null");
            return dynamicDataService.findAllWhereFileSystemIsNull();
        }

        if ("email-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where email is null");
            return dynamicDataService.findAllWhereEmailIsNull();
        }

        if ("conversation-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where conversation is null");
            return dynamicDataService.findAllWhereConversationIsNull();
        }

        if ("companyprofile-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where companyProfile is null");
            return dynamicDataService.findAllWhereCompanyProfileIsNull();
        }

        if ("customer-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where customer is null");
            return dynamicDataService.findAllWhereCustomerIsNull();
        }

        if ("trip-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where trip is null");
            return dynamicDataService.findAllWhereTripIsNull();
        }

        if ("invoice-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where invoice is null");
            return dynamicDataService.findAllWhereInvoiceIsNull();
        }

        if ("payment-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where payment is null");
            return dynamicDataService.findAllWherePaymentIsNull();
        }

        if ("invoiceitem-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where invoiceItem is null");
            return dynamicDataService.findAllWhereInvoiceItemIsNull();
        }

        if ("productitem-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where productItem is null");
            return dynamicDataService.findAllWhereProductItemIsNull();
        }

        if ("accountingprofile-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where accountingProfile is null");
            return dynamicDataService.findAllWhereAccountingProfileIsNull();
        }

        if ("transaction-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where transaction is null");
            return dynamicDataService.findAllWhereTransactionIsNull();
        }

        if ("tripstop-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where tripStop is null");
            return dynamicDataService.findAllWhereTripStopIsNull();
        }

        if ("equipment-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where equipment is null");
            return dynamicDataService.findAllWhereEquipmentIsNull();
        }

        if ("insurance-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where insurance is null");
            return dynamicDataService.findAllWhereInsuranceIsNull();
        }

        if ("contactlist-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where contactList is null");
            return dynamicDataService.findAllWhereContactListIsNull();
        }

        if ("contact-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where contact is null");
            return dynamicDataService.findAllWhereContactIsNull();
        }

        if ("driver-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where driver is null");
            return dynamicDataService.findAllWhereDriverIsNull();
        }

        if ("carrier-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where carrier is null");
            return dynamicDataService.findAllWhereCarrierIsNull();
        }

        if ("location-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where location is null");
            return dynamicDataService.findAllWhereLocationIsNull();
        }

        if ("shipper-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where shipper is null");
            return dynamicDataService.findAllWhereShipperIsNull();
        }

        if ("consignee-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where consignee is null");
            return dynamicDataService.findAllWhereConsigneeIsNull();
        }

        if ("report-is-null".equals(filter)) {
            LOG.debug("REST request to get all DynamicDatas where report is null");
            return dynamicDataService.findAllWhereReportIsNull();
        }
        LOG.debug("REST request to get all DynamicData");
        return dynamicDataService.findAll();
    }

    /**
     * {@code GET  /dynamic-data/:id} : get the "id" dynamicData.
     *
     * @param id the id of the dynamicData to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dynamicData, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DynamicData> getDynamicData(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DynamicData : {}", id);
        Optional<DynamicData> dynamicData = dynamicDataService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dynamicData);
    }

    /**
     * {@code DELETE  /dynamic-data/:id} : delete the "id" dynamicData.
     *
     * @param id the id of the dynamicData to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDynamicData(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DynamicData : {}", id);
        dynamicDataService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
