package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.ShipperAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Shipper;
import com.jio.tmsapp.domain.enumeration.CountryEnum;
import com.jio.tmsapp.domain.enumeration.SelectStatus;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import com.jio.tmsapp.repository.ShipperRepository;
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
 * Integration tests for the {@link ShipperResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ShipperResourceIT {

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

    private static final Long DEFAULT_PHONE = 1L;
    private static final Long UPDATED_PHONE = 2L;

    private static final String DEFAULT_DOT = "AAAAAAAAAA";
    private static final String UPDATED_DOT = "BBBBBBBBBB";

    private static final Long DEFAULT_MC = 1L;
    private static final Long UPDATED_MC = 2L;

    private static final String DEFAULT_TAX_ID = "AAAAAAAAAA";
    private static final String UPDATED_TAX_ID = "BBBBBBBBBB";

    private static final String DEFAULT_SHIPPING_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_SHIPPING_NOTES = "BBBBBBBBBB";

    private static final SelectStatus DEFAULT_APPOINTMENT = SelectStatus.YES;
    private static final SelectStatus UPDATED_APPOINTMENT = SelectStatus.NO;

    private static final ToggleStatus DEFAULT_STATUS = ToggleStatus.ACTIVE;
    private static final ToggleStatus UPDATED_STATUS = ToggleStatus.INACTIVE;

    private static final String ENTITY_API_URL = "/api/shippers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ShipperRepository shipperRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restShipperMockMvc;

    private Shipper shipper;

    private Shipper insertedShipper;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Shipper createEntity() {
        return new Shipper()
            .company(DEFAULT_COMPANY)
            .address(DEFAULT_ADDRESS)
            .streetAddress(DEFAULT_STREET_ADDRESS)
            .city(DEFAULT_CITY)
            .stateProvince(DEFAULT_STATE_PROVINCE)
            .country(DEFAULT_COUNTRY)
            .postalCode(DEFAULT_POSTAL_CODE)
            .email(DEFAULT_EMAIL)
            .phone(DEFAULT_PHONE)
            .dot(DEFAULT_DOT)
            .mc(DEFAULT_MC)
            .taxId(DEFAULT_TAX_ID)
            .shippingNotes(DEFAULT_SHIPPING_NOTES)
            .appointment(DEFAULT_APPOINTMENT)
            .status(DEFAULT_STATUS);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Shipper createUpdatedEntity() {
        return new Shipper()
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .phone(UPDATED_PHONE)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .shippingNotes(UPDATED_SHIPPING_NOTES)
            .appointment(UPDATED_APPOINTMENT)
            .status(UPDATED_STATUS);
    }

    @BeforeEach
    void initTest() {
        shipper = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedShipper != null) {
            shipperRepository.delete(insertedShipper);
            insertedShipper = null;
        }
    }

    @Test
    @Transactional
    void createShipper() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Shipper
        var returnedShipper = om.readValue(
            restShipperMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shipper)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Shipper.class
        );

        // Validate the Shipper in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertShipperUpdatableFieldsEquals(returnedShipper, getPersistedShipper(returnedShipper));

        insertedShipper = returnedShipper;
    }

    @Test
    @Transactional
    void createShipperWithExistingId() throws Exception {
        // Create the Shipper with an existing ID
        shipper.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restShipperMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shipper)))
            .andExpect(status().isBadRequest());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllShippers() throws Exception {
        // Initialize the database
        insertedShipper = shipperRepository.saveAndFlush(shipper);

        // Get all the shipperList
        restShipperMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(shipper.getId().intValue())))
            .andExpect(jsonPath("$.[*].company").value(hasItem(DEFAULT_COMPANY)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].streetAddress").value(hasItem(DEFAULT_STREET_ADDRESS)))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].stateProvince").value(hasItem(DEFAULT_STATE_PROVINCE)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY.toString())))
            .andExpect(jsonPath("$.[*].postalCode").value(hasItem(DEFAULT_POSTAL_CODE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE.intValue())))
            .andExpect(jsonPath("$.[*].dot").value(hasItem(DEFAULT_DOT)))
            .andExpect(jsonPath("$.[*].mc").value(hasItem(DEFAULT_MC.intValue())))
            .andExpect(jsonPath("$.[*].taxId").value(hasItem(DEFAULT_TAX_ID)))
            .andExpect(jsonPath("$.[*].shippingNotes").value(hasItem(DEFAULT_SHIPPING_NOTES)))
            .andExpect(jsonPath("$.[*].appointment").value(hasItem(DEFAULT_APPOINTMENT.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @Test
    @Transactional
    void getShipper() throws Exception {
        // Initialize the database
        insertedShipper = shipperRepository.saveAndFlush(shipper);

        // Get the shipper
        restShipperMockMvc
            .perform(get(ENTITY_API_URL_ID, shipper.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(shipper.getId().intValue()))
            .andExpect(jsonPath("$.company").value(DEFAULT_COMPANY))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.streetAddress").value(DEFAULT_STREET_ADDRESS))
            .andExpect(jsonPath("$.city").value(DEFAULT_CITY))
            .andExpect(jsonPath("$.stateProvince").value(DEFAULT_STATE_PROVINCE))
            .andExpect(jsonPath("$.country").value(DEFAULT_COUNTRY.toString()))
            .andExpect(jsonPath("$.postalCode").value(DEFAULT_POSTAL_CODE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE.intValue()))
            .andExpect(jsonPath("$.dot").value(DEFAULT_DOT))
            .andExpect(jsonPath("$.mc").value(DEFAULT_MC.intValue()))
            .andExpect(jsonPath("$.taxId").value(DEFAULT_TAX_ID))
            .andExpect(jsonPath("$.shippingNotes").value(DEFAULT_SHIPPING_NOTES))
            .andExpect(jsonPath("$.appointment").value(DEFAULT_APPOINTMENT.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getNonExistingShipper() throws Exception {
        // Get the shipper
        restShipperMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingShipper() throws Exception {
        // Initialize the database
        insertedShipper = shipperRepository.saveAndFlush(shipper);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shipper
        Shipper updatedShipper = shipperRepository.findById(shipper.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedShipper are not directly saved in db
        em.detach(updatedShipper);
        updatedShipper
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .phone(UPDATED_PHONE)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .shippingNotes(UPDATED_SHIPPING_NOTES)
            .appointment(UPDATED_APPOINTMENT)
            .status(UPDATED_STATUS);

        restShipperMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedShipper.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedShipper))
            )
            .andExpect(status().isOk());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedShipperToMatchAllProperties(updatedShipper);
    }

    @Test
    @Transactional
    void putNonExistingShipper() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shipper.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restShipperMockMvc
            .perform(put(ENTITY_API_URL_ID, shipper.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shipper)))
            .andExpect(status().isBadRequest());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchShipper() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shipper.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShipperMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(shipper))
            )
            .andExpect(status().isBadRequest());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamShipper() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shipper.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShipperMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(shipper)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateShipperWithPatch() throws Exception {
        // Initialize the database
        insertedShipper = shipperRepository.saveAndFlush(shipper);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shipper using partial update
        Shipper partialUpdatedShipper = new Shipper();
        partialUpdatedShipper.setId(shipper.getId());

        partialUpdatedShipper
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .city(UPDATED_CITY)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .appointment(UPDATED_APPOINTMENT)
            .status(UPDATED_STATUS);

        restShipperMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedShipper.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedShipper))
            )
            .andExpect(status().isOk());

        // Validate the Shipper in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertShipperUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedShipper, shipper), getPersistedShipper(shipper));
    }

    @Test
    @Transactional
    void fullUpdateShipperWithPatch() throws Exception {
        // Initialize the database
        insertedShipper = shipperRepository.saveAndFlush(shipper);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the shipper using partial update
        Shipper partialUpdatedShipper = new Shipper();
        partialUpdatedShipper.setId(shipper.getId());

        partialUpdatedShipper
            .company(UPDATED_COMPANY)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .email(UPDATED_EMAIL)
            .phone(UPDATED_PHONE)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .shippingNotes(UPDATED_SHIPPING_NOTES)
            .appointment(UPDATED_APPOINTMENT)
            .status(UPDATED_STATUS);

        restShipperMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedShipper.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedShipper))
            )
            .andExpect(status().isOk());

        // Validate the Shipper in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertShipperUpdatableFieldsEquals(partialUpdatedShipper, getPersistedShipper(partialUpdatedShipper));
    }

    @Test
    @Transactional
    void patchNonExistingShipper() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shipper.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restShipperMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, shipper.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(shipper))
            )
            .andExpect(status().isBadRequest());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchShipper() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shipper.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShipperMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(shipper))
            )
            .andExpect(status().isBadRequest());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamShipper() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        shipper.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restShipperMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(shipper)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Shipper in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteShipper() throws Exception {
        // Initialize the database
        insertedShipper = shipperRepository.saveAndFlush(shipper);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the shipper
        restShipperMockMvc
            .perform(delete(ENTITY_API_URL_ID, shipper.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return shipperRepository.count();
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

    protected Shipper getPersistedShipper(Shipper shipper) {
        return shipperRepository.findById(shipper.getId()).orElseThrow();
    }

    protected void assertPersistedShipperToMatchAllProperties(Shipper expectedShipper) {
        assertShipperAllPropertiesEquals(expectedShipper, getPersistedShipper(expectedShipper));
    }

    protected void assertPersistedShipperToMatchUpdatableProperties(Shipper expectedShipper) {
        assertShipperAllUpdatablePropertiesEquals(expectedShipper, getPersistedShipper(expectedShipper));
    }
}
