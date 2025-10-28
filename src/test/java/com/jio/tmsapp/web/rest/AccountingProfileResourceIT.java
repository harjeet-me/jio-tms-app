package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.AccountingProfileAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.AccountingProfile;
import com.jio.tmsapp.domain.enumeration.ACCTYPE;
import com.jio.tmsapp.repository.AccountingProfileRepository;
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
 * Integration tests for the {@link AccountingProfileResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AccountingProfileResourceIT {

    private static final ACCTYPE DEFAULT_TYPE = ACCTYPE.PAYABLE;
    private static final ACCTYPE UPDATED_TYPE = ACCTYPE.RECEIVABLE;

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_COMPANY = "AAAAAAAAAA";
    private static final String UPDATED_COMPANY = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final Long DEFAULT_PHONE = 1L;
    private static final Long UPDATED_PHONE = 2L;

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final Double DEFAULT_BALANCE = 1D;
    private static final Double UPDATED_BALANCE = 2D;

    private static final Double DEFAULT_OVER_30 = 1D;
    private static final Double UPDATED_OVER_30 = 2D;

    private static final Double DEFAULT_OVER_60 = 1D;
    private static final Double UPDATED_OVER_60 = 2D;

    private static final Double DEFAULT_OVER_90 = 1D;
    private static final Double UPDATED_OVER_90 = 2D;

    private static final String DEFAULT_PROFILE = "AAAAAAAAAA";
    private static final String UPDATED_PROFILE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/accounting-profiles";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AccountingProfileRepository accountingProfileRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAccountingProfileMockMvc;

    private AccountingProfile accountingProfile;

    private AccountingProfile insertedAccountingProfile;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccountingProfile createEntity() {
        return new AccountingProfile()
            .type(DEFAULT_TYPE)
            .name(DEFAULT_NAME)
            .company(DEFAULT_COMPANY)
            .address(DEFAULT_ADDRESS)
            .phone(DEFAULT_PHONE)
            .email(DEFAULT_EMAIL)
            .balance(DEFAULT_BALANCE)
            .over30(DEFAULT_OVER_30)
            .over60(DEFAULT_OVER_60)
            .over90(DEFAULT_OVER_90)
            .profile(DEFAULT_PROFILE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AccountingProfile createUpdatedEntity() {
        return new AccountingProfile()
            .type(UPDATED_TYPE)
            .name(UPDATED_NAME)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .balance(UPDATED_BALANCE)
            .over30(UPDATED_OVER_30)
            .over60(UPDATED_OVER_60)
            .over90(UPDATED_OVER_90)
            .profile(UPDATED_PROFILE);
    }

    @BeforeEach
    void initTest() {
        accountingProfile = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAccountingProfile != null) {
            accountingProfileRepository.delete(insertedAccountingProfile);
            insertedAccountingProfile = null;
        }
    }

    @Test
    @Transactional
    void createAccountingProfile() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AccountingProfile
        var returnedAccountingProfile = om.readValue(
            restAccountingProfileMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accountingProfile)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AccountingProfile.class
        );

        // Validate the AccountingProfile in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertAccountingProfileUpdatableFieldsEquals(returnedAccountingProfile, getPersistedAccountingProfile(returnedAccountingProfile));

        insertedAccountingProfile = returnedAccountingProfile;
    }

    @Test
    @Transactional
    void createAccountingProfileWithExistingId() throws Exception {
        // Create the AccountingProfile with an existing ID
        accountingProfile.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAccountingProfileMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accountingProfile)))
            .andExpect(status().isBadRequest());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAccountingProfiles() throws Exception {
        // Initialize the database
        insertedAccountingProfile = accountingProfileRepository.saveAndFlush(accountingProfile);

        // Get all the accountingProfileList
        restAccountingProfileMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(accountingProfile.getId().intValue())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].company").value(hasItem(DEFAULT_COMPANY)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE.intValue())))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].balance").value(hasItem(DEFAULT_BALANCE)))
            .andExpect(jsonPath("$.[*].over30").value(hasItem(DEFAULT_OVER_30)))
            .andExpect(jsonPath("$.[*].over60").value(hasItem(DEFAULT_OVER_60)))
            .andExpect(jsonPath("$.[*].over90").value(hasItem(DEFAULT_OVER_90)))
            .andExpect(jsonPath("$.[*].profile").value(hasItem(DEFAULT_PROFILE)));
    }

    @Test
    @Transactional
    void getAccountingProfile() throws Exception {
        // Initialize the database
        insertedAccountingProfile = accountingProfileRepository.saveAndFlush(accountingProfile);

        // Get the accountingProfile
        restAccountingProfileMockMvc
            .perform(get(ENTITY_API_URL_ID, accountingProfile.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(accountingProfile.getId().intValue()))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE.toString()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.company").value(DEFAULT_COMPANY))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE.intValue()))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.balance").value(DEFAULT_BALANCE))
            .andExpect(jsonPath("$.over30").value(DEFAULT_OVER_30))
            .andExpect(jsonPath("$.over60").value(DEFAULT_OVER_60))
            .andExpect(jsonPath("$.over90").value(DEFAULT_OVER_90))
            .andExpect(jsonPath("$.profile").value(DEFAULT_PROFILE));
    }

    @Test
    @Transactional
    void getNonExistingAccountingProfile() throws Exception {
        // Get the accountingProfile
        restAccountingProfileMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAccountingProfile() throws Exception {
        // Initialize the database
        insertedAccountingProfile = accountingProfileRepository.saveAndFlush(accountingProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accountingProfile
        AccountingProfile updatedAccountingProfile = accountingProfileRepository.findById(accountingProfile.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAccountingProfile are not directly saved in db
        em.detach(updatedAccountingProfile);
        updatedAccountingProfile
            .type(UPDATED_TYPE)
            .name(UPDATED_NAME)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .balance(UPDATED_BALANCE)
            .over30(UPDATED_OVER_30)
            .over60(UPDATED_OVER_60)
            .over90(UPDATED_OVER_90)
            .profile(UPDATED_PROFILE);

        restAccountingProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedAccountingProfile.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedAccountingProfile))
            )
            .andExpect(status().isOk());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAccountingProfileToMatchAllProperties(updatedAccountingProfile);
    }

    @Test
    @Transactional
    void putNonExistingAccountingProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountingProfile.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccountingProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, accountingProfile.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accountingProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAccountingProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountingProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountingProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(accountingProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAccountingProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountingProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountingProfileMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(accountingProfile)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAccountingProfileWithPatch() throws Exception {
        // Initialize the database
        insertedAccountingProfile = accountingProfileRepository.saveAndFlush(accountingProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accountingProfile using partial update
        AccountingProfile partialUpdatedAccountingProfile = new AccountingProfile();
        partialUpdatedAccountingProfile.setId(accountingProfile.getId());

        partialUpdatedAccountingProfile
            .type(UPDATED_TYPE)
            .name(UPDATED_NAME)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .email(UPDATED_EMAIL)
            .balance(UPDATED_BALANCE)
            .over60(UPDATED_OVER_60)
            .over90(UPDATED_OVER_90);

        restAccountingProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccountingProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccountingProfile))
            )
            .andExpect(status().isOk());

        // Validate the AccountingProfile in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccountingProfileUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAccountingProfile, accountingProfile),
            getPersistedAccountingProfile(accountingProfile)
        );
    }

    @Test
    @Transactional
    void fullUpdateAccountingProfileWithPatch() throws Exception {
        // Initialize the database
        insertedAccountingProfile = accountingProfileRepository.saveAndFlush(accountingProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the accountingProfile using partial update
        AccountingProfile partialUpdatedAccountingProfile = new AccountingProfile();
        partialUpdatedAccountingProfile.setId(accountingProfile.getId());

        partialUpdatedAccountingProfile
            .type(UPDATED_TYPE)
            .name(UPDATED_NAME)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .balance(UPDATED_BALANCE)
            .over30(UPDATED_OVER_30)
            .over60(UPDATED_OVER_60)
            .over90(UPDATED_OVER_90)
            .profile(UPDATED_PROFILE);

        restAccountingProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAccountingProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAccountingProfile))
            )
            .andExpect(status().isOk());

        // Validate the AccountingProfile in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAccountingProfileUpdatableFieldsEquals(
            partialUpdatedAccountingProfile,
            getPersistedAccountingProfile(partialUpdatedAccountingProfile)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAccountingProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountingProfile.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAccountingProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, accountingProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accountingProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAccountingProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountingProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountingProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(accountingProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAccountingProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        accountingProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAccountingProfileMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(accountingProfile)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AccountingProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAccountingProfile() throws Exception {
        // Initialize the database
        insertedAccountingProfile = accountingProfileRepository.saveAndFlush(accountingProfile);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the accountingProfile
        restAccountingProfileMockMvc
            .perform(delete(ENTITY_API_URL_ID, accountingProfile.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return accountingProfileRepository.count();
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

    protected AccountingProfile getPersistedAccountingProfile(AccountingProfile accountingProfile) {
        return accountingProfileRepository.findById(accountingProfile.getId()).orElseThrow();
    }

    protected void assertPersistedAccountingProfileToMatchAllProperties(AccountingProfile expectedAccountingProfile) {
        assertAccountingProfileAllPropertiesEquals(expectedAccountingProfile, getPersistedAccountingProfile(expectedAccountingProfile));
    }

    protected void assertPersistedAccountingProfileToMatchUpdatableProperties(AccountingProfile expectedAccountingProfile) {
        assertAccountingProfileAllUpdatablePropertiesEquals(
            expectedAccountingProfile,
            getPersistedAccountingProfile(expectedAccountingProfile)
        );
    }
}
