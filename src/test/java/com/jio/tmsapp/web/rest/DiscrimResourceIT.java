package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.DiscrimAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Discrim;
import com.jio.tmsapp.repository.DiscrimRepository;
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
 * Integration tests for the {@link DiscrimResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DiscrimResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/discrims";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DiscrimRepository discrimRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDiscrimMockMvc;

    private Discrim discrim;

    private Discrim insertedDiscrim;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Discrim createEntity() {
        return new Discrim().name(DEFAULT_NAME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Discrim createUpdatedEntity() {
        return new Discrim().name(UPDATED_NAME);
    }

    @BeforeEach
    void initTest() {
        discrim = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDiscrim != null) {
            discrimRepository.delete(insertedDiscrim);
            insertedDiscrim = null;
        }
    }

    @Test
    @Transactional
    void createDiscrim() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Discrim
        var returnedDiscrim = om.readValue(
            restDiscrimMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(discrim)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Discrim.class
        );

        // Validate the Discrim in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertDiscrimUpdatableFieldsEquals(returnedDiscrim, getPersistedDiscrim(returnedDiscrim));

        insertedDiscrim = returnedDiscrim;
    }

    @Test
    @Transactional
    void createDiscrimWithExistingId() throws Exception {
        // Create the Discrim with an existing ID
        discrim.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDiscrimMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(discrim)))
            .andExpect(status().isBadRequest());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDiscrims() throws Exception {
        // Initialize the database
        insertedDiscrim = discrimRepository.saveAndFlush(discrim);

        // Get all the discrimList
        restDiscrimMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(discrim.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)));
    }

    @Test
    @Transactional
    void getDiscrim() throws Exception {
        // Initialize the database
        insertedDiscrim = discrimRepository.saveAndFlush(discrim);

        // Get the discrim
        restDiscrimMockMvc
            .perform(get(ENTITY_API_URL_ID, discrim.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(discrim.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME));
    }

    @Test
    @Transactional
    void getNonExistingDiscrim() throws Exception {
        // Get the discrim
        restDiscrimMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDiscrim() throws Exception {
        // Initialize the database
        insertedDiscrim = discrimRepository.saveAndFlush(discrim);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the discrim
        Discrim updatedDiscrim = discrimRepository.findById(discrim.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDiscrim are not directly saved in db
        em.detach(updatedDiscrim);
        updatedDiscrim.name(UPDATED_NAME);

        restDiscrimMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedDiscrim.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedDiscrim))
            )
            .andExpect(status().isOk());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDiscrimToMatchAllProperties(updatedDiscrim);
    }

    @Test
    @Transactional
    void putNonExistingDiscrim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        discrim.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDiscrimMockMvc
            .perform(put(ENTITY_API_URL_ID, discrim.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(discrim)))
            .andExpect(status().isBadRequest());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDiscrim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        discrim.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiscrimMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(discrim))
            )
            .andExpect(status().isBadRequest());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDiscrim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        discrim.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiscrimMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(discrim)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDiscrimWithPatch() throws Exception {
        // Initialize the database
        insertedDiscrim = discrimRepository.saveAndFlush(discrim);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the discrim using partial update
        Discrim partialUpdatedDiscrim = new Discrim();
        partialUpdatedDiscrim.setId(discrim.getId());

        partialUpdatedDiscrim.name(UPDATED_NAME);

        restDiscrimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDiscrim.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDiscrim))
            )
            .andExpect(status().isOk());

        // Validate the Discrim in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDiscrimUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedDiscrim, discrim), getPersistedDiscrim(discrim));
    }

    @Test
    @Transactional
    void fullUpdateDiscrimWithPatch() throws Exception {
        // Initialize the database
        insertedDiscrim = discrimRepository.saveAndFlush(discrim);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the discrim using partial update
        Discrim partialUpdatedDiscrim = new Discrim();
        partialUpdatedDiscrim.setId(discrim.getId());

        partialUpdatedDiscrim.name(UPDATED_NAME);

        restDiscrimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDiscrim.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDiscrim))
            )
            .andExpect(status().isOk());

        // Validate the Discrim in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDiscrimUpdatableFieldsEquals(partialUpdatedDiscrim, getPersistedDiscrim(partialUpdatedDiscrim));
    }

    @Test
    @Transactional
    void patchNonExistingDiscrim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        discrim.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDiscrimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, discrim.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(discrim))
            )
            .andExpect(status().isBadRequest());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDiscrim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        discrim.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiscrimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(discrim))
            )
            .andExpect(status().isBadRequest());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDiscrim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        discrim.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiscrimMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(discrim)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Discrim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDiscrim() throws Exception {
        // Initialize the database
        insertedDiscrim = discrimRepository.saveAndFlush(discrim);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the discrim
        restDiscrimMockMvc
            .perform(delete(ENTITY_API_URL_ID, discrim.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return discrimRepository.count();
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

    protected Discrim getPersistedDiscrim(Discrim discrim) {
        return discrimRepository.findById(discrim.getId()).orElseThrow();
    }

    protected void assertPersistedDiscrimToMatchAllProperties(Discrim expectedDiscrim) {
        assertDiscrimAllPropertiesEquals(expectedDiscrim, getPersistedDiscrim(expectedDiscrim));
    }

    protected void assertPersistedDiscrimToMatchUpdatableProperties(Discrim expectedDiscrim) {
        assertDiscrimAllUpdatablePropertiesEquals(expectedDiscrim, getPersistedDiscrim(expectedDiscrim));
    }
}
