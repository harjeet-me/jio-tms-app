package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.FileSystemAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.FileSystem;
import com.jio.tmsapp.repository.FileSystemRepository;
import jakarta.persistence.EntityManager;
import java.util.Base64;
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
 * Integration tests for the {@link FileSystemResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FileSystemResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final byte[] DEFAULT_DATA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_DATA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_DATA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_DATA_CONTENT_TYPE = "image/png";

    private static final Boolean DEFAULT_EXT = false;
    private static final Boolean UPDATED_EXT = true;

    private static final String DEFAULT_EXT_DIRCTORY = "AAAAAAAAAA";
    private static final String UPDATED_EXT_DIRCTORY = "BBBBBBBBBB";

    private static final String DEFAULT_URL = "AAAAAAAAAA";
    private static final String UPDATED_URL = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/file-systems";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FileSystemRepository fileSystemRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFileSystemMockMvc;

    private FileSystem fileSystem;

    private FileSystem insertedFileSystem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FileSystem createEntity() {
        return new FileSystem()
            .name(DEFAULT_NAME)
            .data(DEFAULT_DATA)
            .dataContentType(DEFAULT_DATA_CONTENT_TYPE)
            .ext(DEFAULT_EXT)
            .extDirctory(DEFAULT_EXT_DIRCTORY)
            .url(DEFAULT_URL);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FileSystem createUpdatedEntity() {
        return new FileSystem()
            .name(UPDATED_NAME)
            .data(UPDATED_DATA)
            .dataContentType(UPDATED_DATA_CONTENT_TYPE)
            .ext(UPDATED_EXT)
            .extDirctory(UPDATED_EXT_DIRCTORY)
            .url(UPDATED_URL);
    }

    @BeforeEach
    void initTest() {
        fileSystem = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFileSystem != null) {
            fileSystemRepository.delete(insertedFileSystem);
            insertedFileSystem = null;
        }
    }

    @Test
    @Transactional
    void createFileSystem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FileSystem
        var returnedFileSystem = om.readValue(
            restFileSystemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileSystem)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FileSystem.class
        );

        // Validate the FileSystem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFileSystemUpdatableFieldsEquals(returnedFileSystem, getPersistedFileSystem(returnedFileSystem));

        insertedFileSystem = returnedFileSystem;
    }

    @Test
    @Transactional
    void createFileSystemWithExistingId() throws Exception {
        // Create the FileSystem with an existing ID
        fileSystem.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFileSystemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileSystem)))
            .andExpect(status().isBadRequest());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllFileSystems() throws Exception {
        // Initialize the database
        insertedFileSystem = fileSystemRepository.saveAndFlush(fileSystem);

        // Get all the fileSystemList
        restFileSystemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fileSystem.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].dataContentType").value(hasItem(DEFAULT_DATA_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].data").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_DATA))))
            .andExpect(jsonPath("$.[*].ext").value(hasItem(DEFAULT_EXT)))
            .andExpect(jsonPath("$.[*].extDirctory").value(hasItem(DEFAULT_EXT_DIRCTORY)))
            .andExpect(jsonPath("$.[*].url").value(hasItem(DEFAULT_URL)));
    }

    @Test
    @Transactional
    void getFileSystem() throws Exception {
        // Initialize the database
        insertedFileSystem = fileSystemRepository.saveAndFlush(fileSystem);

        // Get the fileSystem
        restFileSystemMockMvc
            .perform(get(ENTITY_API_URL_ID, fileSystem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fileSystem.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.dataContentType").value(DEFAULT_DATA_CONTENT_TYPE))
            .andExpect(jsonPath("$.data").value(Base64.getEncoder().encodeToString(DEFAULT_DATA)))
            .andExpect(jsonPath("$.ext").value(DEFAULT_EXT))
            .andExpect(jsonPath("$.extDirctory").value(DEFAULT_EXT_DIRCTORY))
            .andExpect(jsonPath("$.url").value(DEFAULT_URL));
    }

    @Test
    @Transactional
    void getNonExistingFileSystem() throws Exception {
        // Get the fileSystem
        restFileSystemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFileSystem() throws Exception {
        // Initialize the database
        insertedFileSystem = fileSystemRepository.saveAndFlush(fileSystem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fileSystem
        FileSystem updatedFileSystem = fileSystemRepository.findById(fileSystem.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFileSystem are not directly saved in db
        em.detach(updatedFileSystem);
        updatedFileSystem
            .name(UPDATED_NAME)
            .data(UPDATED_DATA)
            .dataContentType(UPDATED_DATA_CONTENT_TYPE)
            .ext(UPDATED_EXT)
            .extDirctory(UPDATED_EXT_DIRCTORY)
            .url(UPDATED_URL);

        restFileSystemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFileSystem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFileSystem))
            )
            .andExpect(status().isOk());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFileSystemToMatchAllProperties(updatedFileSystem);
    }

    @Test
    @Transactional
    void putNonExistingFileSystem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileSystem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFileSystemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fileSystem.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileSystem))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFileSystem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileSystem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileSystemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fileSystem))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFileSystem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileSystem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileSystemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fileSystem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFileSystemWithPatch() throws Exception {
        // Initialize the database
        insertedFileSystem = fileSystemRepository.saveAndFlush(fileSystem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fileSystem using partial update
        FileSystem partialUpdatedFileSystem = new FileSystem();
        partialUpdatedFileSystem.setId(fileSystem.getId());

        partialUpdatedFileSystem.name(UPDATED_NAME).data(UPDATED_DATA).dataContentType(UPDATED_DATA_CONTENT_TYPE).ext(UPDATED_EXT);

        restFileSystemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFileSystem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFileSystem))
            )
            .andExpect(status().isOk());

        // Validate the FileSystem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFileSystemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFileSystem, fileSystem),
            getPersistedFileSystem(fileSystem)
        );
    }

    @Test
    @Transactional
    void fullUpdateFileSystemWithPatch() throws Exception {
        // Initialize the database
        insertedFileSystem = fileSystemRepository.saveAndFlush(fileSystem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fileSystem using partial update
        FileSystem partialUpdatedFileSystem = new FileSystem();
        partialUpdatedFileSystem.setId(fileSystem.getId());

        partialUpdatedFileSystem
            .name(UPDATED_NAME)
            .data(UPDATED_DATA)
            .dataContentType(UPDATED_DATA_CONTENT_TYPE)
            .ext(UPDATED_EXT)
            .extDirctory(UPDATED_EXT_DIRCTORY)
            .url(UPDATED_URL);

        restFileSystemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFileSystem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFileSystem))
            )
            .andExpect(status().isOk());

        // Validate the FileSystem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFileSystemUpdatableFieldsEquals(partialUpdatedFileSystem, getPersistedFileSystem(partialUpdatedFileSystem));
    }

    @Test
    @Transactional
    void patchNonExistingFileSystem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileSystem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFileSystemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fileSystem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fileSystem))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFileSystem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileSystem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileSystemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fileSystem))
            )
            .andExpect(status().isBadRequest());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFileSystem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fileSystem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFileSystemMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fileSystem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FileSystem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFileSystem() throws Exception {
        // Initialize the database
        insertedFileSystem = fileSystemRepository.saveAndFlush(fileSystem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fileSystem
        restFileSystemMockMvc
            .perform(delete(ENTITY_API_URL_ID, fileSystem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fileSystemRepository.count();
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

    protected FileSystem getPersistedFileSystem(FileSystem fileSystem) {
        return fileSystemRepository.findById(fileSystem.getId()).orElseThrow();
    }

    protected void assertPersistedFileSystemToMatchAllProperties(FileSystem expectedFileSystem) {
        assertFileSystemAllPropertiesEquals(expectedFileSystem, getPersistedFileSystem(expectedFileSystem));
    }

    protected void assertPersistedFileSystemToMatchUpdatableProperties(FileSystem expectedFileSystem) {
        assertFileSystemAllUpdatablePropertiesEquals(expectedFileSystem, getPersistedFileSystem(expectedFileSystem));
    }
}
