package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.ProductItemAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.ProductItem;
import com.jio.tmsapp.repository.ProductItemRepository;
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
 * Integration tests for the {@link ProductItemResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ProductItemResourceIT {

    private static final String DEFAULT_ITEM_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ITEM_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_DEFAULT_QTY = 1;
    private static final Integer UPDATED_DEFAULT_QTY = 2;

    private static final Double DEFAULT_PRICE = 1D;
    private static final Double UPDATED_PRICE = 2D;

    private static final String ENTITY_API_URL = "/api/product-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductItemRepository productItemRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductItemMockMvc;

    private ProductItem productItem;

    private ProductItem insertedProductItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductItem createEntity() {
        return new ProductItem()
            .itemName(DEFAULT_ITEM_NAME)
            .description(DEFAULT_DESCRIPTION)
            .defaultQty(DEFAULT_DEFAULT_QTY)
            .price(DEFAULT_PRICE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductItem createUpdatedEntity() {
        return new ProductItem()
            .itemName(UPDATED_ITEM_NAME)
            .description(UPDATED_DESCRIPTION)
            .defaultQty(UPDATED_DEFAULT_QTY)
            .price(UPDATED_PRICE);
    }

    @BeforeEach
    void initTest() {
        productItem = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProductItem != null) {
            productItemRepository.delete(insertedProductItem);
            insertedProductItem = null;
        }
    }

    @Test
    @Transactional
    void createProductItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductItem
        var returnedProductItem = om.readValue(
            restProductItemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productItem)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductItem.class
        );

        // Validate the ProductItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertProductItemUpdatableFieldsEquals(returnedProductItem, getPersistedProductItem(returnedProductItem));

        insertedProductItem = returnedProductItem;
    }

    @Test
    @Transactional
    void createProductItemWithExistingId() throws Exception {
        // Create the ProductItem with an existing ID
        productItem.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productItem)))
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProductItems() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get all the productItemList
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].itemName").value(hasItem(DEFAULT_ITEM_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].defaultQty").value(hasItem(DEFAULT_DEFAULT_QTY)))
            .andExpect(jsonPath("$.[*].price").value(hasItem(DEFAULT_PRICE)));
    }

    @Test
    @Transactional
    void getProductItem() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        // Get the productItem
        restProductItemMockMvc
            .perform(get(ENTITY_API_URL_ID, productItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productItem.getId().intValue()))
            .andExpect(jsonPath("$.itemName").value(DEFAULT_ITEM_NAME))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.defaultQty").value(DEFAULT_DEFAULT_QTY))
            .andExpect(jsonPath("$.price").value(DEFAULT_PRICE));
    }

    @Test
    @Transactional
    void getNonExistingProductItem() throws Exception {
        // Get the productItem
        restProductItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductItem() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productItem
        ProductItem updatedProductItem = productItemRepository.findById(productItem.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProductItem are not directly saved in db
        em.detach(updatedProductItem);
        updatedProductItem
            .itemName(UPDATED_ITEM_NAME)
            .description(UPDATED_DESCRIPTION)
            .defaultQty(UPDATED_DEFAULT_QTY)
            .price(UPDATED_PRICE);

        restProductItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedProductItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedProductItem))
            )
            .andExpect(status().isOk());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductItemToMatchAllProperties(updatedProductItem);
    }

    @Test
    @Transactional
    void putNonExistingProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productItem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductItemWithPatch() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productItem using partial update
        ProductItem partialUpdatedProductItem = new ProductItem();
        partialUpdatedProductItem.setId(productItem.getId());

        partialUpdatedProductItem.itemName(UPDATED_ITEM_NAME).description(UPDATED_DESCRIPTION);

        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductItem))
            )
            .andExpect(status().isOk());

        // Validate the ProductItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductItem, productItem),
            getPersistedProductItem(productItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductItemWithPatch() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productItem using partial update
        ProductItem partialUpdatedProductItem = new ProductItem();
        partialUpdatedProductItem.setId(productItem.getId());

        partialUpdatedProductItem
            .itemName(UPDATED_ITEM_NAME)
            .description(UPDATED_DESCRIPTION)
            .defaultQty(UPDATED_DEFAULT_QTY)
            .price(UPDATED_PRICE);

        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductItem))
            )
            .andExpect(status().isOk());

        // Validate the ProductItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductItemUpdatableFieldsEquals(partialUpdatedProductItem, getPersistedProductItem(partialUpdatedProductItem));
    }

    @Test
    @Transactional
    void patchNonExistingProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductItemMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productItem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductItem() throws Exception {
        // Initialize the database
        insertedProductItem = productItemRepository.saveAndFlush(productItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productItem
        restProductItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, productItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productItemRepository.count();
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

    protected ProductItem getPersistedProductItem(ProductItem productItem) {
        return productItemRepository.findById(productItem.getId()).orElseThrow();
    }

    protected void assertPersistedProductItemToMatchAllProperties(ProductItem expectedProductItem) {
        assertProductItemAllPropertiesEquals(expectedProductItem, getPersistedProductItem(expectedProductItem));
    }

    protected void assertPersistedProductItemToMatchUpdatableProperties(ProductItem expectedProductItem) {
        assertProductItemAllUpdatablePropertiesEquals(expectedProductItem, getPersistedProductItem(expectedProductItem));
    }
}
