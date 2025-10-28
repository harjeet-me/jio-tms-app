package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.InvoiceHistoryAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.InvoiceHistory;
import com.jio.tmsapp.domain.enumeration.InvoiceStatus;
import com.jio.tmsapp.repository.InvoiceHistoryRepository;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link InvoiceHistoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class InvoiceHistoryResourceIT {

    private static final InvoiceStatus DEFAULT_STATUS = InvoiceStatus.DRAFT;
    private static final InvoiceStatus UPDATED_STATUS = InvoiceStatus.GENERATED;

    private static final String DEFAULT_COMMENT = "AAAAAAAAAA";
    private static final String UPDATED_COMMENT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/invoice-histories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InvoiceHistoryRepository invoiceHistoryRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInvoiceHistoryMockMvc;

    private InvoiceHistory invoiceHistory;

    private InvoiceHistory insertedInvoiceHistory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InvoiceHistory createEntity() {
        return new InvoiceHistory().status(DEFAULT_STATUS).comment(DEFAULT_COMMENT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InvoiceHistory createUpdatedEntity() {
        return new InvoiceHistory().status(UPDATED_STATUS).comment(UPDATED_COMMENT);
    }

    @BeforeEach
    void initTest() {
        invoiceHistory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedInvoiceHistory != null) {
            invoiceHistoryRepository.delete(insertedInvoiceHistory);
            insertedInvoiceHistory = null;
        }
    }

    @Test
    @Transactional
    void createInvoiceHistory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the InvoiceHistory
        var returnedInvoiceHistory = om.readValue(
            restInvoiceHistoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoiceHistory)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InvoiceHistory.class
        );

        // Validate the InvoiceHistory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertInvoiceHistoryUpdatableFieldsEquals(returnedInvoiceHistory, getPersistedInvoiceHistory(returnedInvoiceHistory));

        insertedInvoiceHistory = returnedInvoiceHistory;
    }

    @Test
    @Transactional
    void createInvoiceHistoryWithExistingId() throws Exception {
        // Create the InvoiceHistory with an existing ID
        invoiceHistory.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInvoiceHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoiceHistory)))
            .andExpect(status().isBadRequest());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllInvoiceHistories() throws Exception {
        // Initialize the database
        insertedInvoiceHistory = invoiceHistoryRepository.saveAndFlush(invoiceHistory);

        // Get all the invoiceHistoryList
        restInvoiceHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(invoiceHistory.getId().intValue())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].comment").value(hasItem(DEFAULT_COMMENT)));
    }

    @Test
    @Transactional
    void getInvoiceHistory() throws Exception {
        // Initialize the database
        insertedInvoiceHistory = invoiceHistoryRepository.saveAndFlush(invoiceHistory);

        // Get the invoiceHistory
        restInvoiceHistoryMockMvc
            .perform(get(ENTITY_API_URL_ID, invoiceHistory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(invoiceHistory.getId().intValue()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.comment").value(DEFAULT_COMMENT));
    }

    @Test
    @Transactional
    void getNonExistingInvoiceHistory() throws Exception {
        // Get the invoiceHistory
        restInvoiceHistoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInvoiceHistory() throws Exception {
        // Initialize the database
        insertedInvoiceHistory = invoiceHistoryRepository.saveAndFlush(invoiceHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoiceHistory
        InvoiceHistory updatedInvoiceHistory = invoiceHistoryRepository.findById(invoiceHistory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInvoiceHistory are not directly saved in db
        em.detach(updatedInvoiceHistory);
        updatedInvoiceHistory.status(UPDATED_STATUS).comment(UPDATED_COMMENT);

        restInvoiceHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedInvoiceHistory.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedInvoiceHistory))
            )
            .andExpect(status().isOk());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInvoiceHistoryToMatchAllProperties(updatedInvoiceHistory);
    }

    @Test
    @Transactional
    void putNonExistingInvoiceHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceHistory.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInvoiceHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, invoiceHistory.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(invoiceHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInvoiceHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(invoiceHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInvoiceHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceHistoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoiceHistory)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInvoiceHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedInvoiceHistory = invoiceHistoryRepository.saveAndFlush(invoiceHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoiceHistory using partial update
        InvoiceHistory partialUpdatedInvoiceHistory = new InvoiceHistory();
        partialUpdatedInvoiceHistory.setId(invoiceHistory.getId());

        partialUpdatedInvoiceHistory.status(UPDATED_STATUS);

        restInvoiceHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInvoiceHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInvoiceHistory))
            )
            .andExpect(status().isOk());

        // Validate the InvoiceHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInvoiceHistoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedInvoiceHistory, invoiceHistory),
            getPersistedInvoiceHistory(invoiceHistory)
        );
    }

    @Test
    @Transactional
    void fullUpdateInvoiceHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedInvoiceHistory = invoiceHistoryRepository.saveAndFlush(invoiceHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoiceHistory using partial update
        InvoiceHistory partialUpdatedInvoiceHistory = new InvoiceHistory();
        partialUpdatedInvoiceHistory.setId(invoiceHistory.getId());

        partialUpdatedInvoiceHistory.status(UPDATED_STATUS).comment(UPDATED_COMMENT);

        restInvoiceHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInvoiceHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInvoiceHistory))
            )
            .andExpect(status().isOk());

        // Validate the InvoiceHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInvoiceHistoryUpdatableFieldsEquals(partialUpdatedInvoiceHistory, getPersistedInvoiceHistory(partialUpdatedInvoiceHistory));
    }

    @Test
    @Transactional
    void patchNonExistingInvoiceHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceHistory.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInvoiceHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, invoiceHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(invoiceHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInvoiceHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(invoiceHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInvoiceHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoiceHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceHistoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(invoiceHistory)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InvoiceHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInvoiceHistory() throws Exception {
        // Initialize the database
        insertedInvoiceHistory = invoiceHistoryRepository.saveAndFlush(invoiceHistory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the invoiceHistory
        restInvoiceHistoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, invoiceHistory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return invoiceHistoryRepository.count();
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

    protected InvoiceHistory getPersistedInvoiceHistory(InvoiceHistory invoiceHistory) {
        return invoiceHistoryRepository.findById(invoiceHistory.getId()).orElseThrow();
    }

    protected void assertPersistedInvoiceHistoryToMatchAllProperties(InvoiceHistory expectedInvoiceHistory) {
        assertInvoiceHistoryAllPropertiesEquals(expectedInvoiceHistory, getPersistedInvoiceHistory(expectedInvoiceHistory));
    }

    protected void assertPersistedInvoiceHistoryToMatchUpdatableProperties(InvoiceHistory expectedInvoiceHistory) {
        assertInvoiceHistoryAllUpdatablePropertiesEquals(expectedInvoiceHistory, getPersistedInvoiceHistory(expectedInvoiceHistory));
    }
}
