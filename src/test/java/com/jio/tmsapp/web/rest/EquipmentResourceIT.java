package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.EquipmentAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Equipment;
import com.jio.tmsapp.domain.enumeration.EquipmentEnum;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import com.jio.tmsapp.repository.EquipmentRepository;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.ZoneId;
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
 * Integration tests for the {@link EquipmentResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EquipmentResourceIT {

    private static final String DEFAULT_ENUMBER = "AAAAAAAAAA";
    private static final String UPDATED_ENUMBER = "BBBBBBBBBB";

    private static final EquipmentEnum DEFAULT_TYPE = EquipmentEnum.TRAILER;
    private static final EquipmentEnum UPDATED_TYPE = EquipmentEnum.CONTAINER;

    private static final String DEFAULT_OWNERSHIPTYPE = "AAAAAAAAAA";
    private static final String UPDATED_OWNERSHIPTYPE = "BBBBBBBBBB";

    private static final ToggleStatus DEFAULT_STATUS = ToggleStatus.ACTIVE;
    private static final ToggleStatus UPDATED_STATUS = ToggleStatus.INACTIVE;

    private static final String DEFAULT_VIN = "AAAAAAAAAA";
    private static final String UPDATED_VIN = "BBBBBBBBBB";

    private static final String DEFAULT_MAKE = "AAAAAAAAAA";
    private static final String UPDATED_MAKE = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL = "AAAAAAAAAA";
    private static final String UPDATED_MODEL = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_YEAR = "AAAAAAAAAA";
    private static final String UPDATED_YEAR = "BBBBBBBBBB";

    private static final String DEFAULT_YEAR_PURCHASED = "AAAAAAAAAA";
    private static final String UPDATED_YEAR_PURCHASED = "BBBBBBBBBB";

    private static final String DEFAULT_LICENSE_PLATE_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_LICENSE_PLATE_NUMBER = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_LICENSE_PLATE_EXP = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LICENSE_PLATE_EXP = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_INSPECTION_STICKER_EXP = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INSPECTION_STICKER_EXP = LocalDate.now(ZoneId.systemDefault());

    private static final String ENTITY_API_URL = "/api/equipment";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEquipmentMockMvc;

    private Equipment equipment;

    private Equipment insertedEquipment;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Equipment createEntity() {
        return new Equipment()
            .enumber(DEFAULT_ENUMBER)
            .type(DEFAULT_TYPE)
            .ownershiptype(DEFAULT_OWNERSHIPTYPE)
            .status(DEFAULT_STATUS)
            .vin(DEFAULT_VIN)
            .make(DEFAULT_MAKE)
            .model(DEFAULT_MODEL)
            .description(DEFAULT_DESCRIPTION)
            .year(DEFAULT_YEAR)
            .yearPurchased(DEFAULT_YEAR_PURCHASED)
            .licensePlateNumber(DEFAULT_LICENSE_PLATE_NUMBER)
            .licensePlateExp(DEFAULT_LICENSE_PLATE_EXP)
            .inspectionStickerExp(DEFAULT_INSPECTION_STICKER_EXP);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Equipment createUpdatedEntity() {
        return new Equipment()
            .enumber(UPDATED_ENUMBER)
            .type(UPDATED_TYPE)
            .ownershiptype(UPDATED_OWNERSHIPTYPE)
            .status(UPDATED_STATUS)
            .vin(UPDATED_VIN)
            .make(UPDATED_MAKE)
            .model(UPDATED_MODEL)
            .description(UPDATED_DESCRIPTION)
            .year(UPDATED_YEAR)
            .yearPurchased(UPDATED_YEAR_PURCHASED)
            .licensePlateNumber(UPDATED_LICENSE_PLATE_NUMBER)
            .licensePlateExp(UPDATED_LICENSE_PLATE_EXP)
            .inspectionStickerExp(UPDATED_INSPECTION_STICKER_EXP);
    }

    @BeforeEach
    void initTest() {
        equipment = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEquipment != null) {
            equipmentRepository.delete(insertedEquipment);
            insertedEquipment = null;
        }
    }

    @Test
    @Transactional
    void createEquipment() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Equipment
        var returnedEquipment = om.readValue(
            restEquipmentMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipment)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Equipment.class
        );

        // Validate the Equipment in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertEquipmentUpdatableFieldsEquals(returnedEquipment, getPersistedEquipment(returnedEquipment));

        insertedEquipment = returnedEquipment;
    }

    @Test
    @Transactional
    void createEquipmentWithExistingId() throws Exception {
        // Create the Equipment with an existing ID
        equipment.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEquipmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipment)))
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].enumber").value(hasItem(DEFAULT_ENUMBER)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].ownershiptype").value(hasItem(DEFAULT_OWNERSHIPTYPE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].vin").value(hasItem(DEFAULT_VIN)))
            .andExpect(jsonPath("$.[*].make").value(hasItem(DEFAULT_MAKE)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].year").value(hasItem(DEFAULT_YEAR)))
            .andExpect(jsonPath("$.[*].yearPurchased").value(hasItem(DEFAULT_YEAR_PURCHASED)))
            .andExpect(jsonPath("$.[*].licensePlateNumber").value(hasItem(DEFAULT_LICENSE_PLATE_NUMBER)))
            .andExpect(jsonPath("$.[*].licensePlateExp").value(hasItem(DEFAULT_LICENSE_PLATE_EXP.toString())))
            .andExpect(jsonPath("$.[*].inspectionStickerExp").value(hasItem(DEFAULT_INSPECTION_STICKER_EXP.toString())));
    }

    @Test
    @Transactional
    void getEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get the equipment
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL_ID, equipment.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(equipment.getId().intValue()))
            .andExpect(jsonPath("$.enumber").value(DEFAULT_ENUMBER))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE.toString()))
            .andExpect(jsonPath("$.ownershiptype").value(DEFAULT_OWNERSHIPTYPE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.vin").value(DEFAULT_VIN))
            .andExpect(jsonPath("$.make").value(DEFAULT_MAKE))
            .andExpect(jsonPath("$.model").value(DEFAULT_MODEL))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.year").value(DEFAULT_YEAR))
            .andExpect(jsonPath("$.yearPurchased").value(DEFAULT_YEAR_PURCHASED))
            .andExpect(jsonPath("$.licensePlateNumber").value(DEFAULT_LICENSE_PLATE_NUMBER))
            .andExpect(jsonPath("$.licensePlateExp").value(DEFAULT_LICENSE_PLATE_EXP.toString()))
            .andExpect(jsonPath("$.inspectionStickerExp").value(DEFAULT_INSPECTION_STICKER_EXP.toString()));
    }

    @Test
    @Transactional
    void getNonExistingEquipment() throws Exception {
        // Get the equipment
        restEquipmentMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipment
        Equipment updatedEquipment = equipmentRepository.findById(equipment.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEquipment are not directly saved in db
        em.detach(updatedEquipment);
        updatedEquipment
            .enumber(UPDATED_ENUMBER)
            .type(UPDATED_TYPE)
            .ownershiptype(UPDATED_OWNERSHIPTYPE)
            .status(UPDATED_STATUS)
            .vin(UPDATED_VIN)
            .make(UPDATED_MAKE)
            .model(UPDATED_MODEL)
            .description(UPDATED_DESCRIPTION)
            .year(UPDATED_YEAR)
            .yearPurchased(UPDATED_YEAR_PURCHASED)
            .licensePlateNumber(UPDATED_LICENSE_PLATE_NUMBER)
            .licensePlateExp(UPDATED_LICENSE_PLATE_EXP)
            .inspectionStickerExp(UPDATED_INSPECTION_STICKER_EXP);

        restEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedEquipment.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedEquipment))
            )
            .andExpect(status().isOk());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEquipmentToMatchAllProperties(updatedEquipment);
    }

    @Test
    @Transactional
    void putNonExistingEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipment.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipment))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipment))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipment)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipment using partial update
        Equipment partialUpdatedEquipment = new Equipment();
        partialUpdatedEquipment.setId(equipment.getId());

        partialUpdatedEquipment
            .type(UPDATED_TYPE)
            .description(UPDATED_DESCRIPTION)
            .year(UPDATED_YEAR)
            .yearPurchased(UPDATED_YEAR_PURCHASED)
            .licensePlateNumber(UPDATED_LICENSE_PLATE_NUMBER)
            .inspectionStickerExp(UPDATED_INSPECTION_STICKER_EXP);

        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipment))
            )
            .andExpect(status().isOk());

        // Validate the Equipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEquipment, equipment),
            getPersistedEquipment(equipment)
        );
    }

    @Test
    @Transactional
    void fullUpdateEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipment using partial update
        Equipment partialUpdatedEquipment = new Equipment();
        partialUpdatedEquipment.setId(equipment.getId());

        partialUpdatedEquipment
            .enumber(UPDATED_ENUMBER)
            .type(UPDATED_TYPE)
            .ownershiptype(UPDATED_OWNERSHIPTYPE)
            .status(UPDATED_STATUS)
            .vin(UPDATED_VIN)
            .make(UPDATED_MAKE)
            .model(UPDATED_MODEL)
            .description(UPDATED_DESCRIPTION)
            .year(UPDATED_YEAR)
            .yearPurchased(UPDATED_YEAR_PURCHASED)
            .licensePlateNumber(UPDATED_LICENSE_PLATE_NUMBER)
            .licensePlateExp(UPDATED_LICENSE_PLATE_EXP)
            .inspectionStickerExp(UPDATED_INSPECTION_STICKER_EXP);

        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipment))
            )
            .andExpect(status().isOk());

        // Validate the Equipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentUpdatableFieldsEquals(partialUpdatedEquipment, getPersistedEquipment(partialUpdatedEquipment));
    }

    @Test
    @Transactional
    void patchNonExistingEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, equipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipment))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipment))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(equipment)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the equipment
        restEquipmentMockMvc
            .perform(delete(ENTITY_API_URL_ID, equipment.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return equipmentRepository.count();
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

    protected Equipment getPersistedEquipment(Equipment equipment) {
        return equipmentRepository.findById(equipment.getId()).orElseThrow();
    }

    protected void assertPersistedEquipmentToMatchAllProperties(Equipment expectedEquipment) {
        assertEquipmentAllPropertiesEquals(expectedEquipment, getPersistedEquipment(expectedEquipment));
    }

    protected void assertPersistedEquipmentToMatchUpdatableProperties(Equipment expectedEquipment) {
        assertEquipmentAllUpdatablePropertiesEquals(expectedEquipment, getPersistedEquipment(expectedEquipment));
    }
}
