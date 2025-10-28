package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.InvoiceReportAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.InvoiceReport;
import com.jio.tmsapp.repository.InvoiceReportRepository;
import com.jio.tmsapp.service.InvoiceReportService;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link InvoiceReportResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class InvoiceReportResourceIT {

    private static final Long DEFAULT_CUSTOMER = 1L;
    private static final Long UPDATED_CUSTOMER = 2L;

    private static final LocalDate DEFAULT_FROM_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FROM_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_TO_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_TO_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_REMARKS = "AAAAAAAAAA";
    private static final String UPDATED_REMARKS = "BBBBBBBBBB";

    private static final byte[] DEFAULT_INVOICE_REPORT = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_INVOICE_REPORT = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_INVOICE_REPORT_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_INVOICE_REPORT_CONTENT_TYPE = "image/png";

    private static final String ENTITY_API_URL = "/api/invoice-reports";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InvoiceReportRepository invoiceReportRepository;

    @Mock
    private InvoiceReportRepository invoiceReportRepositoryMock;

    @Mock
    private InvoiceReportService invoiceReportServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInvoiceReportMockMvc;

    private InvoiceReport invoiceReport;

    private InvoiceReport insertedInvoiceReport;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InvoiceReport createEntity() {
        return new InvoiceReport()
            .customer(DEFAULT_CUSTOMER)
            .fromDate(DEFAULT_FROM_DATE)
            .toDate(DEFAULT_TO_DATE)
            .remarks(DEFAULT_REMARKS)
            .invoiceReport(DEFAULT_INVOICE_REPORT)
            .invoiceReportContentType(DEFAULT_INVOICE_REPORT_CONTENT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InvoiceReport createUpdatedEntity() {
        return new InvoiceReport()
            .customer(UPDATED_CUSTOMER)
            .fromDate(UPDATED_FROM_DATE)
            .toDate(UPDATED_TO_DATE)
            .remarks(UPDATED_REMARKS)
            .invoiceReport(UPDATED_INVOICE_REPORT)
            .invoiceReportContentType(UPDATED_INVOICE_REPORT_CONTENT_TYPE);
    }

    @BeforeEach
    void initTest() {
        invoiceReport = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedInvoiceReport != null) {
            invoiceReportRepository.delete(insertedInvoiceReport);
            insertedInvoiceReport = null;
        }
    }

    @Test
    @Transactional
    void createInvoiceReport() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the InvoiceReport
        var returnedInvoiceReport = om.readValue(
            restInvoiceReportMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoiceReport)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InvoiceReport.class
        );

        // Validate the InvoiceReport in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertInvoiceReportUpdatableFieldsEquals(returnedInvoiceReport, getPersistedInvoiceReport(returnedInvoiceReport));

        insertedInvoiceReport = returnedInvoiceReport;
    }

    @Test
    @Transactional
    void createInvoiceReportWithExistingId() throws Exception {
        // Create the InvoiceReport with an existing ID
        invoiceReport.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInvoiceReportMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoiceReport)))
            .andExpect(status().isBadRequest());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllInvoiceReports() throws Exception {
        // Initialize the database
        insertedInvoiceReport = invoiceReportRepository.saveAndFlush(invoiceReport);

        // Get all the invoiceReportList
        restInvoiceReportMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(invoiceReport.getId().intValue())))
            .andExpect(jsonPath("$.[*].customer").value(hasItem(DEFAULT_CUSTOMER.intValue())))
            .andExpect(jsonPath("$.[*].fromDate").value(hasItem(DEFAULT_FROM_DATE.toString())))
            .andExpect(jsonPath("$.[*].toDate").value(hasItem(DEFAULT_TO_DATE.toString())))
            .andExpect(jsonPath("$.[*].remarks").value(hasItem(DEFAULT_REMARKS)))
            .andExpect(jsonPath("$.[*].invoiceReportContentType").value(hasItem(DEFAULT_INVOICE_REPORT_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].invoiceReport").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_INVOICE_REPORT))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInvoiceReportsWithEagerRelationshipsIsEnabled() throws Exception {
        when(invoiceReportServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restInvoiceReportMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(invoiceReportServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInvoiceReportsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(invoiceReportServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restInvoiceReportMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(invoiceReportRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getInvoiceReport() throws Exception {
        // Initialize the database
        insertedInvoiceReport = invoiceReportRepository.saveAndFlush(invoiceReport);

        // Get the invoiceReport
        restInvoiceReportMockMvc
            .perform(get(ENTITY_API_URL_ID, invoiceReport.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(invoiceReport.getId().intValue()))
            .andExpect(jsonPath("$.customer").value(DEFAULT_CUSTOMER.intValue()))
            .andExpect(jsonPath("$.fromDate").value(DEFAULT_FROM_DATE.toString()))
            .andExpect(jsonPath("$.toDate").value(DEFAULT_TO_DATE.toString()))
            .andExpect(jsonPath("$.remarks").value(DEFAULT_REMARKS))
            .andExpect(jsonPath("$.invoiceReportContentType").value(DEFAULT_INVOICE_REPORT_CONTENT_TYPE))
            .andExpect(jsonPath("$.invoiceReport").value(Base64.getEncoder().encodeToString(DEFAULT_INVOICE_REPORT)));
    }

    @Test
    @Transactional
    void getNonExistingInvoiceReport() throws Exception {
        // Get the invoiceReport
        restInvoiceReportMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInvoiceReport() throws Exception {
        // Initialize the database
        insertedInvoiceReport = invoiceReportRepository.saveAndFlush(invoiceReport);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoiceReport
        InvoiceReport updatedInvoiceReport = invoiceReportRepository.findById(invoiceReport.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInvoiceReport are not directly saved in db
        em.detach(updatedInvoiceReport);
        updatedInvoiceReport
            .customer(UPDATED_CUSTOMER)
            .fromDate(UPDATED_FROM_DATE)
            .toDate(UPDATED_TO_DATE)
            .remarks(UPDATED_REMARKS)
            .invoiceReport(UPDATED_INVOICE_REPORT)
            .invoiceReportContentType(UPDATED_INVOICE_REPORT_CONTENT_TYPE);

        restInvoiceReportMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedInvoiceReport.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedInvoiceReport))
            )
            .andExpect(status().isOk());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInvoiceReportToMatchAllProperties(updatedInvoiceReport);
    }

    @Test
    @Transactional
    void putNonExistingInvoiceReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceReport.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInvoiceReportMockMvc
            .perform(
                put(ENTITY_API_URL_ID, invoiceReport.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(invoiceReport))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInvoiceReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceReport.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceReportMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(invoiceReport))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInvoiceReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceReport.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceReportMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoiceReport)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInvoiceReportWithPatch() throws Exception {
        // Initialize the database
        insertedInvoiceReport = invoiceReportRepository.saveAndFlush(invoiceReport);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoiceReport using partial update
        InvoiceReport partialUpdatedInvoiceReport = new InvoiceReport();
        partialUpdatedInvoiceReport.setId(invoiceReport.getId());

        partialUpdatedInvoiceReport
            .customer(UPDATED_CUSTOMER)
            .fromDate(UPDATED_FROM_DATE)
            .invoiceReport(UPDATED_INVOICE_REPORT)
            .invoiceReportContentType(UPDATED_INVOICE_REPORT_CONTENT_TYPE);

        restInvoiceReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInvoiceReport.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInvoiceReport))
            )
            .andExpect(status().isOk());

        // Validate the InvoiceReport in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInvoiceReportUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedInvoiceReport, invoiceReport),
            getPersistedInvoiceReport(invoiceReport)
        );
    }

    @Test
    @Transactional
    void fullUpdateInvoiceReportWithPatch() throws Exception {
        // Initialize the database
        insertedInvoiceReport = invoiceReportRepository.saveAndFlush(invoiceReport);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoiceReport using partial update
        InvoiceReport partialUpdatedInvoiceReport = new InvoiceReport();
        partialUpdatedInvoiceReport.setId(invoiceReport.getId());

        partialUpdatedInvoiceReport
            .customer(UPDATED_CUSTOMER)
            .fromDate(UPDATED_FROM_DATE)
            .toDate(UPDATED_TO_DATE)
            .remarks(UPDATED_REMARKS)
            .invoiceReport(UPDATED_INVOICE_REPORT)
            .invoiceReportContentType(UPDATED_INVOICE_REPORT_CONTENT_TYPE);

        restInvoiceReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInvoiceReport.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInvoiceReport))
            )
            .andExpect(status().isOk());

        // Validate the InvoiceReport in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInvoiceReportUpdatableFieldsEquals(partialUpdatedInvoiceReport, getPersistedInvoiceReport(partialUpdatedInvoiceReport));
    }

    @Test
    @Transactional
    void patchNonExistingInvoiceReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceReport.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInvoiceReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, invoiceReport.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(invoiceReport))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInvoiceReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceReport.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(invoiceReport))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInvoiceReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceReport.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceReportMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(invoiceReport)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InvoiceReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInvoiceReport() throws Exception {
        // Initialize the database
        insertedInvoiceReport = invoiceReportRepository.saveAndFlush(invoiceReport);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the invoiceReport
        restInvoiceReportMockMvc
            .perform(delete(ENTITY_API_URL_ID, invoiceReport.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return invoiceReportRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected InvoiceReport getPersistedInvoiceReport(InvoiceReport invoiceReport) {
        return invoiceReportRepository.findById(invoiceReport.getId()).orElseThrow();
    }

    protected void assertPersistedInvoiceReportToMatchAllProperties(InvoiceReport expectedInvoiceReport) {
        assertInvoiceReportAllPropertiesEquals(expectedInvoiceReport, getPersistedInvoiceReport(expectedInvoiceReport));
    }

    protected void assertPersistedInvoiceReportToMatchUpdatableProperties(InvoiceReport expectedInvoiceReport) {
        assertInvoiceReportAllUpdatablePropertiesEquals(expectedInvoiceReport, getPersistedInvoiceReport(expectedInvoiceReport));
    }
}
