package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.PaymentListAsserts.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.PaymentList;
import com.jio.tmsapp.repository.PaymentListRepository;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link PaymentListResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PaymentListResourceIT {

    private static final String ENTITY_API_URL = "/api/payment-lists";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PaymentListRepository paymentListRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPaymentListMockMvc;

    private PaymentList paymentList;

    private PaymentList insertedPaymentList;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PaymentList createEntity() {
        return new PaymentList();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PaymentList createUpdatedEntity() {
        return new PaymentList();
    }

    @BeforeEach
    void initTest() {
        paymentList = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPaymentList != null) {
            paymentListRepository.delete(insertedPaymentList);
            insertedPaymentList = null;
        }
    }

    @Test
    @Transactional
    void createPaymentList() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PaymentList
        var returnedPaymentList = om.readValue(
            restPaymentListMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentList)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PaymentList.class
        );

        // Validate the PaymentList in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertPaymentListUpdatableFieldsEquals(returnedPaymentList, getPersistedPaymentList(returnedPaymentList));

        insertedPaymentList = returnedPaymentList;
    }

    @Test
    @Transactional
    void createPaymentListWithExistingId() throws Exception {
        // Create the PaymentList with an existing ID
        paymentList.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPaymentListMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentList)))
            .andExpect(status().isBadRequest());

        // Validate the PaymentList in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllPaymentLists() throws Exception {
        // Initialize the database
        insertedPaymentList = paymentListRepository.saveAndFlush(paymentList);

        // Get all the paymentListList
        restPaymentListMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(paymentList.getId().intValue())));
    }

    @Test
    @Transactional
    void getPaymentList() throws Exception {
        // Initialize the database
        insertedPaymentList = paymentListRepository.saveAndFlush(paymentList);

        // Get the paymentList
        restPaymentListMockMvc
            .perform(get(ENTITY_API_URL_ID, paymentList.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(paymentList.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingPaymentList() throws Exception {
        // Get the paymentList
        restPaymentListMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void deletePaymentList() throws Exception {
        // Initialize the database
        insertedPaymentList = paymentListRepository.saveAndFlush(paymentList);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the paymentList
        restPaymentListMockMvc
            .perform(delete(ENTITY_API_URL_ID, paymentList.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return paymentListRepository.count();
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

    protected PaymentList getPersistedPaymentList(PaymentList paymentList) {
        return paymentListRepository.findById(paymentList.getId()).orElseThrow();
    }

    protected void assertPersistedPaymentListToMatchAllProperties(PaymentList expectedPaymentList) {
        assertPaymentListAllPropertiesEquals(expectedPaymentList, getPersistedPaymentList(expectedPaymentList));
    }

    protected void assertPersistedPaymentListToMatchUpdatableProperties(PaymentList expectedPaymentList) {
        assertPaymentListAllUpdatablePropertiesEquals(expectedPaymentList, getPersistedPaymentList(expectedPaymentList));
    }
}
