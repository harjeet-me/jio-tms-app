package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.TripAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Trip;
import com.jio.tmsapp.domain.enumeration.COVEREDBY;
import com.jio.tmsapp.domain.enumeration.LoadType;
import com.jio.tmsapp.domain.enumeration.SizeEnum;
import com.jio.tmsapp.domain.enumeration.StatusEnum;
import com.jio.tmsapp.repository.TripRepository;
import com.jio.tmsapp.service.TripService;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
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
 * Integration tests for the {@link TripResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TripResourceIT {

    private static final String DEFAULT_CUSTOM_TRIP_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_CUSTOM_TRIP_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_SHIPMENT_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SHIPMENT_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_ORDER_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_ORDER_NUMBER = "BBBBBBBBBB";

    private static final Double DEFAULT_WEIGHT = 1D;
    private static final Double UPDATED_WEIGHT = 2D;

    private static final Double DEFAULT_LOAD_VALUE = 1D;
    private static final Double UPDATED_LOAD_VALUE = 2D;

    private static final String DEFAULT_BOL = "AAAAAAAAAA";
    private static final String UPDATED_BOL = "BBBBBBBBBB";

    private static final String DEFAULT_CURRENT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_CURRENT_LOCATION = "BBBBBBBBBB";

    private static final StatusEnum DEFAULT_STATUS = StatusEnum.NEW;
    private static final StatusEnum UPDATED_STATUS = StatusEnum.QUOTE;

    private static final Long DEFAULT_DETENTION = 1L;
    private static final Long UPDATED_DETENTION = 2L;

    private static final Instant DEFAULT_CHASIS_IN_TIME = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CHASIS_IN_TIME = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Boolean DEFAULT_HAZMAT = false;
    private static final Boolean UPDATED_HAZMAT = true;

    private static final Boolean DEFAULT_REFRIGERATED = false;
    private static final Boolean UPDATED_REFRIGERATED = true;

    private static final Boolean DEFAULT_LIFTGATE = false;
    private static final Boolean UPDATED_LIFTGATE = true;

    private static final String DEFAULT_RECIEVED_BY = "AAAAAAAAAA";
    private static final String UPDATED_RECIEVED_BY = "BBBBBBBBBB";

    private static final COVEREDBY DEFAULT_COVERED_BY = COVEREDBY.CompanyDriver;
    private static final COVEREDBY UPDATED_COVERED_BY = COVEREDBY.OwnerOperator;

    private static final LoadType DEFAULT_LOAD_TYPE = LoadType.REEFER;
    private static final LoadType UPDATED_LOAD_TYPE = LoadType.FLATBED;

    private static final SizeEnum DEFAULT_CONTAINER_SIZE = SizeEnum.C53;
    private static final SizeEnum UPDATED_CONTAINER_SIZE = SizeEnum.C43;

    private static final Integer DEFAULT_NO_OF_CONTAINER = 1;
    private static final Integer UPDATED_NO_OF_CONTAINER = 2;

    private static final String DEFAULT_COMMENTS = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTS = "BBBBBBBBBB";

    private static final Boolean DEFAULT_AUTO_GENERATE_INVOICE = false;
    private static final Boolean UPDATED_AUTO_GENERATE_INVOICE = true;

    private static final String ENTITY_API_URL = "/api/trips";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TripRepository tripRepository;

    @Mock
    private TripRepository tripRepositoryMock;

    @Mock
    private TripService tripServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTripMockMvc;

    private Trip trip;

    private Trip insertedTrip;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Trip createEntity() {
        return new Trip()
            .customTripNumber(DEFAULT_CUSTOM_TRIP_NUMBER)
            .description(DEFAULT_DESCRIPTION)
            .shipmentNumber(DEFAULT_SHIPMENT_NUMBER)
            .orderNumber(DEFAULT_ORDER_NUMBER)
            .weight(DEFAULT_WEIGHT)
            .loadValue(DEFAULT_LOAD_VALUE)
            .bol(DEFAULT_BOL)
            .currentLocation(DEFAULT_CURRENT_LOCATION)
            .status(DEFAULT_STATUS)
            .detention(DEFAULT_DETENTION)
            .chasisInTime(DEFAULT_CHASIS_IN_TIME)
            .hazmat(DEFAULT_HAZMAT)
            .refrigerated(DEFAULT_REFRIGERATED)
            .liftgate(DEFAULT_LIFTGATE)
            .recievedBy(DEFAULT_RECIEVED_BY)
            .coveredBy(DEFAULT_COVERED_BY)
            .loadType(DEFAULT_LOAD_TYPE)
            .containerSize(DEFAULT_CONTAINER_SIZE)
            .noOfContainer(DEFAULT_NO_OF_CONTAINER)
            .comments(DEFAULT_COMMENTS)
            .autoGenerateInvoice(DEFAULT_AUTO_GENERATE_INVOICE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Trip createUpdatedEntity() {
        return new Trip()
            .customTripNumber(UPDATED_CUSTOM_TRIP_NUMBER)
            .description(UPDATED_DESCRIPTION)
            .shipmentNumber(UPDATED_SHIPMENT_NUMBER)
            .orderNumber(UPDATED_ORDER_NUMBER)
            .weight(UPDATED_WEIGHT)
            .loadValue(UPDATED_LOAD_VALUE)
            .bol(UPDATED_BOL)
            .currentLocation(UPDATED_CURRENT_LOCATION)
            .status(UPDATED_STATUS)
            .detention(UPDATED_DETENTION)
            .chasisInTime(UPDATED_CHASIS_IN_TIME)
            .hazmat(UPDATED_HAZMAT)
            .refrigerated(UPDATED_REFRIGERATED)
            .liftgate(UPDATED_LIFTGATE)
            .recievedBy(UPDATED_RECIEVED_BY)
            .coveredBy(UPDATED_COVERED_BY)
            .loadType(UPDATED_LOAD_TYPE)
            .containerSize(UPDATED_CONTAINER_SIZE)
            .noOfContainer(UPDATED_NO_OF_CONTAINER)
            .comments(UPDATED_COMMENTS)
            .autoGenerateInvoice(UPDATED_AUTO_GENERATE_INVOICE);
    }

    @BeforeEach
    void initTest() {
        trip = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTrip != null) {
            tripRepository.delete(insertedTrip);
            insertedTrip = null;
        }
    }

    @Test
    @Transactional
    void createTrip() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Trip
        var returnedTrip = om.readValue(
            restTripMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trip)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Trip.class
        );

        // Validate the Trip in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTripUpdatableFieldsEquals(returnedTrip, getPersistedTrip(returnedTrip));

        insertedTrip = returnedTrip;
    }

    @Test
    @Transactional
    void createTripWithExistingId() throws Exception {
        // Create the Trip with an existing ID
        trip.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTripMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trip)))
            .andExpect(status().isBadRequest());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTrips() throws Exception {
        // Initialize the database
        insertedTrip = tripRepository.saveAndFlush(trip);

        // Get all the tripList
        restTripMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(trip.getId().intValue())))
            .andExpect(jsonPath("$.[*].customTripNumber").value(hasItem(DEFAULT_CUSTOM_TRIP_NUMBER)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].shipmentNumber").value(hasItem(DEFAULT_SHIPMENT_NUMBER)))
            .andExpect(jsonPath("$.[*].orderNumber").value(hasItem(DEFAULT_ORDER_NUMBER)))
            .andExpect(jsonPath("$.[*].weight").value(hasItem(DEFAULT_WEIGHT)))
            .andExpect(jsonPath("$.[*].loadValue").value(hasItem(DEFAULT_LOAD_VALUE)))
            .andExpect(jsonPath("$.[*].bol").value(hasItem(DEFAULT_BOL)))
            .andExpect(jsonPath("$.[*].currentLocation").value(hasItem(DEFAULT_CURRENT_LOCATION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].detention").value(hasItem(DEFAULT_DETENTION.intValue())))
            .andExpect(jsonPath("$.[*].chasisInTime").value(hasItem(DEFAULT_CHASIS_IN_TIME.toString())))
            .andExpect(jsonPath("$.[*].hazmat").value(hasItem(DEFAULT_HAZMAT)))
            .andExpect(jsonPath("$.[*].refrigerated").value(hasItem(DEFAULT_REFRIGERATED)))
            .andExpect(jsonPath("$.[*].liftgate").value(hasItem(DEFAULT_LIFTGATE)))
            .andExpect(jsonPath("$.[*].recievedBy").value(hasItem(DEFAULT_RECIEVED_BY)))
            .andExpect(jsonPath("$.[*].coveredBy").value(hasItem(DEFAULT_COVERED_BY.toString())))
            .andExpect(jsonPath("$.[*].loadType").value(hasItem(DEFAULT_LOAD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].containerSize").value(hasItem(DEFAULT_CONTAINER_SIZE.toString())))
            .andExpect(jsonPath("$.[*].noOfContainer").value(hasItem(DEFAULT_NO_OF_CONTAINER)))
            .andExpect(jsonPath("$.[*].comments").value(hasItem(DEFAULT_COMMENTS)))
            .andExpect(jsonPath("$.[*].autoGenerateInvoice").value(hasItem(DEFAULT_AUTO_GENERATE_INVOICE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTripsWithEagerRelationshipsIsEnabled() throws Exception {
        when(tripServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTripMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tripServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTripsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tripServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTripMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tripRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTrip() throws Exception {
        // Initialize the database
        insertedTrip = tripRepository.saveAndFlush(trip);

        // Get the trip
        restTripMockMvc
            .perform(get(ENTITY_API_URL_ID, trip.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(trip.getId().intValue()))
            .andExpect(jsonPath("$.customTripNumber").value(DEFAULT_CUSTOM_TRIP_NUMBER))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.shipmentNumber").value(DEFAULT_SHIPMENT_NUMBER))
            .andExpect(jsonPath("$.orderNumber").value(DEFAULT_ORDER_NUMBER))
            .andExpect(jsonPath("$.weight").value(DEFAULT_WEIGHT))
            .andExpect(jsonPath("$.loadValue").value(DEFAULT_LOAD_VALUE))
            .andExpect(jsonPath("$.bol").value(DEFAULT_BOL))
            .andExpect(jsonPath("$.currentLocation").value(DEFAULT_CURRENT_LOCATION))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.detention").value(DEFAULT_DETENTION.intValue()))
            .andExpect(jsonPath("$.chasisInTime").value(DEFAULT_CHASIS_IN_TIME.toString()))
            .andExpect(jsonPath("$.hazmat").value(DEFAULT_HAZMAT))
            .andExpect(jsonPath("$.refrigerated").value(DEFAULT_REFRIGERATED))
            .andExpect(jsonPath("$.liftgate").value(DEFAULT_LIFTGATE))
            .andExpect(jsonPath("$.recievedBy").value(DEFAULT_RECIEVED_BY))
            .andExpect(jsonPath("$.coveredBy").value(DEFAULT_COVERED_BY.toString()))
            .andExpect(jsonPath("$.loadType").value(DEFAULT_LOAD_TYPE.toString()))
            .andExpect(jsonPath("$.containerSize").value(DEFAULT_CONTAINER_SIZE.toString()))
            .andExpect(jsonPath("$.noOfContainer").value(DEFAULT_NO_OF_CONTAINER))
            .andExpect(jsonPath("$.comments").value(DEFAULT_COMMENTS))
            .andExpect(jsonPath("$.autoGenerateInvoice").value(DEFAULT_AUTO_GENERATE_INVOICE));
    }

    @Test
    @Transactional
    void getNonExistingTrip() throws Exception {
        // Get the trip
        restTripMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTrip() throws Exception {
        // Initialize the database
        insertedTrip = tripRepository.saveAndFlush(trip);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the trip
        Trip updatedTrip = tripRepository.findById(trip.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTrip are not directly saved in db
        em.detach(updatedTrip);
        updatedTrip
            .customTripNumber(UPDATED_CUSTOM_TRIP_NUMBER)
            .description(UPDATED_DESCRIPTION)
            .shipmentNumber(UPDATED_SHIPMENT_NUMBER)
            .orderNumber(UPDATED_ORDER_NUMBER)
            .weight(UPDATED_WEIGHT)
            .loadValue(UPDATED_LOAD_VALUE)
            .bol(UPDATED_BOL)
            .currentLocation(UPDATED_CURRENT_LOCATION)
            .status(UPDATED_STATUS)
            .detention(UPDATED_DETENTION)
            .chasisInTime(UPDATED_CHASIS_IN_TIME)
            .hazmat(UPDATED_HAZMAT)
            .refrigerated(UPDATED_REFRIGERATED)
            .liftgate(UPDATED_LIFTGATE)
            .recievedBy(UPDATED_RECIEVED_BY)
            .coveredBy(UPDATED_COVERED_BY)
            .loadType(UPDATED_LOAD_TYPE)
            .containerSize(UPDATED_CONTAINER_SIZE)
            .noOfContainer(UPDATED_NO_OF_CONTAINER)
            .comments(UPDATED_COMMENTS)
            .autoGenerateInvoice(UPDATED_AUTO_GENERATE_INVOICE);

        restTripMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTrip.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTrip))
            )
            .andExpect(status().isOk());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTripToMatchAllProperties(updatedTrip);
    }

    @Test
    @Transactional
    void putNonExistingTrip() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trip.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTripMockMvc
            .perform(put(ENTITY_API_URL_ID, trip.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trip)))
            .andExpect(status().isBadRequest());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTrip() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trip.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(trip))
            )
            .andExpect(status().isBadRequest());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTrip() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trip.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trip)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTripWithPatch() throws Exception {
        // Initialize the database
        insertedTrip = tripRepository.saveAndFlush(trip);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the trip using partial update
        Trip partialUpdatedTrip = new Trip();
        partialUpdatedTrip.setId(trip.getId());

        partialUpdatedTrip
            .description(UPDATED_DESCRIPTION)
            .shipmentNumber(UPDATED_SHIPMENT_NUMBER)
            .orderNumber(UPDATED_ORDER_NUMBER)
            .weight(UPDATED_WEIGHT)
            .loadValue(UPDATED_LOAD_VALUE)
            .status(UPDATED_STATUS)
            .hazmat(UPDATED_HAZMAT)
            .loadType(UPDATED_LOAD_TYPE)
            .comments(UPDATED_COMMENTS)
            .autoGenerateInvoice(UPDATED_AUTO_GENERATE_INVOICE);

        restTripMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTrip.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTrip))
            )
            .andExpect(status().isOk());

        // Validate the Trip in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTripUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedTrip, trip), getPersistedTrip(trip));
    }

    @Test
    @Transactional
    void fullUpdateTripWithPatch() throws Exception {
        // Initialize the database
        insertedTrip = tripRepository.saveAndFlush(trip);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the trip using partial update
        Trip partialUpdatedTrip = new Trip();
        partialUpdatedTrip.setId(trip.getId());

        partialUpdatedTrip
            .customTripNumber(UPDATED_CUSTOM_TRIP_NUMBER)
            .description(UPDATED_DESCRIPTION)
            .shipmentNumber(UPDATED_SHIPMENT_NUMBER)
            .orderNumber(UPDATED_ORDER_NUMBER)
            .weight(UPDATED_WEIGHT)
            .loadValue(UPDATED_LOAD_VALUE)
            .bol(UPDATED_BOL)
            .currentLocation(UPDATED_CURRENT_LOCATION)
            .status(UPDATED_STATUS)
            .detention(UPDATED_DETENTION)
            .chasisInTime(UPDATED_CHASIS_IN_TIME)
            .hazmat(UPDATED_HAZMAT)
            .refrigerated(UPDATED_REFRIGERATED)
            .liftgate(UPDATED_LIFTGATE)
            .recievedBy(UPDATED_RECIEVED_BY)
            .coveredBy(UPDATED_COVERED_BY)
            .loadType(UPDATED_LOAD_TYPE)
            .containerSize(UPDATED_CONTAINER_SIZE)
            .noOfContainer(UPDATED_NO_OF_CONTAINER)
            .comments(UPDATED_COMMENTS)
            .autoGenerateInvoice(UPDATED_AUTO_GENERATE_INVOICE);

        restTripMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTrip.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTrip))
            )
            .andExpect(status().isOk());

        // Validate the Trip in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTripUpdatableFieldsEquals(partialUpdatedTrip, getPersistedTrip(partialUpdatedTrip));
    }

    @Test
    @Transactional
    void patchNonExistingTrip() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trip.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTripMockMvc
            .perform(patch(ENTITY_API_URL_ID, trip.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(trip)))
            .andExpect(status().isBadRequest());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTrip() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trip.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(trip))
            )
            .andExpect(status().isBadRequest());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTrip() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trip.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(trip)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Trip in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTrip() throws Exception {
        // Initialize the database
        insertedTrip = tripRepository.saveAndFlush(trip);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the trip
        restTripMockMvc
            .perform(delete(ENTITY_API_URL_ID, trip.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tripRepository.count();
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

    protected Trip getPersistedTrip(Trip trip) {
        return tripRepository.findById(trip.getId()).orElseThrow();
    }

    protected void assertPersistedTripToMatchAllProperties(Trip expectedTrip) {
        assertTripAllPropertiesEquals(expectedTrip, getPersistedTrip(expectedTrip));
    }

    protected void assertPersistedTripToMatchUpdatableProperties(Trip expectedTrip) {
        assertTripAllUpdatablePropertiesEquals(expectedTrip, getPersistedTrip(expectedTrip));
    }
}
