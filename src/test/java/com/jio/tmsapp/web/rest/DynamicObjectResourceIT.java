package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.DynamicObjectAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.DynamicObject;
import com.jio.tmsapp.domain.enumeration.DataType;
import com.jio.tmsapp.repository.DynamicObjectRepository;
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
 * Integration tests for the {@link DynamicObjectResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DynamicObjectResourceIT {

    private static final String DEFAULT_DATA_KEY = "AAAAAAAAAA";
    private static final String UPDATED_DATA_KEY = "BBBBBBBBBB";

    private static final String DEFAULT_DATA_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_DATA_VALUE = "BBBBBBBBBB";

    private static final DataType DEFAULT_VALUE_DATA_TYPE = DataType.DString;
    private static final DataType UPDATED_VALUE_DATA_TYPE = DataType.DByte;

    private static final String ENTITY_API_URL = "/api/dynamic-objects";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DynamicObjectRepository dynamicObjectRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDynamicObjectMockMvc;

    private DynamicObject dynamicObject;

    private DynamicObject insertedDynamicObject;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DynamicObject createEntity() {
        return new DynamicObject().dataKey(DEFAULT_DATA_KEY).dataValue(DEFAULT_DATA_VALUE).valueDataType(DEFAULT_VALUE_DATA_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DynamicObject createUpdatedEntity() {
        return new DynamicObject().dataKey(UPDATED_DATA_KEY).dataValue(UPDATED_DATA_VALUE).valueDataType(UPDATED_VALUE_DATA_TYPE);
    }

    @BeforeEach
    void initTest() {
        dynamicObject = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDynamicObject != null) {
            dynamicObjectRepository.delete(insertedDynamicObject);
            insertedDynamicObject = null;
        }
    }

    @Test
    @Transactional
    void createDynamicObject() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DynamicObject
        var returnedDynamicObject = om.readValue(
            restDynamicObjectMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dynamicObject)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DynamicObject.class
        );

        // Validate the DynamicObject in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertDynamicObjectUpdatableFieldsEquals(returnedDynamicObject, getPersistedDynamicObject(returnedDynamicObject));

        insertedDynamicObject = returnedDynamicObject;
    }

    @Test
    @Transactional
    void createDynamicObjectWithExistingId() throws Exception {
        // Create the DynamicObject with an existing ID
        dynamicObject.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDynamicObjectMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dynamicObject)))
            .andExpect(status().isBadRequest());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDynamicObjects() throws Exception {
        // Initialize the database
        insertedDynamicObject = dynamicObjectRepository.saveAndFlush(dynamicObject);

        // Get all the dynamicObjectList
        restDynamicObjectMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dynamicObject.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataKey").value(hasItem(DEFAULT_DATA_KEY)))
            .andExpect(jsonPath("$.[*].dataValue").value(hasItem(DEFAULT_DATA_VALUE)))
            .andExpect(jsonPath("$.[*].valueDataType").value(hasItem(DEFAULT_VALUE_DATA_TYPE.toString())));
    }

    @Test
    @Transactional
    void getDynamicObject() throws Exception {
        // Initialize the database
        insertedDynamicObject = dynamicObjectRepository.saveAndFlush(dynamicObject);

        // Get the dynamicObject
        restDynamicObjectMockMvc
            .perform(get(ENTITY_API_URL_ID, dynamicObject.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dynamicObject.getId().intValue()))
            .andExpect(jsonPath("$.dataKey").value(DEFAULT_DATA_KEY))
            .andExpect(jsonPath("$.dataValue").value(DEFAULT_DATA_VALUE))
            .andExpect(jsonPath("$.valueDataType").value(DEFAULT_VALUE_DATA_TYPE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingDynamicObject() throws Exception {
        // Get the dynamicObject
        restDynamicObjectMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDynamicObject() throws Exception {
        // Initialize the database
        insertedDynamicObject = dynamicObjectRepository.saveAndFlush(dynamicObject);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dynamicObject
        DynamicObject updatedDynamicObject = dynamicObjectRepository.findById(dynamicObject.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDynamicObject are not directly saved in db
        em.detach(updatedDynamicObject);
        updatedDynamicObject.dataKey(UPDATED_DATA_KEY).dataValue(UPDATED_DATA_VALUE).valueDataType(UPDATED_VALUE_DATA_TYPE);

        restDynamicObjectMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedDynamicObject.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedDynamicObject))
            )
            .andExpect(status().isOk());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDynamicObjectToMatchAllProperties(updatedDynamicObject);
    }

    @Test
    @Transactional
    void putNonExistingDynamicObject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicObject.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDynamicObjectMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dynamicObject.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dynamicObject))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDynamicObject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicObject.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicObjectMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dynamicObject))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDynamicObject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicObject.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicObjectMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dynamicObject)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDynamicObjectWithPatch() throws Exception {
        // Initialize the database
        insertedDynamicObject = dynamicObjectRepository.saveAndFlush(dynamicObject);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dynamicObject using partial update
        DynamicObject partialUpdatedDynamicObject = new DynamicObject();
        partialUpdatedDynamicObject.setId(dynamicObject.getId());

        partialUpdatedDynamicObject.dataKey(UPDATED_DATA_KEY).dataValue(UPDATED_DATA_VALUE).valueDataType(UPDATED_VALUE_DATA_TYPE);

        restDynamicObjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDynamicObject.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDynamicObject))
            )
            .andExpect(status().isOk());

        // Validate the DynamicObject in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDynamicObjectUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDynamicObject, dynamicObject),
            getPersistedDynamicObject(dynamicObject)
        );
    }

    @Test
    @Transactional
    void fullUpdateDynamicObjectWithPatch() throws Exception {
        // Initialize the database
        insertedDynamicObject = dynamicObjectRepository.saveAndFlush(dynamicObject);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dynamicObject using partial update
        DynamicObject partialUpdatedDynamicObject = new DynamicObject();
        partialUpdatedDynamicObject.setId(dynamicObject.getId());

        partialUpdatedDynamicObject.dataKey(UPDATED_DATA_KEY).dataValue(UPDATED_DATA_VALUE).valueDataType(UPDATED_VALUE_DATA_TYPE);

        restDynamicObjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDynamicObject.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDynamicObject))
            )
            .andExpect(status().isOk());

        // Validate the DynamicObject in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDynamicObjectUpdatableFieldsEquals(partialUpdatedDynamicObject, getPersistedDynamicObject(partialUpdatedDynamicObject));
    }

    @Test
    @Transactional
    void patchNonExistingDynamicObject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicObject.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDynamicObjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dynamicObject.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dynamicObject))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDynamicObject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicObject.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicObjectMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dynamicObject))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDynamicObject() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicObject.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicObjectMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dynamicObject)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DynamicObject in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDynamicObject() throws Exception {
        // Initialize the database
        insertedDynamicObject = dynamicObjectRepository.saveAndFlush(dynamicObject);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dynamicObject
        restDynamicObjectMockMvc
            .perform(delete(ENTITY_API_URL_ID, dynamicObject.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dynamicObjectRepository.count();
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

    protected DynamicObject getPersistedDynamicObject(DynamicObject dynamicObject) {
        return dynamicObjectRepository.findById(dynamicObject.getId()).orElseThrow();
    }

    protected void assertPersistedDynamicObjectToMatchAllProperties(DynamicObject expectedDynamicObject) {
        assertDynamicObjectAllPropertiesEquals(expectedDynamicObject, getPersistedDynamicObject(expectedDynamicObject));
    }

    protected void assertPersistedDynamicObjectToMatchUpdatableProperties(DynamicObject expectedDynamicObject) {
        assertDynamicObjectAllUpdatablePropertiesEquals(expectedDynamicObject, getPersistedDynamicObject(expectedDynamicObject));
    }
}
