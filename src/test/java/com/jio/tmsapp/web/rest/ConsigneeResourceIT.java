package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.ConsigneeAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Consignee;
import com.jio.tmsapp.domain.enumeration.CountryEnum;
import com.jio.tmsapp.repository.ConsigneeRepository;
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
 * Integration tests for the {@link ConsigneeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ConsigneeResourceIT {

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

    private static final Long DEFAULT_PHONE_NUMBER = 1L;
    private static final Long UPDATED_PHONE_NUMBER = 2L;

    private static final String DEFAULT_DOT = "AAAAAAAAAA";
    private static final String UPDATED_DOT = "BBBBBBBBBB";

    private static final Long DEFAULT_MC = 1L;
    private static final Long UPDATED_MC = 2L;

    private static final String DEFAULT_TAX_ID = "AAAAAAAAAA";
    private static final String UPDATED_TAX_ID = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/consignees";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ConsigneeRepository consigneeRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restConsigneeMockMvc;

    private Consignee consignee;

    private Consignee insertedConsignee;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Consignee createEntity() {
        return new Consignee()
            .company(DEFAULT_COMPANY)
            .address(DEFAULT_ADDRESS)
            .streetAddress(DEFAULT_STREET_ADDRESS)
            .city(DEFAULT_CITY)
            .stateProvince(DEFAULT_STATE_PROVINCE)
            .country(DEFAULT_COUNTRY)
            .postalCode(DEFAULT_POSTAL_CODE)
            .email(DEFAULT_EMAIL)
            .phoneNumber(DEFAULT_PHONE_NUMBER)
            .dot(DEFAULT_DOT)
            .mc(DEFAULT_MC)
            .taxId(DEFAULT_TAX_ID);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Consignee createUpdatedEntity() {
        return new Consignee()
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID);
    }

    @BeforeEach
    void initTest() {
        consignee = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedConsignee != null) {
            consigneeRepository.delete(insertedConsignee);
            insertedConsignee = null;
        }
    }

    @Test
    @Transactional
    void createConsignee() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Consignee
        var returnedConsignee = om.readValue(
            restConsigneeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consignee)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Consignee.class
        );

        // Validate the Consignee in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertConsigneeUpdatableFieldsEquals(returnedConsignee, getPersistedConsignee(returnedConsignee));

        insertedConsignee = returnedConsignee;
    }

    @Test
    @Transactional
    void createConsigneeWithExistingId() throws Exception {
        // Create the Consignee with an existing ID
        consignee.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restConsigneeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consignee)))
            .andExpect(status().isBadRequest());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllConsignees() throws Exception {
        // Initialize the database
        insertedConsignee = consigneeRepository.saveAndFlush(consignee);

        // Get all the consigneeList
        restConsigneeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(consignee.getId().intValue())))
            .andExpect(jsonPath("$.[*].company").value(hasItem(DEFAULT_COMPANY)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].streetAddress").value(hasItem(DEFAULT_STREET_ADDRESS)))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].stateProvince").value(hasItem(DEFAULT_STATE_PROVINCE)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY.toString())))
            .andExpect(jsonPath("$.[*].postalCode").value(hasItem(DEFAULT_POSTAL_CODE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].phoneNumber").value(hasItem(DEFAULT_PHONE_NUMBER.intValue())))
            .andExpect(jsonPath("$.[*].dot").value(hasItem(DEFAULT_DOT)))
            .andExpect(jsonPath("$.[*].mc").value(hasItem(DEFAULT_MC.intValue())))
            .andExpect(jsonPath("$.[*].taxId").value(hasItem(DEFAULT_TAX_ID)));
    }

    @Test
    @Transactional
    void getConsignee() throws Exception {
        // Initialize the database
        insertedConsignee = consigneeRepository.saveAndFlush(consignee);

        // Get the consignee
        restConsigneeMockMvc
            .perform(get(ENTITY_API_URL_ID, consignee.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(consignee.getId().intValue()))
            .andExpect(jsonPath("$.company").value(DEFAULT_COMPANY))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.streetAddress").value(DEFAULT_STREET_ADDRESS))
            .andExpect(jsonPath("$.city").value(DEFAULT_CITY))
            .andExpect(jsonPath("$.stateProvince").value(DEFAULT_STATE_PROVINCE))
            .andExpect(jsonPath("$.country").value(DEFAULT_COUNTRY.toString()))
            .andExpect(jsonPath("$.postalCode").value(DEFAULT_POSTAL_CODE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.phoneNumber").value(DEFAULT_PHONE_NUMBER.intValue()))
            .andExpect(jsonPath("$.dot").value(DEFAULT_DOT))
            .andExpect(jsonPath("$.mc").value(DEFAULT_MC.intValue()))
            .andExpect(jsonPath("$.taxId").value(DEFAULT_TAX_ID));
    }

    @Test
    @Transactional
    void getNonExistingConsignee() throws Exception {
        // Get the consignee
        restConsigneeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingConsignee() throws Exception {
        // Initialize the database
        insertedConsignee = consigneeRepository.saveAndFlush(consignee);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the consignee
        Consignee updatedConsignee = consigneeRepository.findById(consignee.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedConsignee are not directly saved in db
        em.detach(updatedConsignee);
        updatedConsignee
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID);

        restConsigneeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedConsignee.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedConsignee))
            )
            .andExpect(status().isOk());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedConsigneeToMatchAllProperties(updatedConsignee);
    }

    @Test
    @Transactional
    void putNonExistingConsignee() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consignee.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restConsigneeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, consignee.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consignee))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchConsignee() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consignee.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsigneeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(consignee))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamConsignee() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consignee.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsigneeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consignee)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateConsigneeWithPatch() throws Exception {
        // Initialize the database
        insertedConsignee = consigneeRepository.saveAndFlush(consignee);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the consignee using partial update
        Consignee partialUpdatedConsignee = new Consignee();
        partialUpdatedConsignee.setId(consignee.getId());

        partialUpdatedConsignee
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .taxId(UPDATED_TAX_ID);

        restConsigneeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedConsignee.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedConsignee))
            )
            .andExpect(status().isOk());

        // Validate the Consignee in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertConsigneeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedConsignee, consignee),
            getPersistedConsignee(consignee)
        );
    }

    @Test
    @Transactional
    void fullUpdateConsigneeWithPatch() throws Exception {
        // Initialize the database
        insertedConsignee = consigneeRepository.saveAndFlush(consignee);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the consignee using partial update
        Consignee partialUpdatedConsignee = new Consignee();
        partialUpdatedConsignee.setId(consignee.getId());

        partialUpdatedConsignee
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID);

        restConsigneeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedConsignee.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedConsignee))
            )
            .andExpect(status().isOk());

        // Validate the Consignee in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertConsigneeUpdatableFieldsEquals(partialUpdatedConsignee, getPersistedConsignee(partialUpdatedConsignee));
    }

    @Test
    @Transactional
    void patchNonExistingConsignee() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consignee.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restConsigneeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, consignee.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(consignee))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchConsignee() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consignee.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsigneeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(consignee))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamConsignee() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consignee.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsigneeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(consignee)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Consignee in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteConsignee() throws Exception {
        // Initialize the database
        insertedConsignee = consigneeRepository.saveAndFlush(consignee);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the consignee
        restConsigneeMockMvc
            .perform(delete(ENTITY_API_URL_ID, consignee.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return consigneeRepository.count();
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

    protected Consignee getPersistedConsignee(Consignee consignee) {
        return consigneeRepository.findById(consignee.getId()).orElseThrow();
    }

    protected void assertPersistedConsigneeToMatchAllProperties(Consignee expectedConsignee) {
        assertConsigneeAllPropertiesEquals(expectedConsignee, getPersistedConsignee(expectedConsignee));
    }

    protected void assertPersistedConsigneeToMatchUpdatableProperties(Consignee expectedConsignee) {
        assertConsigneeAllUpdatablePropertiesEquals(expectedConsignee, getPersistedConsignee(expectedConsignee));
    }
}
