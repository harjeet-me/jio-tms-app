package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.ContactListAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.ContactList;
import com.jio.tmsapp.repository.ContactListRepository;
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
 * Integration tests for the {@link ContactListResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ContactListResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/contact-lists";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ContactListRepository contactListRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restContactListMockMvc;

    private ContactList contactList;

    private ContactList insertedContactList;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ContactList createEntity() {
        return new ContactList().name(DEFAULT_NAME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ContactList createUpdatedEntity() {
        return new ContactList().name(UPDATED_NAME);
    }

    @BeforeEach
    void initTest() {
        contactList = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedContactList != null) {
            contactListRepository.delete(insertedContactList);
            insertedContactList = null;
        }
    }

    @Test
    @Transactional
    void createContactList() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ContactList
        var returnedContactList = om.readValue(
            restContactListMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactList)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ContactList.class
        );

        // Validate the ContactList in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertContactListUpdatableFieldsEquals(returnedContactList, getPersistedContactList(returnedContactList));

        insertedContactList = returnedContactList;
    }

    @Test
    @Transactional
    void createContactListWithExistingId() throws Exception {
        // Create the ContactList with an existing ID
        contactList.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restContactListMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactList)))
            .andExpect(status().isBadRequest());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllContactLists() throws Exception {
        // Initialize the database
        insertedContactList = contactListRepository.saveAndFlush(contactList);

        // Get all the contactListList
        restContactListMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(contactList.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)));
    }

    @Test
    @Transactional
    void getContactList() throws Exception {
        // Initialize the database
        insertedContactList = contactListRepository.saveAndFlush(contactList);

        // Get the contactList
        restContactListMockMvc
            .perform(get(ENTITY_API_URL_ID, contactList.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(contactList.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME));
    }

    @Test
    @Transactional
    void getNonExistingContactList() throws Exception {
        // Get the contactList
        restContactListMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingContactList() throws Exception {
        // Initialize the database
        insertedContactList = contactListRepository.saveAndFlush(contactList);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the contactList
        ContactList updatedContactList = contactListRepository.findById(contactList.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedContactList are not directly saved in db
        em.detach(updatedContactList);
        updatedContactList.name(UPDATED_NAME);

        restContactListMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedContactList.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedContactList))
            )
            .andExpect(status().isOk());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedContactListToMatchAllProperties(updatedContactList);
    }

    @Test
    @Transactional
    void putNonExistingContactList() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactList.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restContactListMockMvc
            .perform(
                put(ENTITY_API_URL_ID, contactList.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(contactList))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchContactList() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactList.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactListMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(contactList))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamContactList() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactList.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactListMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactList)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateContactListWithPatch() throws Exception {
        // Initialize the database
        insertedContactList = contactListRepository.saveAndFlush(contactList);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the contactList using partial update
        ContactList partialUpdatedContactList = new ContactList();
        partialUpdatedContactList.setId(contactList.getId());

        partialUpdatedContactList.name(UPDATED_NAME);

        restContactListMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedContactList.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedContactList))
            )
            .andExpect(status().isOk());

        // Validate the ContactList in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertContactListUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedContactList, contactList),
            getPersistedContactList(contactList)
        );
    }

    @Test
    @Transactional
    void fullUpdateContactListWithPatch() throws Exception {
        // Initialize the database
        insertedContactList = contactListRepository.saveAndFlush(contactList);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the contactList using partial update
        ContactList partialUpdatedContactList = new ContactList();
        partialUpdatedContactList.setId(contactList.getId());

        partialUpdatedContactList.name(UPDATED_NAME);

        restContactListMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedContactList.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedContactList))
            )
            .andExpect(status().isOk());

        // Validate the ContactList in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertContactListUpdatableFieldsEquals(partialUpdatedContactList, getPersistedContactList(partialUpdatedContactList));
    }

    @Test
    @Transactional
    void patchNonExistingContactList() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactList.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restContactListMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, contactList.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(contactList))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchContactList() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactList.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactListMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(contactList))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamContactList() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactList.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactListMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(contactList)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ContactList in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteContactList() throws Exception {
        // Initialize the database
        insertedContactList = contactListRepository.saveAndFlush(contactList);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the contactList
        restContactListMockMvc
            .perform(delete(ENTITY_API_URL_ID, contactList.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return contactListRepository.count();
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

    protected ContactList getPersistedContactList(ContactList contactList) {
        return contactListRepository.findById(contactList.getId()).orElseThrow();
    }

    protected void assertPersistedContactListToMatchAllProperties(ContactList expectedContactList) {
        assertContactListAllPropertiesEquals(expectedContactList, getPersistedContactList(expectedContactList));
    }

    protected void assertPersistedContactListToMatchUpdatableProperties(ContactList expectedContactList) {
        assertContactListAllUpdatablePropertiesEquals(expectedContactList, getPersistedContactList(expectedContactList));
    }
}
