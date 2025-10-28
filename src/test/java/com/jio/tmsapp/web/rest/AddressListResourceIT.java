package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.AddressListAsserts.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.AddressList;
import com.jio.tmsapp.repository.AddressListRepository;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link AddressListResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AddressListResourceIT {

    private static final String ENTITY_API_URL = "/api/address-lists";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AddressListRepository addressListRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAddressListMockMvc;

    private AddressList addressList;

    private AddressList insertedAddressList;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AddressList createEntity() {
        return new AddressList();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AddressList createUpdatedEntity() {
        return new AddressList();
    }

    @BeforeEach
    void initTest() {
        addressList = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAddressList != null) {
            addressListRepository.delete(insertedAddressList);
            insertedAddressList = null;
        }
    }

    @Test
    @Transactional
    void createAddressList() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AddressList
        var returnedAddressList = om.readValue(
            restAddressListMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(addressList)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AddressList.class
        );

        // Validate the AddressList in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertAddressListUpdatableFieldsEquals(returnedAddressList, getPersistedAddressList(returnedAddressList));

        insertedAddressList = returnedAddressList;
    }

    @Test
    @Transactional
    void createAddressListWithExistingId() throws Exception {
        // Create the AddressList with an existing ID
        addressList.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAddressListMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(addressList)))
            .andExpect(status().isBadRequest());

        // Validate the AddressList in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAddressLists() throws Exception {
        // Initialize the database
        insertedAddressList = addressListRepository.saveAndFlush(addressList);

        // Get all the addressListList
        restAddressListMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(addressList.getId().intValue())));
    }

    @Test
    @Transactional
    void getAddressList() throws Exception {
        // Initialize the database
        insertedAddressList = addressListRepository.saveAndFlush(addressList);

        // Get the addressList
        restAddressListMockMvc
            .perform(get(ENTITY_API_URL_ID, addressList.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(addressList.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingAddressList() throws Exception {
        // Get the addressList
        restAddressListMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void deleteAddressList() throws Exception {
        // Initialize the database
        insertedAddressList = addressListRepository.saveAndFlush(addressList);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the addressList
        restAddressListMockMvc
            .perform(delete(ENTITY_API_URL_ID, addressList.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return addressListRepository.count();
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

    protected AddressList getPersistedAddressList(AddressList addressList) {
        return addressListRepository.findById(addressList.getId()).orElseThrow();
    }

    protected void assertPersistedAddressListToMatchAllProperties(AddressList expectedAddressList) {
        assertAddressListAllPropertiesEquals(expectedAddressList, getPersistedAddressList(expectedAddressList));
    }

    protected void assertPersistedAddressListToMatchUpdatableProperties(AddressList expectedAddressList) {
        assertAddressListAllUpdatablePropertiesEquals(expectedAddressList, getPersistedAddressList(expectedAddressList));
    }
}
