package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.AccountHistoryAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.AccountHistory;
import com.jio.tmsapp.repository.AccountHistoryRepository;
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
 * Integration tests for the {@link AccountHistoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AccountHistoryResourceIT {

    private static final String DEFAULT_ENITY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ENITY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_ENTITY_LINK = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_LINK = "BBBBBBBBBB";

    private static final String DEFAULT_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_ACTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/account-histories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AccountHistoryRepository accountHistoryRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAccountHistoryMockMvc;

    private AccountHistory accountHistory;

    private AccountHistory insertedAccountHistory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccountHistory createEntity() {
        return new AccountHistory().enityName(DEFAULT_ENITY_NAME).entityLink(DEFAULT_ENTITY_LINK).action(DEFAULT_ACTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccountHistory createUpdatedEntity() {
        return new AccountHistory().enityName(UPDATED_ENITY_NAME).entityLink(UPDATED_ENTITY_LINK).action(UPDATED_ACTION);
    }

    @BeforeEach
    void initTest() {
        accountHistory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAccountHistory != null) {
            accountHistoryRepository.delete(insertedAccountHistory);
            insertedAccountHistory = null;
        }
    }

    @Test
    @Transactional
    void createAccountHistory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AccountHistory
        var returnedAccountHistory = om.readValue(
            restAccountHistoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accountHistory)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AccountHistory.class
        );

        // Validate the AccountHistory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertAccountHistoryUpdatableFieldsEquals(returnedAccountHistory, getPersistedAccountHistory(returnedAccountHistory));

        insertedAccountHistory = returnedAccountHistory;
    }

    @Test
    @Transactional
    void createAccountHistoryWithExistingId() throws Exception {
        // Create the AccountHistory with an existing ID
        accountHistory.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAccountHistoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accountHistory)))
            .andExpect(status().isBadRequest());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAccountHistories() throws Exception {
        // Initialize the database
        insertedAccountHistory = accountHistoryRepository.saveAndFlush(accountHistory);

        // Get all the accountHistoryList
        restAccountHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(accountHistory.getId().intValue())))
            .andExpect(jsonPath("$.[*].enityName").value(hasItem(DEFAULT_ENITY_NAME)))
            .andExpect(jsonPath("$.[*].entityLink").value(hasItem(DEFAULT_ENTITY_LINK)))
            .andExpect(jsonPath("$.[*].action").value(hasItem(DEFAULT_ACTION)));
    }

    @Test
    @Transactional
    void getAccountHistory() throws Exception {
        // Initialize the database
        insertedAccountHistory = accountHistoryRepository.saveAndFlush(accountHistory);

        // Get the accountHistory
        restAccountHistoryMockMvc
            .perform(get(ENTITY_API_URL_ID, accountHistory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(accountHistory.getId().intValue()))
            .andExpect(jsonPath("$.enityName").value(DEFAULT_ENITY_NAME))
            .andExpect(jsonPath("$.entityLink").value(DEFAULT_ENTITY_LINK))
            .andExpect(jsonPath("$.action").value(DEFAULT_ACTION));
    }

    @Test
    @Transactional
    void getNonExistingAccountHistory() throws Exception {
        // Get the accountHistory
        restAccountHistoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAccountHistory() throws Exception {
        // Initialize the database
        insertedAccountHistory = accountHistoryRepository.saveAndFlush(accountHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accountHistory
        AccountHistory updatedAccountHistory = accountHistoryRepository.findById(accountHistory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAccountHistory are not directly saved in db
        em.detach(updatedAccountHistory);
        updatedAccountHistory.enityName(UPDATED_ENITY_NAME).entityLink(UPDATED_ENTITY_LINK).action(UPDATED_ACTION);

        restAccountHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedAccountHistory.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedAccountHistory))
            )
            .andExpect(status().isOk());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAccountHistoryToMatchAllProperties(updatedAccountHistory);
    }

    @Test
    @Transactional
    void putNonExistingAccountHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountHistory.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccountHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, accountHistory.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accountHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAccountHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accountHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAccountHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountHistoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accountHistory)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAccountHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedAccountHistory = accountHistoryRepository.saveAndFlush(accountHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accountHistory using partial update
        AccountHistory partialUpdatedAccountHistory = new AccountHistory();
        partialUpdatedAccountHistory.setId(accountHistory.getId());

        partialUpdatedAccountHistory.enityName(UPDATED_ENITY_NAME).entityLink(UPDATED_ENTITY_LINK).action(UPDATED_ACTION);

        restAccountHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccountHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccountHistory))
            )
            .andExpect(status().isOk());

        // Validate the AccountHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccountHistoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAccountHistory, accountHistory),
            getPersistedAccountHistory(accountHistory)
        );
    }

    @Test
    @Transactional
    void fullUpdateAccountHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedAccountHistory = accountHistoryRepository.saveAndFlush(accountHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accountHistory using partial update
        AccountHistory partialUpdatedAccountHistory = new AccountHistory();
        partialUpdatedAccountHistory.setId(accountHistory.getId());

        partialUpdatedAccountHistory.enityName(UPDATED_ENITY_NAME).entityLink(UPDATED_ENTITY_LINK).action(UPDATED_ACTION);

        restAccountHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccountHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccountHistory))
            )
            .andExpect(status().isOk());

        // Validate the AccountHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccountHistoryUpdatableFieldsEquals(partialUpdatedAccountHistory, getPersistedAccountHistory(partialUpdatedAccountHistory));
    }

    @Test
    @Transactional
    void patchNonExistingAccountHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountHistory.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccountHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, accountHistory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accountHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAccountHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accountHistory))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAccountHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountHistory.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountHistoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(accountHistory)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccountHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAccountHistory() throws Exception {
        // Initialize the database
        insertedAccountHistory = accountHistoryRepository.saveAndFlush(accountHistory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the accountHistory
        restAccountHistoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, accountHistory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return accountHistoryRepository.count();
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

    protected AccountHistory getPersistedAccountHistory(AccountHistory accountHistory) {
        return accountHistoryRepository.findById(accountHistory.getId()).orElseThrow();
    }

    protected void assertPersistedAccountHistoryToMatchAllProperties(AccountHistory expectedAccountHistory) {
        assertAccountHistoryAllPropertiesEquals(expectedAccountHistory, getPersistedAccountHistory(expectedAccountHistory));
    }

    protected void assertPersistedAccountHistoryToMatchUpdatableProperties(AccountHistory expectedAccountHistory) {
        assertAccountHistoryAllUpdatablePropertiesEquals(expectedAccountHistory, getPersistedAccountHistory(expectedAccountHistory));
    }
}
