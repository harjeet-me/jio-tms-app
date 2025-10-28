package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.AuditInfoAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.AuditInfo;
import com.jio.tmsapp.repository.AuditInfoRepository;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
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
 * Integration tests for the {@link AuditInfoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AuditInfoResourceIT {

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/audit-infos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AuditInfoRepository auditInfoRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAuditInfoMockMvc;

    private AuditInfo auditInfo;

    private AuditInfo insertedAuditInfo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AuditInfo createEntity() {
        return new AuditInfo()
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AuditInfo createUpdatedEntity() {
        return new AuditInfo()
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);
    }

    @BeforeEach
    void initTest() {
        auditInfo = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAuditInfo != null) {
            auditInfoRepository.delete(insertedAuditInfo);
            insertedAuditInfo = null;
        }
    }

    @Test
    @Transactional
    void createAuditInfo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AuditInfo
        var returnedAuditInfo = om.readValue(
            restAuditInfoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditInfo)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AuditInfo.class
        );

        // Validate the AuditInfo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertAuditInfoUpdatableFieldsEquals(returnedAuditInfo, getPersistedAuditInfo(returnedAuditInfo));

        insertedAuditInfo = returnedAuditInfo;
    }

    @Test
    @Transactional
    void createAuditInfoWithExistingId() throws Exception {
        // Create the AuditInfo with an existing ID
        auditInfo.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAuditInfoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditInfo)))
            .andExpect(status().isBadRequest());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAuditInfos() throws Exception {
        // Initialize the database
        insertedAuditInfo = auditInfoRepository.saveAndFlush(auditInfo);

        // Get all the auditInfoList
        restAuditInfoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(auditInfo.getId().intValue())))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)));
    }

    @Test
    @Transactional
    void getAuditInfo() throws Exception {
        // Initialize the database
        insertedAuditInfo = auditInfoRepository.saveAndFlush(auditInfo);

        // Get the auditInfo
        restAuditInfoMockMvc
            .perform(get(ENTITY_API_URL_ID, auditInfo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(auditInfo.getId().intValue()))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY));
    }

    @Test
    @Transactional
    void getNonExistingAuditInfo() throws Exception {
        // Get the auditInfo
        restAuditInfoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAuditInfo() throws Exception {
        // Initialize the database
        insertedAuditInfo = auditInfoRepository.saveAndFlush(auditInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the auditInfo
        AuditInfo updatedAuditInfo = auditInfoRepository.findById(auditInfo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAuditInfo are not directly saved in db
        em.detach(updatedAuditInfo);
        updatedAuditInfo
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restAuditInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedAuditInfo.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedAuditInfo))
            )
            .andExpect(status().isOk());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAuditInfoToMatchAllProperties(updatedAuditInfo);
    }

    @Test
    @Transactional
    void putNonExistingAuditInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditInfo.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAuditInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, auditInfo.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditInfo))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAuditInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditInfo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(auditInfo))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAuditInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditInfo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditInfoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditInfo)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAuditInfoWithPatch() throws Exception {
        // Initialize the database
        insertedAuditInfo = auditInfoRepository.saveAndFlush(auditInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the auditInfo using partial update
        AuditInfo partialUpdatedAuditInfo = new AuditInfo();
        partialUpdatedAuditInfo.setId(auditInfo.getId());

        partialUpdatedAuditInfo
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restAuditInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAuditInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAuditInfo))
            )
            .andExpect(status().isOk());

        // Validate the AuditInfo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAuditInfoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAuditInfo, auditInfo),
            getPersistedAuditInfo(auditInfo)
        );
    }

    @Test
    @Transactional
    void fullUpdateAuditInfoWithPatch() throws Exception {
        // Initialize the database
        insertedAuditInfo = auditInfoRepository.saveAndFlush(auditInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the auditInfo using partial update
        AuditInfo partialUpdatedAuditInfo = new AuditInfo();
        partialUpdatedAuditInfo.setId(auditInfo.getId());

        partialUpdatedAuditInfo
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restAuditInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAuditInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAuditInfo))
            )
            .andExpect(status().isOk());

        // Validate the AuditInfo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAuditInfoUpdatableFieldsEquals(partialUpdatedAuditInfo, getPersistedAuditInfo(partialUpdatedAuditInfo));
    }

    @Test
    @Transactional
    void patchNonExistingAuditInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditInfo.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAuditInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, auditInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(auditInfo))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAuditInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditInfo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(auditInfo))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAuditInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditInfo.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditInfoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(auditInfo)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AuditInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAuditInfo() throws Exception {
        // Initialize the database
        insertedAuditInfo = auditInfoRepository.saveAndFlush(auditInfo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the auditInfo
        restAuditInfoMockMvc
            .perform(delete(ENTITY_API_URL_ID, auditInfo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return auditInfoRepository.count();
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

    protected AuditInfo getPersistedAuditInfo(AuditInfo auditInfo) {
        return auditInfoRepository.findById(auditInfo.getId()).orElseThrow();
    }

    protected void assertPersistedAuditInfoToMatchAllProperties(AuditInfo expectedAuditInfo) {
        assertAuditInfoAllPropertiesEquals(expectedAuditInfo, getPersistedAuditInfo(expectedAuditInfo));
    }

    protected void assertPersistedAuditInfoToMatchUpdatableProperties(AuditInfo expectedAuditInfo) {
        assertAuditInfoAllUpdatablePropertiesEquals(expectedAuditInfo, getPersistedAuditInfo(expectedAuditInfo));
    }
}
