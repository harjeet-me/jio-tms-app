package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.CommodityAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Commodity;
import com.jio.tmsapp.repository.CommodityRepository;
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
 * Integration tests for the {@link CommodityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CommodityResourceIT {

    private static final Double DEFAULT_WEIGHT = 1D;
    private static final Double UPDATED_WEIGHT = 2D;

    private static final Double DEFAULT_LOAD_VALUE = 1D;
    private static final Double UPDATED_LOAD_VALUE = 2D;

    private static final String ENTITY_API_URL = "/api/commodities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CommodityRepository commodityRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCommodityMockMvc;

    private Commodity commodity;

    private Commodity insertedCommodity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Commodity createEntity() {
        return new Commodity().weight(DEFAULT_WEIGHT).loadValue(DEFAULT_LOAD_VALUE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Commodity createUpdatedEntity() {
        return new Commodity().weight(UPDATED_WEIGHT).loadValue(UPDATED_LOAD_VALUE);
    }

    @BeforeEach
    void initTest() {
        commodity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCommodity != null) {
            commodityRepository.delete(insertedCommodity);
            insertedCommodity = null;
        }
    }

    @Test
    @Transactional
    void createCommodity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Commodity
        var returnedCommodity = om.readValue(
            restCommodityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(commodity)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Commodity.class
        );

        // Validate the Commodity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertCommodityUpdatableFieldsEquals(returnedCommodity, getPersistedCommodity(returnedCommodity));

        insertedCommodity = returnedCommodity;
    }

    @Test
    @Transactional
    void createCommodityWithExistingId() throws Exception {
        // Create the Commodity with an existing ID
        commodity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCommodityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(commodity)))
            .andExpect(status().isBadRequest());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCommodities() throws Exception {
        // Initialize the database
        insertedCommodity = commodityRepository.saveAndFlush(commodity);

        // Get all the commodityList
        restCommodityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(commodity.getId().intValue())))
            .andExpect(jsonPath("$.[*].weight").value(hasItem(DEFAULT_WEIGHT)))
            .andExpect(jsonPath("$.[*].loadValue").value(hasItem(DEFAULT_LOAD_VALUE)));
    }

    @Test
    @Transactional
    void getCommodity() throws Exception {
        // Initialize the database
        insertedCommodity = commodityRepository.saveAndFlush(commodity);

        // Get the commodity
        restCommodityMockMvc
            .perform(get(ENTITY_API_URL_ID, commodity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(commodity.getId().intValue()))
            .andExpect(jsonPath("$.weight").value(DEFAULT_WEIGHT))
            .andExpect(jsonPath("$.loadValue").value(DEFAULT_LOAD_VALUE));
    }

    @Test
    @Transactional
    void getNonExistingCommodity() throws Exception {
        // Get the commodity
        restCommodityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCommodity() throws Exception {
        // Initialize the database
        insertedCommodity = commodityRepository.saveAndFlush(commodity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the commodity
        Commodity updatedCommodity = commodityRepository.findById(commodity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCommodity are not directly saved in db
        em.detach(updatedCommodity);
        updatedCommodity.weight(UPDATED_WEIGHT).loadValue(UPDATED_LOAD_VALUE);

        restCommodityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedCommodity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedCommodity))
            )
            .andExpect(status().isOk());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCommodityToMatchAllProperties(updatedCommodity);
    }

    @Test
    @Transactional
    void putNonExistingCommodity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        commodity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCommodityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, commodity.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(commodity))
            )
            .andExpect(status().isBadRequest());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCommodity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        commodity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCommodityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(commodity))
            )
            .andExpect(status().isBadRequest());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCommodity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        commodity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCommodityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(commodity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCommodityWithPatch() throws Exception {
        // Initialize the database
        insertedCommodity = commodityRepository.saveAndFlush(commodity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the commodity using partial update
        Commodity partialUpdatedCommodity = new Commodity();
        partialUpdatedCommodity.setId(commodity.getId());

        partialUpdatedCommodity.weight(UPDATED_WEIGHT);

        restCommodityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCommodity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCommodity))
            )
            .andExpect(status().isOk());

        // Validate the Commodity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCommodityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCommodity, commodity),
            getPersistedCommodity(commodity)
        );
    }

    @Test
    @Transactional
    void fullUpdateCommodityWithPatch() throws Exception {
        // Initialize the database
        insertedCommodity = commodityRepository.saveAndFlush(commodity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the commodity using partial update
        Commodity partialUpdatedCommodity = new Commodity();
        partialUpdatedCommodity.setId(commodity.getId());

        partialUpdatedCommodity.weight(UPDATED_WEIGHT).loadValue(UPDATED_LOAD_VALUE);

        restCommodityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCommodity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCommodity))
            )
            .andExpect(status().isOk());

        // Validate the Commodity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCommodityUpdatableFieldsEquals(partialUpdatedCommodity, getPersistedCommodity(partialUpdatedCommodity));
    }

    @Test
    @Transactional
    void patchNonExistingCommodity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        commodity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCommodityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, commodity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(commodity))
            )
            .andExpect(status().isBadRequest());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCommodity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        commodity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCommodityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(commodity))
            )
            .andExpect(status().isBadRequest());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCommodity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        commodity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCommodityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(commodity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Commodity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCommodity() throws Exception {
        // Initialize the database
        insertedCommodity = commodityRepository.saveAndFlush(commodity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the commodity
        restCommodityMockMvc
            .perform(delete(ENTITY_API_URL_ID, commodity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return commodityRepository.count();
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

    protected Commodity getPersistedCommodity(Commodity commodity) {
        return commodityRepository.findById(commodity.getId()).orElseThrow();
    }

    protected void assertPersistedCommodityToMatchAllProperties(Commodity expectedCommodity) {
        assertCommodityAllPropertiesEquals(expectedCommodity, getPersistedCommodity(expectedCommodity));
    }

    protected void assertPersistedCommodityToMatchUpdatableProperties(Commodity expectedCommodity) {
        assertCommodityAllUpdatablePropertiesEquals(expectedCommodity, getPersistedCommodity(expectedCommodity));
    }
}
