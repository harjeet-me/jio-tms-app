package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.CompanyProfileAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.CompanyProfile;
import com.jio.tmsapp.domain.enumeration.CURRENCY;
import com.jio.tmsapp.domain.enumeration.CountryEnum;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import com.jio.tmsapp.repository.CompanyProfileRepository;
import jakarta.persistence.EntityManager;
import java.util.Base64;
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
 * Integration tests for the {@link CompanyProfileResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CompanyProfileResourceIT {

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_COMPANY = "AAAAAAAAAA";
    private static final String UPDATED_COMPANY = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_STREET_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_STREET_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_CITY = "AAAAAAAAAA";
    private static final String UPDATED_CITY = "BBBBBBBBBB";

    private static final String DEFAULT_STATE_PROVINCE = "AAAAAAAAAA";
    private static final String UPDATED_STATE_PROVINCE = "BBBBBBBBBB";

    private static final CountryEnum DEFAULT_COUNTRY = CountryEnum.USA;
    private static final CountryEnum UPDATED_COUNTRY = CountryEnum.CANADA;

    private static final String DEFAULT_POSTAL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_POSTAL_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_WEBSITE = "AAAAAAAAAA";
    private static final String UPDATED_WEBSITE = "BBBBBBBBBB";

    private static final Long DEFAULT_PHONE_NUMBER = 1L;
    private static final Long UPDATED_PHONE_NUMBER = 2L;

    private static final String DEFAULT_DOT = "AAAAAAAAAA";
    private static final String UPDATED_DOT = "BBBBBBBBBB";

    private static final Long DEFAULT_MC = 1L;
    private static final Long UPDATED_MC = 2L;

    private static final byte[] DEFAULT_COMPANY_LOGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_COMPANY_LOGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_COMPANY_LOGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_COMPANY_LOGO_CONTENT_TYPE = "image/png";

    private static final ToggleStatus DEFAULT_PROFILE_STATUS = ToggleStatus.ACTIVE;
    private static final ToggleStatus UPDATED_PROFILE_STATUS = ToggleStatus.INACTIVE;

    private static final CURRENCY DEFAULT_PREFFRED_CURRENCY = CURRENCY.USD;
    private static final CURRENCY UPDATED_PREFFRED_CURRENCY = CURRENCY.CAD;

    private static final String ENTITY_API_URL = "/api/company-profiles";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CompanyProfileRepository companyProfileRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCompanyProfileMockMvc;

    private CompanyProfile companyProfile;

    private CompanyProfile insertedCompanyProfile;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CompanyProfile createEntity() {
        return new CompanyProfile()
            .active(DEFAULT_ACTIVE)
            .company(DEFAULT_COMPANY)
            .address(DEFAULT_ADDRESS)
            .streetAddress(DEFAULT_STREET_ADDRESS)
            .city(DEFAULT_CITY)
            .stateProvince(DEFAULT_STATE_PROVINCE)
            .country(DEFAULT_COUNTRY)
            .postalCode(DEFAULT_POSTAL_CODE)
            .email(DEFAULT_EMAIL)
            .website(DEFAULT_WEBSITE)
            .phoneNumber(DEFAULT_PHONE_NUMBER)
            .dot(DEFAULT_DOT)
            .mc(DEFAULT_MC)
            .companyLogo(DEFAULT_COMPANY_LOGO)
            .companyLogoContentType(DEFAULT_COMPANY_LOGO_CONTENT_TYPE)
            .profileStatus(DEFAULT_PROFILE_STATUS)
            .preffredCurrency(DEFAULT_PREFFRED_CURRENCY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CompanyProfile createUpdatedEntity() {
        return new CompanyProfile()
            .active(UPDATED_ACTIVE)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .website(UPDATED_WEBSITE)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .profileStatus(UPDATED_PROFILE_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY);
    }

    @BeforeEach
    void initTest() {
        companyProfile = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCompanyProfile != null) {
            companyProfileRepository.delete(insertedCompanyProfile);
            insertedCompanyProfile = null;
        }
    }

    @Test
    @Transactional
    void createCompanyProfile() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CompanyProfile
        var returnedCompanyProfile = om.readValue(
            restCompanyProfileMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(companyProfile)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CompanyProfile.class
        );

        // Validate the CompanyProfile in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertCompanyProfileUpdatableFieldsEquals(returnedCompanyProfile, getPersistedCompanyProfile(returnedCompanyProfile));

        insertedCompanyProfile = returnedCompanyProfile;
    }

    @Test
    @Transactional
    void createCompanyProfileWithExistingId() throws Exception {
        // Create the CompanyProfile with an existing ID
        companyProfile.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCompanyProfileMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(companyProfile)))
            .andExpect(status().isBadRequest());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCompanyProfiles() throws Exception {
        // Initialize the database
        insertedCompanyProfile = companyProfileRepository.saveAndFlush(companyProfile);

        // Get all the companyProfileList
        restCompanyProfileMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(companyProfile.getId().intValue())))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].company").value(hasItem(DEFAULT_COMPANY)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].streetAddress").value(hasItem(DEFAULT_STREET_ADDRESS)))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].stateProvince").value(hasItem(DEFAULT_STATE_PROVINCE)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY.toString())))
            .andExpect(jsonPath("$.[*].postalCode").value(hasItem(DEFAULT_POSTAL_CODE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].website").value(hasItem(DEFAULT_WEBSITE)))
            .andExpect(jsonPath("$.[*].phoneNumber").value(hasItem(DEFAULT_PHONE_NUMBER.intValue())))
            .andExpect(jsonPath("$.[*].dot").value(hasItem(DEFAULT_DOT)))
            .andExpect(jsonPath("$.[*].mc").value(hasItem(DEFAULT_MC.intValue())))
            .andExpect(jsonPath("$.[*].companyLogoContentType").value(hasItem(DEFAULT_COMPANY_LOGO_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].companyLogo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_COMPANY_LOGO))))
            .andExpect(jsonPath("$.[*].profileStatus").value(hasItem(DEFAULT_PROFILE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].preffredCurrency").value(hasItem(DEFAULT_PREFFRED_CURRENCY.toString())));
    }

    @Test
    @Transactional
    void getCompanyProfile() throws Exception {
        // Initialize the database
        insertedCompanyProfile = companyProfileRepository.saveAndFlush(companyProfile);

        // Get the companyProfile
        restCompanyProfileMockMvc
            .perform(get(ENTITY_API_URL_ID, companyProfile.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(companyProfile.getId().intValue()))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.company").value(DEFAULT_COMPANY))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.streetAddress").value(DEFAULT_STREET_ADDRESS))
            .andExpect(jsonPath("$.city").value(DEFAULT_CITY))
            .andExpect(jsonPath("$.stateProvince").value(DEFAULT_STATE_PROVINCE))
            .andExpect(jsonPath("$.country").value(DEFAULT_COUNTRY.toString()))
            .andExpect(jsonPath("$.postalCode").value(DEFAULT_POSTAL_CODE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.website").value(DEFAULT_WEBSITE))
            .andExpect(jsonPath("$.phoneNumber").value(DEFAULT_PHONE_NUMBER.intValue()))
            .andExpect(jsonPath("$.dot").value(DEFAULT_DOT))
            .andExpect(jsonPath("$.mc").value(DEFAULT_MC.intValue()))
            .andExpect(jsonPath("$.companyLogoContentType").value(DEFAULT_COMPANY_LOGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.companyLogo").value(Base64.getEncoder().encodeToString(DEFAULT_COMPANY_LOGO)))
            .andExpect(jsonPath("$.profileStatus").value(DEFAULT_PROFILE_STATUS.toString()))
            .andExpect(jsonPath("$.preffredCurrency").value(DEFAULT_PREFFRED_CURRENCY.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCompanyProfile() throws Exception {
        // Get the companyProfile
        restCompanyProfileMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCompanyProfile() throws Exception {
        // Initialize the database
        insertedCompanyProfile = companyProfileRepository.saveAndFlush(companyProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the companyProfile
        CompanyProfile updatedCompanyProfile = companyProfileRepository.findById(companyProfile.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCompanyProfile are not directly saved in db
        em.detach(updatedCompanyProfile);
        updatedCompanyProfile
            .active(UPDATED_ACTIVE)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .website(UPDATED_WEBSITE)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .profileStatus(UPDATED_PROFILE_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY);

        restCompanyProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedCompanyProfile.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedCompanyProfile))
            )
            .andExpect(status().isOk());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCompanyProfileToMatchAllProperties(updatedCompanyProfile);
    }

    @Test
    @Transactional
    void putNonExistingCompanyProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        companyProfile.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCompanyProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, companyProfile.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(companyProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCompanyProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        companyProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompanyProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(companyProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCompanyProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        companyProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompanyProfileMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(companyProfile)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCompanyProfileWithPatch() throws Exception {
        // Initialize the database
        insertedCompanyProfile = companyProfileRepository.saveAndFlush(companyProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the companyProfile using partial update
        CompanyProfile partialUpdatedCompanyProfile = new CompanyProfile();
        partialUpdatedCompanyProfile.setId(companyProfile.getId());

        partialUpdatedCompanyProfile
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .website(UPDATED_WEBSITE)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .profileStatus(UPDATED_PROFILE_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY);

        restCompanyProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCompanyProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCompanyProfile))
            )
            .andExpect(status().isOk());

        // Validate the CompanyProfile in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCompanyProfileUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCompanyProfile, companyProfile),
            getPersistedCompanyProfile(companyProfile)
        );
    }

    @Test
    @Transactional
    void fullUpdateCompanyProfileWithPatch() throws Exception {
        // Initialize the database
        insertedCompanyProfile = companyProfileRepository.saveAndFlush(companyProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the companyProfile using partial update
        CompanyProfile partialUpdatedCompanyProfile = new CompanyProfile();
        partialUpdatedCompanyProfile.setId(companyProfile.getId());

        partialUpdatedCompanyProfile
            .active(UPDATED_ACTIVE)
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .website(UPDATED_WEBSITE)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .profileStatus(UPDATED_PROFILE_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY);

        restCompanyProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCompanyProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCompanyProfile))
            )
            .andExpect(status().isOk());

        // Validate the CompanyProfile in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCompanyProfileUpdatableFieldsEquals(partialUpdatedCompanyProfile, getPersistedCompanyProfile(partialUpdatedCompanyProfile));
    }

    @Test
    @Transactional
    void patchNonExistingCompanyProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        companyProfile.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCompanyProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, companyProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(companyProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCompanyProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        companyProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompanyProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(companyProfile))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCompanyProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        companyProfile.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompanyProfileMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(companyProfile)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CompanyProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCompanyProfile() throws Exception {
        // Initialize the database
        insertedCompanyProfile = companyProfileRepository.saveAndFlush(companyProfile);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the companyProfile
        restCompanyProfileMockMvc
            .perform(delete(ENTITY_API_URL_ID, companyProfile.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return companyProfileRepository.count();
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

    protected CompanyProfile getPersistedCompanyProfile(CompanyProfile companyProfile) {
        return companyProfileRepository.findById(companyProfile.getId()).orElseThrow();
    }

    protected void assertPersistedCompanyProfileToMatchAllProperties(CompanyProfile expectedCompanyProfile) {
        assertCompanyProfileAllPropertiesEquals(expectedCompanyProfile, getPersistedCompanyProfile(expectedCompanyProfile));
    }

    protected void assertPersistedCompanyProfileToMatchUpdatableProperties(CompanyProfile expectedCompanyProfile) {
        assertCompanyProfileAllUpdatablePropertiesEquals(expectedCompanyProfile, getPersistedCompanyProfile(expectedCompanyProfile));
    }
}
