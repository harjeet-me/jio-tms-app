package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.TripStopAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.TripStop;
import com.jio.tmsapp.domain.enumeration.TripType;
import com.jio.tmsapp.repository.TripStopRepository;
import com.jio.tmsapp.service.TripStopService;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.ZoneId;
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
 * Integration tests for the {@link TripStopResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TripStopResourceIT {

    private static final String DEFAULT_EQUIPMENT_NO = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_NO = "BBBBBBBBBB";

    private static final TripType DEFAULT_TRIP_TYPE = TripType.PICKUP;
    private static final TripType UPDATED_TRIP_TYPE = TripType.RETURN;

    private static final LocalDate DEFAULT_PICKUP_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PICKUP_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DROP_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DROP_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_DRIVER_INSTRUCTION = "AAAAAAAAAA";
    private static final String UPDATED_DRIVER_INSTRUCTION = "BBBBBBBBBB";

    private static final Double DEFAULT_DRIVER_CHARGE = 1D;
    private static final Double UPDATED_DRIVER_CHARGE = 2D;

    private static final String ENTITY_API_URL = "/api/trip-stops";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TripStopRepository tripStopRepository;

    @Mock
    private TripStopRepository tripStopRepositoryMock;

    @Mock
    private TripStopService tripStopServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTripStopMockMvc;

    private TripStop tripStop;

    private TripStop insertedTripStop;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TripStop createEntity() {
        return new TripStop()
            .equipmentNo(DEFAULT_EQUIPMENT_NO)
            .tripType(DEFAULT_TRIP_TYPE)
            .pickupDate(DEFAULT_PICKUP_DATE)
            .dropDate(DEFAULT_DROP_DATE)
            .driverInstruction(DEFAULT_DRIVER_INSTRUCTION)
            .driverCharge(DEFAULT_DRIVER_CHARGE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TripStop createUpdatedEntity() {
        return new TripStop()
            .equipmentNo(UPDATED_EQUIPMENT_NO)
            .tripType(UPDATED_TRIP_TYPE)
            .pickupDate(UPDATED_PICKUP_DATE)
            .dropDate(UPDATED_DROP_DATE)
            .driverInstruction(UPDATED_DRIVER_INSTRUCTION)
            .driverCharge(UPDATED_DRIVER_CHARGE);
    }

    @BeforeEach
    void initTest() {
        tripStop = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTripStop != null) {
            tripStopRepository.delete(insertedTripStop);
            insertedTripStop = null;
        }
    }

    @Test
    @Transactional
    void createTripStop() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TripStop
        var returnedTripStop = om.readValue(
            restTripStopMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tripStop)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TripStop.class
        );

        // Validate the TripStop in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTripStopUpdatableFieldsEquals(returnedTripStop, getPersistedTripStop(returnedTripStop));

        insertedTripStop = returnedTripStop;
    }

    @Test
    @Transactional
    void createTripStopWithExistingId() throws Exception {
        // Create the TripStop with an existing ID
        tripStop.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTripStopMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tripStop)))
            .andExpect(status().isBadRequest());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTripStops() throws Exception {
        // Initialize the database
        insertedTripStop = tripStopRepository.saveAndFlush(tripStop);

        // Get all the tripStopList
        restTripStopMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tripStop.getId().intValue())))
            .andExpect(jsonPath("$.[*].equipmentNo").value(hasItem(DEFAULT_EQUIPMENT_NO)))
            .andExpect(jsonPath("$.[*].tripType").value(hasItem(DEFAULT_TRIP_TYPE.toString())))
            .andExpect(jsonPath("$.[*].pickupDate").value(hasItem(DEFAULT_PICKUP_DATE.toString())))
            .andExpect(jsonPath("$.[*].dropDate").value(hasItem(DEFAULT_DROP_DATE.toString())))
            .andExpect(jsonPath("$.[*].driverInstruction").value(hasItem(DEFAULT_DRIVER_INSTRUCTION)))
            .andExpect(jsonPath("$.[*].driverCharge").value(hasItem(DEFAULT_DRIVER_CHARGE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTripStopsWithEagerRelationshipsIsEnabled() throws Exception {
        when(tripStopServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTripStopMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tripStopServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTripStopsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tripStopServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTripStopMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tripStopRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTripStop() throws Exception {
        // Initialize the database
        insertedTripStop = tripStopRepository.saveAndFlush(tripStop);

        // Get the tripStop
        restTripStopMockMvc
            .perform(get(ENTITY_API_URL_ID, tripStop.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tripStop.getId().intValue()))
            .andExpect(jsonPath("$.equipmentNo").value(DEFAULT_EQUIPMENT_NO))
            .andExpect(jsonPath("$.tripType").value(DEFAULT_TRIP_TYPE.toString()))
            .andExpect(jsonPath("$.pickupDate").value(DEFAULT_PICKUP_DATE.toString()))
            .andExpect(jsonPath("$.dropDate").value(DEFAULT_DROP_DATE.toString()))
            .andExpect(jsonPath("$.driverInstruction").value(DEFAULT_DRIVER_INSTRUCTION))
            .andExpect(jsonPath("$.driverCharge").value(DEFAULT_DRIVER_CHARGE));
    }

    @Test
    @Transactional
    void getNonExistingTripStop() throws Exception {
        // Get the tripStop
        restTripStopMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTripStop() throws Exception {
        // Initialize the database
        insertedTripStop = tripStopRepository.saveAndFlush(tripStop);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tripStop
        TripStop updatedTripStop = tripStopRepository.findById(tripStop.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTripStop are not directly saved in db
        em.detach(updatedTripStop);
        updatedTripStop
            .equipmentNo(UPDATED_EQUIPMENT_NO)
            .tripType(UPDATED_TRIP_TYPE)
            .pickupDate(UPDATED_PICKUP_DATE)
            .dropDate(UPDATED_DROP_DATE)
            .driverInstruction(UPDATED_DRIVER_INSTRUCTION)
            .driverCharge(UPDATED_DRIVER_CHARGE);

        restTripStopMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTripStop.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTripStop))
            )
            .andExpect(status().isOk());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTripStopToMatchAllProperties(updatedTripStop);
    }

    @Test
    @Transactional
    void putNonExistingTripStop() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tripStop.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTripStopMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tripStop.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tripStop))
            )
            .andExpect(status().isBadRequest());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTripStop() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tripStop.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripStopMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tripStop))
            )
            .andExpect(status().isBadRequest());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTripStop() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tripStop.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripStopMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tripStop)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTripStopWithPatch() throws Exception {
        // Initialize the database
        insertedTripStop = tripStopRepository.saveAndFlush(tripStop);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tripStop using partial update
        TripStop partialUpdatedTripStop = new TripStop();
        partialUpdatedTripStop.setId(tripStop.getId());

        partialUpdatedTripStop
            .equipmentNo(UPDATED_EQUIPMENT_NO)
            .pickupDate(UPDATED_PICKUP_DATE)
            .driverInstruction(UPDATED_DRIVER_INSTRUCTION);

        restTripStopMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTripStop.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTripStop))
            )
            .andExpect(status().isOk());

        // Validate the TripStop in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTripStopUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedTripStop, tripStop), getPersistedTripStop(tripStop));
    }

    @Test
    @Transactional
    void fullUpdateTripStopWithPatch() throws Exception {
        // Initialize the database
        insertedTripStop = tripStopRepository.saveAndFlush(tripStop);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tripStop using partial update
        TripStop partialUpdatedTripStop = new TripStop();
        partialUpdatedTripStop.setId(tripStop.getId());

        partialUpdatedTripStop
            .equipmentNo(UPDATED_EQUIPMENT_NO)
            .tripType(UPDATED_TRIP_TYPE)
            .pickupDate(UPDATED_PICKUP_DATE)
            .dropDate(UPDATED_DROP_DATE)
            .driverInstruction(UPDATED_DRIVER_INSTRUCTION)
            .driverCharge(UPDATED_DRIVER_CHARGE);

        restTripStopMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTripStop.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTripStop))
            )
            .andExpect(status().isOk());

        // Validate the TripStop in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTripStopUpdatableFieldsEquals(partialUpdatedTripStop, getPersistedTripStop(partialUpdatedTripStop));
    }

    @Test
    @Transactional
    void patchNonExistingTripStop() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tripStop.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTripStopMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tripStop.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tripStop))
            )
            .andExpect(status().isBadRequest());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTripStop() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tripStop.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripStopMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tripStop))
            )
            .andExpect(status().isBadRequest());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTripStop() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tripStop.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTripStopMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tripStop)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TripStop in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTripStop() throws Exception {
        // Initialize the database
        insertedTripStop = tripStopRepository.saveAndFlush(tripStop);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tripStop
        restTripStopMockMvc
            .perform(delete(ENTITY_API_URL_ID, tripStop.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tripStopRepository.count();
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

    protected TripStop getPersistedTripStop(TripStop tripStop) {
        return tripStopRepository.findById(tripStop.getId()).orElseThrow();
    }

    protected void assertPersistedTripStopToMatchAllProperties(TripStop expectedTripStop) {
        assertTripStopAllPropertiesEquals(expectedTripStop, getPersistedTripStop(expectedTripStop));
    }

    protected void assertPersistedTripStopToMatchUpdatableProperties(TripStop expectedTripStop) {
        assertTripStopAllUpdatablePropertiesEquals(expectedTripStop, getPersistedTripStop(expectedTripStop));
    }
}
