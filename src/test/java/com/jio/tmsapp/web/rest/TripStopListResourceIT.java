package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.TripStopListAsserts.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.TripStopList;
import com.jio.tmsapp.repository.TripStopListRepository;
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
 * Integration tests for the {@link TripStopListResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TripStopListResourceIT {

    private static final String ENTITY_API_URL = "/api/trip-stop-lists";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TripStopListRepository tripStopListRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTripStopListMockMvc;

    private TripStopList tripStopList;

    private TripStopList insertedTripStopList;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TripStopList createEntity() {
        return new TripStopList();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TripStopList createUpdatedEntity() {
        return new TripStopList();
    }

    @BeforeEach
    void initTest() {
        tripStopList = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTripStopList != null) {
            tripStopListRepository.delete(insertedTripStopList);
            insertedTripStopList = null;
        }
    }

    @Test
    @Transactional
    void createTripStopList() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TripStopList
        var returnedTripStopList = om.readValue(
            restTripStopListMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tripStopList)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TripStopList.class
        );

        // Validate the TripStopList in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTripStopListUpdatableFieldsEquals(returnedTripStopList, getPersistedTripStopList(returnedTripStopList));

        insertedTripStopList = returnedTripStopList;
    }

    @Test
    @Transactional
    void createTripStopListWithExistingId() throws Exception {
        // Create the TripStopList with an existing ID
        tripStopList.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTripStopListMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tripStopList)))
            .andExpect(status().isBadRequest());

        // Validate the TripStopList in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTripStopLists() throws Exception {
        // Initialize the database
        insertedTripStopList = tripStopListRepository.saveAndFlush(tripStopList);

        // Get all the tripStopListList
        restTripStopListMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tripStopList.getId().intValue())));
    }

    @Test
    @Transactional
    void getTripStopList() throws Exception {
        // Initialize the database
        insertedTripStopList = tripStopListRepository.saveAndFlush(tripStopList);

        // Get the tripStopList
        restTripStopListMockMvc
            .perform(get(ENTITY_API_URL_ID, tripStopList.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tripStopList.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTripStopList() throws Exception {
        // Get the tripStopList
        restTripStopListMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void deleteTripStopList() throws Exception {
        // Initialize the database
        insertedTripStopList = tripStopListRepository.saveAndFlush(tripStopList);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tripStopList
        restTripStopListMockMvc
            .perform(delete(ENTITY_API_URL_ID, tripStopList.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tripStopListRepository.count();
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

    protected TripStopList getPersistedTripStopList(TripStopList tripStopList) {
        return tripStopListRepository.findById(tripStopList.getId()).orElseThrow();
    }

    protected void assertPersistedTripStopListToMatchAllProperties(TripStopList expectedTripStopList) {
        assertTripStopListAllPropertiesEquals(expectedTripStopList, getPersistedTripStopList(expectedTripStopList));
    }

    protected void assertPersistedTripStopListToMatchUpdatableProperties(TripStopList expectedTripStopList) {
        assertTripStopListAllUpdatablePropertiesEquals(expectedTripStopList, getPersistedTripStopList(expectedTripStopList));
    }
}
