package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.FileEnvelopeAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.FileEnvelope;
import com.jio.tmsapp.repository.FileEnvelopeRepository;
import com.jio.tmsapp.service.FileEnvelopeService;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link FileEnvelopeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FileEnvelopeResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESC = "AAAAAAAAAA";
    private static final String UPDATED_DESC = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/file-envelopes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FileEnvelopeRepository fileEnvelopeRepository;

    @Mock
    private FileEnvelopeRepository fileEnvelopeRepositoryMock;

    @Mock
    private FileEnvelopeService fileEnvelopeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFileEnvelopeMockMvc;

    private FileEnvelope fileEnvelope;

    private FileEnvelope insertedFileEnvelope;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FileEnvelope createEntity() {
        return new FileEnvelope().name(DEFAULT_NAME).desc(DEFAULT_DESC);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FileEnvelope createUpdatedEntity() {
        return new FileEnvelope().name(UPDATED_NAME).desc(UPDATED_DESC);
    }

    @BeforeEach
    void initTest() {
        fileEnvelope = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFileEnvelope != null) {
            fileEnvelopeRepository.delete(insertedFileEnvelope);
            insertedFileEnvelope = null;
        }
    }

    @Test
    @Transactional
    void createFileEnvelope() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FileEnvelope
        var returnedFileEnvelope = om.readValue(
            restFileEnvelopeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileEnvelope)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FileEnvelope.class
        );

        // Validate the FileEnvelope in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFileEnvelopeUpdatableFieldsEquals(returnedFileEnvelope, getPersistedFileEnvelope(returnedFileEnvelope));

        insertedFileEnvelope = returnedFileEnvelope;
    }

    @Test
    @Transactional
    void createFileEnvelopeWithExistingId() throws Exception {
        // Create the FileEnvelope with an existing ID
        fileEnvelope.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFileEnvelopeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileEnvelope)))
            .andExpect(status().isBadRequest());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllFileEnvelopes() throws Exception {
        // Initialize the database
        insertedFileEnvelope = fileEnvelopeRepository.saveAndFlush(fileEnvelope);

        // Get all the fileEnvelopeList
        restFileEnvelopeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fileEnvelope.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].desc").value(hasItem(DEFAULT_DESC)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFileEnvelopesWithEagerRelationshipsIsEnabled() throws Exception {
        when(fileEnvelopeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFileEnvelopeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(fileEnvelopeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFileEnvelopesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(fileEnvelopeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFileEnvelopeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(fileEnvelopeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFileEnvelope() throws Exception {
        // Initialize the database
        insertedFileEnvelope = fileEnvelopeRepository.saveAndFlush(fileEnvelope);

        // Get the fileEnvelope
        restFileEnvelopeMockMvc
            .perform(get(ENTITY_API_URL_ID, fileEnvelope.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fileEnvelope.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.desc").value(DEFAULT_DESC));
    }

    @Test
    @Transactional
    void getNonExistingFileEnvelope() throws Exception {
        // Get the fileEnvelope
        restFileEnvelopeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFileEnvelope() throws Exception {
        // Initialize the database
        insertedFileEnvelope = fileEnvelopeRepository.saveAndFlush(fileEnvelope);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fileEnvelope
        FileEnvelope updatedFileEnvelope = fileEnvelopeRepository.findById(fileEnvelope.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFileEnvelope are not directly saved in db
        em.detach(updatedFileEnvelope);
        updatedFileEnvelope.name(UPDATED_NAME).desc(UPDATED_DESC);

        restFileEnvelopeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFileEnvelope.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFileEnvelope))
            )
            .andExpect(status().isOk());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFileEnvelopeToMatchAllProperties(updatedFileEnvelope);
    }

    @Test
    @Transactional
    void putNonExistingFileEnvelope() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileEnvelope.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFileEnvelopeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fileEnvelope.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fileEnvelope))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFileEnvelope() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileEnvelope.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileEnvelopeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fileEnvelope))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFileEnvelope() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileEnvelope.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileEnvelopeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileEnvelope)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFileEnvelopeWithPatch() throws Exception {
        // Initialize the database
        insertedFileEnvelope = fileEnvelopeRepository.saveAndFlush(fileEnvelope);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fileEnvelope using partial update
        FileEnvelope partialUpdatedFileEnvelope = new FileEnvelope();
        partialUpdatedFileEnvelope.setId(fileEnvelope.getId());

        restFileEnvelopeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFileEnvelope.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFileEnvelope))
            )
            .andExpect(status().isOk());

        // Validate the FileEnvelope in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFileEnvelopeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFileEnvelope, fileEnvelope),
            getPersistedFileEnvelope(fileEnvelope)
        );
    }

    @Test
    @Transactional
    void fullUpdateFileEnvelopeWithPatch() throws Exception {
        // Initialize the database
        insertedFileEnvelope = fileEnvelopeRepository.saveAndFlush(fileEnvelope);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fileEnvelope using partial update
        FileEnvelope partialUpdatedFileEnvelope = new FileEnvelope();
        partialUpdatedFileEnvelope.setId(fileEnvelope.getId());

        partialUpdatedFileEnvelope.name(UPDATED_NAME).desc(UPDATED_DESC);

        restFileEnvelopeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFileEnvelope.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFileEnvelope))
            )
            .andExpect(status().isOk());

        // Validate the FileEnvelope in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFileEnvelopeUpdatableFieldsEquals(partialUpdatedFileEnvelope, getPersistedFileEnvelope(partialUpdatedFileEnvelope));
    }

    @Test
    @Transactional
    void patchNonExistingFileEnvelope() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileEnvelope.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFileEnvelopeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fileEnvelope.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fileEnvelope))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFileEnvelope() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileEnvelope.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileEnvelopeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fileEnvelope))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFileEnvelope() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileEnvelope.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileEnvelopeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fileEnvelope)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FileEnvelope in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFileEnvelope() throws Exception {
        // Initialize the database
        insertedFileEnvelope = fileEnvelopeRepository.saveAndFlush(fileEnvelope);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fileEnvelope
        restFileEnvelopeMockMvc
            .perform(delete(ENTITY_API_URL_ID, fileEnvelope.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fileEnvelopeRepository.count();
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

    protected FileEnvelope getPersistedFileEnvelope(FileEnvelope fileEnvelope) {
        return fileEnvelopeRepository.findById(fileEnvelope.getId()).orElseThrow();
    }

    protected void assertPersistedFileEnvelopeToMatchAllProperties(FileEnvelope expectedFileEnvelope) {
        assertFileEnvelopeAllPropertiesEquals(expectedFileEnvelope, getPersistedFileEnvelope(expectedFileEnvelope));
    }

    protected void assertPersistedFileEnvelopeToMatchUpdatableProperties(FileEnvelope expectedFileEnvelope) {
        assertFileEnvelopeAllUpdatablePropertiesEquals(expectedFileEnvelope, getPersistedFileEnvelope(expectedFileEnvelope));
    }
}
