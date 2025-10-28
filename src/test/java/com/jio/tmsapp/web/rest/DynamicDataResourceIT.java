package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.DynamicDataAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.DynamicData;
import com.jio.tmsapp.repository.DynamicDataRepository;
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
 * Integration tests for the {@link DynamicDataResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DynamicDataResourceIT {

    private static final String DEFAULT_DESC = "AAAAAAAAAA";
    private static final String UPDATED_DESC = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/dynamic-data";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DynamicDataRepository dynamicDataRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDynamicDataMockMvc;

    private DynamicData dynamicData;

    private DynamicData insertedDynamicData;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DynamicData createEntity() {
        return new DynamicData().desc(DEFAULT_DESC);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DynamicData createUpdatedEntity() {
        return new DynamicData().desc(UPDATED_DESC);
    }

    @BeforeEach
    void initTest() {
        dynamicData = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDynamicData != null) {
            dynamicDataRepository.delete(insertedDynamicData);
            insertedDynamicData = null;
        }
    }

    @Test
    @Transactional
    void createDynamicData() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DynamicData
        var returnedDynamicData = om.readValue(
            restDynamicDataMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dynamicData)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DynamicData.class
        );

        // Validate the DynamicData in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertDynamicDataUpdatableFieldsEquals(returnedDynamicData, getPersistedDynamicData(returnedDynamicData));

        insertedDynamicData = returnedDynamicData;
    }

    @Test
    @Transactional
    void createDynamicDataWithExistingId() throws Exception {
        // Create the DynamicData with an existing ID
        dynamicData.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDynamicDataMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dynamicData)))
            .andExpect(status().isBadRequest());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDynamicData() throws Exception {
        // Initialize the database
        insertedDynamicData = dynamicDataRepository.saveAndFlush(dynamicData);

        // Get all the dynamicDataList
        restDynamicDataMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dynamicData.getId().intValue())))
            .andExpect(jsonPath("$.[*].desc").value(hasItem(DEFAULT_DESC)));
    }

    @Test
    @Transactional
    void getDynamicData() throws Exception {
        // Initialize the database
        insertedDynamicData = dynamicDataRepository.saveAndFlush(dynamicData);

        // Get the dynamicData
        restDynamicDataMockMvc
            .perform(get(ENTITY_API_URL_ID, dynamicData.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dynamicData.getId().intValue()))
            .andExpect(jsonPath("$.desc").value(DEFAULT_DESC));
    }

    @Test
    @Transactional
    void getNonExistingDynamicData() throws Exception {
        // Get the dynamicData
        restDynamicDataMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDynamicData() throws Exception {
        // Initialize the database
        insertedDynamicData = dynamicDataRepository.saveAndFlush(dynamicData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dynamicData
        DynamicData updatedDynamicData = dynamicDataRepository.findById(dynamicData.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDynamicData are not directly saved in db
        em.detach(updatedDynamicData);
        updatedDynamicData.desc(UPDATED_DESC);

        restDynamicDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedDynamicData.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedDynamicData))
            )
            .andExpect(status().isOk());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDynamicDataToMatchAllProperties(updatedDynamicData);
    }

    @Test
    @Transactional
    void putNonExistingDynamicData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicData.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDynamicDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dynamicData.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dynamicData))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDynamicData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicData.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dynamicData))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDynamicData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicData.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicDataMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dynamicData)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDynamicDataWithPatch() throws Exception {
        // Initialize the database
        insertedDynamicData = dynamicDataRepository.saveAndFlush(dynamicData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dynamicData using partial update
        DynamicData partialUpdatedDynamicData = new DynamicData();
        partialUpdatedDynamicData.setId(dynamicData.getId());

        partialUpdatedDynamicData.desc(UPDATED_DESC);

        restDynamicDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDynamicData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDynamicData))
            )
            .andExpect(status().isOk());

        // Validate the DynamicData in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDynamicDataUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDynamicData, dynamicData),
            getPersistedDynamicData(dynamicData)
        );
    }

    @Test
    @Transactional
    void fullUpdateDynamicDataWithPatch() throws Exception {
        // Initialize the database
        insertedDynamicData = dynamicDataRepository.saveAndFlush(dynamicData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dynamicData using partial update
        DynamicData partialUpdatedDynamicData = new DynamicData();
        partialUpdatedDynamicData.setId(dynamicData.getId());

        partialUpdatedDynamicData.desc(UPDATED_DESC);

        restDynamicDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDynamicData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDynamicData))
            )
            .andExpect(status().isOk());

        // Validate the DynamicData in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDynamicDataUpdatableFieldsEquals(partialUpdatedDynamicData, getPersistedDynamicData(partialUpdatedDynamicData));
    }

    @Test
    @Transactional
    void patchNonExistingDynamicData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicData.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDynamicDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dynamicData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dynamicData))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDynamicData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicData.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dynamicData))
            )
            .andExpect(status().isBadRequest());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDynamicData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dynamicData.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDynamicDataMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dynamicData)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DynamicData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDynamicData() throws Exception {
        // Initialize the database
        insertedDynamicData = dynamicDataRepository.saveAndFlush(dynamicData);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dynamicData
        restDynamicDataMockMvc
            .perform(delete(ENTITY_API_URL_ID, dynamicData.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dynamicDataRepository.count();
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

    protected DynamicData getPersistedDynamicData(DynamicData dynamicData) {
        return dynamicDataRepository.findById(dynamicData.getId()).orElseThrow();
    }

    protected void assertPersistedDynamicDataToMatchAllProperties(DynamicData expectedDynamicData) {
        assertDynamicDataAllPropertiesEquals(expectedDynamicData, getPersistedDynamicData(expectedDynamicData));
    }

    protected void assertPersistedDynamicDataToMatchUpdatableProperties(DynamicData expectedDynamicData) {
        assertDynamicDataAllUpdatablePropertiesEquals(expectedDynamicData, getPersistedDynamicData(expectedDynamicData));
    }
}
