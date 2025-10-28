package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.InvoiceReport;
import com.jio.tmsapp.repository.InvoiceReportRepository;
import com.jio.tmsapp.service.InvoiceReportService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.InvoiceReport}.
 */
@RestController
@RequestMapping("/api/invoice-reports")
public class InvoiceReportResource {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceReportResource.class);

    private static final String ENTITY_NAME = "invoiceReport";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final InvoiceReportService invoiceReportService;

    private final InvoiceReportRepository invoiceReportRepository;

    public InvoiceReportResource(InvoiceReportService invoiceReportService, InvoiceReportRepository invoiceReportRepository) {
        this.invoiceReportService = invoiceReportService;
        this.invoiceReportRepository = invoiceReportRepository;
    }

    /**
     * {@code POST  /invoice-reports} : Create a new invoiceReport.
     *
     * @param invoiceReport the invoiceReport to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new invoiceReport, or with status {@code 400 (Bad Request)} if the invoiceReport has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<InvoiceReport> createInvoiceReport(@RequestBody InvoiceReport invoiceReport) throws URISyntaxException {
        LOG.debug("REST request to save InvoiceReport : {}", invoiceReport);
        if (invoiceReport.getId() != null) {
            throw new BadRequestAlertException("A new invoiceReport cannot already have an ID", ENTITY_NAME, "idexists");
        }
        invoiceReport = invoiceReportService.save(invoiceReport);
        return ResponseEntity.created(new URI("/api/invoice-reports/" + invoiceReport.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, invoiceReport.getId().toString()))
            .body(invoiceReport);
    }

    /**
     * {@code PUT  /invoice-reports/:id} : Updates an existing invoiceReport.
     *
     * @param id the id of the invoiceReport to save.
     * @param invoiceReport the invoiceReport to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated invoiceReport,
     * or with status {@code 400 (Bad Request)} if the invoiceReport is not valid,
     * or with status {@code 500 (Internal Server Error)} if the invoiceReport couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InvoiceReport> updateInvoiceReport(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InvoiceReport invoiceReport
    ) throws URISyntaxException {
        LOG.debug("REST request to update InvoiceReport : {}, {}", id, invoiceReport);
        if (invoiceReport.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, invoiceReport.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!invoiceReportRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        invoiceReport = invoiceReportService.update(invoiceReport);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, invoiceReport.getId().toString()))
            .body(invoiceReport);
    }

    /**
     * {@code PATCH  /invoice-reports/:id} : Partial updates given fields of an existing invoiceReport, field will ignore if it is null
     *
     * @param id the id of the invoiceReport to save.
     * @param invoiceReport the invoiceReport to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated invoiceReport,
     * or with status {@code 400 (Bad Request)} if the invoiceReport is not valid,
     * or with status {@code 404 (Not Found)} if the invoiceReport is not found,
     * or with status {@code 500 (Internal Server Error)} if the invoiceReport couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<InvoiceReport> partialUpdateInvoiceReport(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InvoiceReport invoiceReport
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update InvoiceReport partially : {}, {}", id, invoiceReport);
        if (invoiceReport.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, invoiceReport.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!invoiceReportRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<InvoiceReport> result = invoiceReportService.partialUpdate(invoiceReport);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, invoiceReport.getId().toString())
        );
    }

    /**
     * {@code GET  /invoice-reports} : get all the invoiceReports.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of invoiceReports in body.
     */
    @GetMapping("")
    public List<InvoiceReport> getAllInvoiceReports(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all InvoiceReports");
        return invoiceReportService.findAll();
    }

    /**
     * {@code GET  /invoice-reports/:id} : get the "id" invoiceReport.
     *
     * @param id the id of the invoiceReport to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the invoiceReport, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InvoiceReport> getInvoiceReport(@PathVariable("id") Long id) {
        LOG.debug("REST request to get InvoiceReport : {}", id);
        Optional<InvoiceReport> invoiceReport = invoiceReportService.findOne(id);
        return ResponseUtil.wrapOrNotFound(invoiceReport);
    }

    /**
     * {@code DELETE  /invoice-reports/:id} : delete the "id" invoiceReport.
     *
     * @param id the id of the invoiceReport to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoiceReport(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete InvoiceReport : {}", id);
        invoiceReportService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
