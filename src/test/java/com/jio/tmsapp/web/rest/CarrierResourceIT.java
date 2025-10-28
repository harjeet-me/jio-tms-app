package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.CarrierAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.jio.tmsapp.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Carrier;
import com.jio.tmsapp.domain.enumeration.CURRENCY;
import com.jio.tmsapp.domain.enumeration.CountryEnum;
import com.jio.tmsapp.domain.enumeration.Designation;
import com.jio.tmsapp.domain.enumeration.PreffredContactType;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import com.jio.tmsapp.repository.CarrierRepository;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link CarrierResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CarrierResourceIT {

    private static final String DEFAULT_COMPANY = "AAAAAAAAAA";
    private static final String UPDATED_COMPANY = "BBBBBBBBBB";

    private static final String DEFAULT_FIRST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_NAME = "BBBBBBBBBB";

    private static final Designation DEFAULT_CONTACT_DESIGNATION = Designation.MANAGER;
    private static final Designation UPDATED_CONTACT_DESIGNATION = Designation.ACCOUNTANT;

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final Long DEFAULT_PHONE_NUMBER = 1L;
    private static final Long UPDATED_PHONE_NUMBER = 2L;

    private static final Long DEFAULT_PHONE_NUMBER_EXT = 1L;
    private static final Long UPDATED_PHONE_NUMBER_EXT = 2L;

    private static final PreffredContactType DEFAULT_PREFFRED_CONTACT_TYPE = PreffredContactType.PHONE;
    private static final PreffredContactType UPDATED_PREFFRED_CONTACT_TYPE = PreffredContactType.EMAIL;

    private static final String DEFAULT_WEBSITE = "AAAAAAAAAA";
    private static final String UPDATED_WEBSITE = "BBBBBBBBBB";

    private static final String DEFAULT_ALTERNATE_CONTACT_PERSON = "AAAAAAAAAA";
    private static final String UPDATED_ALTERNATE_CONTACT_PERSON = "BBBBBBBBBB";

    private static final Long DEFAULT_ALTERNATE_CONTACT_NUMBER = 1L;
    private static final Long UPDATED_ALTERNATE_CONTACT_NUMBER = 2L;

    private static final Long DEFAULT_ALTERNATE_PHONE_NUMBER_EXTENTION = 1L;
    private static final Long UPDATED_ALTERNATE_PHONE_NUMBER_EXTENTION = 2L;

    private static final String DEFAULT_ALTERNATE_CONTACT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_ALTERNATE_CONTACT_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_PREFERRED_CONTACT_TIME = "AAAAAAAAAA";
    private static final String UPDATED_PREFERRED_CONTACT_TIME = "BBBBBBBBBB";

    private static final Long DEFAULT_FAX = 1L;
    private static final Long UPDATED_FAX = 2L;

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_STREET_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_STREET_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_CITY = "AAAAAAAAAA";
    private static final String UPDATED_CITY = "BBBBBBBBBB";

    private static final String DEFAULT_STATE_PROVINCE = "AAAAAAAAAA";
    private static final String UPDATED_STATE_PROVINCE = "BBBBBBBBBB";

    private static final CountryEnum DEFAULT_COUNTRY = CountryEnum.USA;
    private static final CountryEnum UPDATED_COUNTRY = CountryEnum.CANADA;

    private static final String DEFAULT_POSTAL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_POSTAL_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DOT = "AAAAAAAAAA";
    private static final String UPDATED_DOT = "BBBBBBBBBB";

    private static final Long DEFAULT_MC = 1L;
    private static final Long UPDATED_MC = 2L;

    private static final String DEFAULT_TAX_ID = "AAAAAAAAAA";
    private static final String UPDATED_TAX_ID = "BBBBBBBBBB";

    private static final byte[] DEFAULT_COMPANY_LOGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_COMPANY_LOGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_COMPANY_LOGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_COMPANY_LOGO_CONTENT_TYPE = "image/png";

    private static final LocalDate DEFAULT_CUSTOMER_SINCE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_CUSTOMER_SINCE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final byte[] DEFAULT_CONTRACT = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_CONTRACT = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_CONTRACT_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_CONTRACT_CONTENT_TYPE = "image/png";

    private static final ToggleStatus DEFAULT_STATUS = ToggleStatus.ACTIVE;
    private static final ToggleStatus UPDATED_STATUS = ToggleStatus.INACTIVE;

    private static final CURRENCY DEFAULT_PREFFRED_CURRENCY = CURRENCY.USD;
    private static final CURRENCY UPDATED_PREFFRED_CURRENCY = CURRENCY.CAD;

    private static final String DEFAULT_PAYTERMS = "AAAAAAAAAA";
    private static final String UPDATED_PAYTERMS = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_TIME_ZONE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_TIME_ZONE = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);

    private static final String ENTITY_API_URL = "/api/carriers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CarrierRepository carrierRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCarrierMockMvc;

    private Carrier carrier;

    private Carrier insertedCarrier;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Carrier createEntity() {
        return new Carrier()
            .company(DEFAULT_COMPANY)
            .firstName(DEFAULT_FIRST_NAME)
            .lastName(DEFAULT_LAST_NAME)
            .contactDesignation(DEFAULT_CONTACT_DESIGNATION)
            .email(DEFAULT_EMAIL)
            .phoneNumber(DEFAULT_PHONE_NUMBER)
            .phoneNumberExt(DEFAULT_PHONE_NUMBER_EXT)
            .preffredContactType(DEFAULT_PREFFRED_CONTACT_TYPE)
            .website(DEFAULT_WEBSITE)
            .alternateContactPerson(DEFAULT_ALTERNATE_CONTACT_PERSON)
            .alternateContactNumber(DEFAULT_ALTERNATE_CONTACT_NUMBER)
            .alternatePhoneNumberExtention(DEFAULT_ALTERNATE_PHONE_NUMBER_EXTENTION)
            .alternateContactEmail(DEFAULT_ALTERNATE_CONTACT_EMAIL)
            .preferredContactTime(DEFAULT_PREFERRED_CONTACT_TIME)
            .fax(DEFAULT_FAX)
            .address(DEFAULT_ADDRESS)
            .streetAddress(DEFAULT_STREET_ADDRESS)
            .city(DEFAULT_CITY)
            .stateProvince(DEFAULT_STATE_PROVINCE)
            .country(DEFAULT_COUNTRY)
            .postalCode(DEFAULT_POSTAL_CODE)
            .dot(DEFAULT_DOT)
            .mc(DEFAULT_MC)
            .taxId(DEFAULT_TAX_ID)
            .companyLogo(DEFAULT_COMPANY_LOGO)
            .companyLogoContentType(DEFAULT_COMPANY_LOGO_CONTENT_TYPE)
            .customerSince(DEFAULT_CUSTOMER_SINCE)
            .notes(DEFAULT_NOTES)
            .contract(DEFAULT_CONTRACT)
            .contractContentType(DEFAULT_CONTRACT_CONTENT_TYPE)
            .status(DEFAULT_STATUS)
            .preffredCurrency(DEFAULT_PREFFRED_CURRENCY)
            .payterms(DEFAULT_PAYTERMS)
            .timeZone(DEFAULT_TIME_ZONE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Carrier createUpdatedEntity() {
        return new Carrier()
            .company(UPDATED_COMPANY)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .contactDesignation(UPDATED_CONTACT_DESIGNATION)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .phoneNumberExt(UPDATED_PHONE_NUMBER_EXT)
            .preffredContactType(UPDATED_PREFFRED_CONTACT_TYPE)
            .website(UPDATED_WEBSITE)
            .alternateContactPerson(UPDATED_ALTERNATE_CONTACT_PERSON)
            .alternateContactNumber(UPDATED_ALTERNATE_CONTACT_NUMBER)
            .alternatePhoneNumberExtention(UPDATED_ALTERNATE_PHONE_NUMBER_EXTENTION)
            .alternateContactEmail(UPDATED_ALTERNATE_CONTACT_EMAIL)
            .preferredContactTime(UPDATED_PREFERRED_CONTACT_TIME)
            .fax(UPDATED_FAX)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .customerSince(UPDATED_CUSTOMER_SINCE)
            .notes(UPDATED_NOTES)
            .contract(UPDATED_CONTRACT)
            .contractContentType(UPDATED_CONTRACT_CONTENT_TYPE)
            .status(UPDATED_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY)
            .payterms(UPDATED_PAYTERMS)
            .timeZone(UPDATED_TIME_ZONE);
    }

    @BeforeEach
    void initTest() {
        carrier = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCarrier != null) {
            carrierRepository.delete(insertedCarrier);
            insertedCarrier = null;
        }
    }

    @Test
    @Transactional
    void createCarrier() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Carrier
        var returnedCarrier = om.readValue(
            restCarrierMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carrier)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Carrier.class
        );

        // Validate the Carrier in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertCarrierUpdatableFieldsEquals(returnedCarrier, getPersistedCarrier(returnedCarrier));

        insertedCarrier = returnedCarrier;
    }

    @Test
    @Transactional
    void createCarrierWithExistingId() throws Exception {
        // Create the Carrier with an existing ID
        carrier.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCarrierMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carrier)))
            .andExpect(status().isBadRequest());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCarriers() throws Exception {
        // Initialize the database
        insertedCarrier = carrierRepository.saveAndFlush(carrier);

        // Get all the carrierList
        restCarrierMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(carrier.getId().intValue())))
            .andExpect(jsonPath("$.[*].company").value(hasItem(DEFAULT_COMPANY)))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].contactDesignation").value(hasItem(DEFAULT_CONTACT_DESIGNATION.toString())))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].phoneNumber").value(hasItem(DEFAULT_PHONE_NUMBER.intValue())))
            .andExpect(jsonPath("$.[*].phoneNumberExt").value(hasItem(DEFAULT_PHONE_NUMBER_EXT.intValue())))
            .andExpect(jsonPath("$.[*].preffredContactType").value(hasItem(DEFAULT_PREFFRED_CONTACT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].website").value(hasItem(DEFAULT_WEBSITE)))
            .andExpect(jsonPath("$.[*].alternateContactPerson").value(hasItem(DEFAULT_ALTERNATE_CONTACT_PERSON)))
            .andExpect(jsonPath("$.[*].alternateContactNumber").value(hasItem(DEFAULT_ALTERNATE_CONTACT_NUMBER.intValue())))
            .andExpect(jsonPath("$.[*].alternatePhoneNumberExtention").value(hasItem(DEFAULT_ALTERNATE_PHONE_NUMBER_EXTENTION.intValue())))
            .andExpect(jsonPath("$.[*].alternateContactEmail").value(hasItem(DEFAULT_ALTERNATE_CONTACT_EMAIL)))
            .andExpect(jsonPath("$.[*].preferredContactTime").value(hasItem(DEFAULT_PREFERRED_CONTACT_TIME)))
            .andExpect(jsonPath("$.[*].fax").value(hasItem(DEFAULT_FAX.intValue())))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].streetAddress").value(hasItem(DEFAULT_STREET_ADDRESS)))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].stateProvince").value(hasItem(DEFAULT_STATE_PROVINCE)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY.toString())))
            .andExpect(jsonPath("$.[*].postalCode").value(hasItem(DEFAULT_POSTAL_CODE)))
            .andExpect(jsonPath("$.[*].dot").value(hasItem(DEFAULT_DOT)))
            .andExpect(jsonPath("$.[*].mc").value(hasItem(DEFAULT_MC.intValue())))
            .andExpect(jsonPath("$.[*].taxId").value(hasItem(DEFAULT_TAX_ID)))
            .andExpect(jsonPath("$.[*].companyLogoContentType").value(hasItem(DEFAULT_COMPANY_LOGO_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].companyLogo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_COMPANY_LOGO))))
            .andExpect(jsonPath("$.[*].customerSince").value(hasItem(DEFAULT_CUSTOMER_SINCE.toString())))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].contractContentType").value(hasItem(DEFAULT_CONTRACT_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].contract").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_CONTRACT))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].preffredCurrency").value(hasItem(DEFAULT_PREFFRED_CURRENCY.toString())))
            .andExpect(jsonPath("$.[*].payterms").value(hasItem(DEFAULT_PAYTERMS)))
            .andExpect(jsonPath("$.[*].timeZone").value(hasItem(sameInstant(DEFAULT_TIME_ZONE))));
    }

    @Test
    @Transactional
    void getCarrier() throws Exception {
        // Initialize the database
        insertedCarrier = carrierRepository.saveAndFlush(carrier);

        // Get the carrier
        restCarrierMockMvc
            .perform(get(ENTITY_API_URL_ID, carrier.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(carrier.getId().intValue()))
            .andExpect(jsonPath("$.company").value(DEFAULT_COMPANY))
            .andExpect(jsonPath("$.firstName").value(DEFAULT_FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(DEFAULT_LAST_NAME))
            .andExpect(jsonPath("$.contactDesignation").value(DEFAULT_CONTACT_DESIGNATION.toString()))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.phoneNumber").value(DEFAULT_PHONE_NUMBER.intValue()))
            .andExpect(jsonPath("$.phoneNumberExt").value(DEFAULT_PHONE_NUMBER_EXT.intValue()))
            .andExpect(jsonPath("$.preffredContactType").value(DEFAULT_PREFFRED_CONTACT_TYPE.toString()))
            .andExpect(jsonPath("$.website").value(DEFAULT_WEBSITE))
            .andExpect(jsonPath("$.alternateContactPerson").value(DEFAULT_ALTERNATE_CONTACT_PERSON))
            .andExpect(jsonPath("$.alternateContactNumber").value(DEFAULT_ALTERNATE_CONTACT_NUMBER.intValue()))
            .andExpect(jsonPath("$.alternatePhoneNumberExtention").value(DEFAULT_ALTERNATE_PHONE_NUMBER_EXTENTION.intValue()))
            .andExpect(jsonPath("$.alternateContactEmail").value(DEFAULT_ALTERNATE_CONTACT_EMAIL))
            .andExpect(jsonPath("$.preferredContactTime").value(DEFAULT_PREFERRED_CONTACT_TIME))
            .andExpect(jsonPath("$.fax").value(DEFAULT_FAX.intValue()))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.streetAddress").value(DEFAULT_STREET_ADDRESS))
            .andExpect(jsonPath("$.city").value(DEFAULT_CITY))
            .andExpect(jsonPath("$.stateProvince").value(DEFAULT_STATE_PROVINCE))
            .andExpect(jsonPath("$.country").value(DEFAULT_COUNTRY.toString()))
            .andExpect(jsonPath("$.postalCode").value(DEFAULT_POSTAL_CODE))
            .andExpect(jsonPath("$.dot").value(DEFAULT_DOT))
            .andExpect(jsonPath("$.mc").value(DEFAULT_MC.intValue()))
            .andExpect(jsonPath("$.taxId").value(DEFAULT_TAX_ID))
            .andExpect(jsonPath("$.companyLogoContentType").value(DEFAULT_COMPANY_LOGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.companyLogo").value(Base64.getEncoder().encodeToString(DEFAULT_COMPANY_LOGO)))
            .andExpect(jsonPath("$.customerSince").value(DEFAULT_CUSTOMER_SINCE.toString()))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.contractContentType").value(DEFAULT_CONTRACT_CONTENT_TYPE))
            .andExpect(jsonPath("$.contract").value(Base64.getEncoder().encodeToString(DEFAULT_CONTRACT)))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.preffredCurrency").value(DEFAULT_PREFFRED_CURRENCY.toString()))
            .andExpect(jsonPath("$.payterms").value(DEFAULT_PAYTERMS))
            .andExpect(jsonPath("$.timeZone").value(sameInstant(DEFAULT_TIME_ZONE)));
    }

    @Test
    @Transactional
    void getNonExistingCarrier() throws Exception {
        // Get the carrier
        restCarrierMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCarrier() throws Exception {
        // Initialize the database
        insertedCarrier = carrierRepository.saveAndFlush(carrier);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carrier
        Carrier updatedCarrier = carrierRepository.findById(carrier.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCarrier are not directly saved in db
        em.detach(updatedCarrier);
        updatedCarrier
            .company(UPDATED_COMPANY)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .contactDesignation(UPDATED_CONTACT_DESIGNATION)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .phoneNumberExt(UPDATED_PHONE_NUMBER_EXT)
            .preffredContactType(UPDATED_PREFFRED_CONTACT_TYPE)
            .website(UPDATED_WEBSITE)
            .alternateContactPerson(UPDATED_ALTERNATE_CONTACT_PERSON)
            .alternateContactNumber(UPDATED_ALTERNATE_CONTACT_NUMBER)
            .alternatePhoneNumberExtention(UPDATED_ALTERNATE_PHONE_NUMBER_EXTENTION)
            .alternateContactEmail(UPDATED_ALTERNATE_CONTACT_EMAIL)
            .preferredContactTime(UPDATED_PREFERRED_CONTACT_TIME)
            .fax(UPDATED_FAX)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .customerSince(UPDATED_CUSTOMER_SINCE)
            .notes(UPDATED_NOTES)
            .contract(UPDATED_CONTRACT)
            .contractContentType(UPDATED_CONTRACT_CONTENT_TYPE)
            .status(UPDATED_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY)
            .payterms(UPDATED_PAYTERMS)
            .timeZone(UPDATED_TIME_ZONE);

        restCarrierMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedCarrier.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedCarrier))
            )
            .andExpect(status().isOk());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCarrierToMatchAllProperties(updatedCarrier);
    }

    @Test
    @Transactional
    void putNonExistingCarrier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrier.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCarrierMockMvc
            .perform(put(ENTITY_API_URL_ID, carrier.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carrier)))
            .andExpect(status().isBadRequest());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCarrier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrier.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarrierMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(carrier))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCarrier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrier.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarrierMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carrier)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCarrierWithPatch() throws Exception {
        // Initialize the database
        insertedCarrier = carrierRepository.saveAndFlush(carrier);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carrier using partial update
        Carrier partialUpdatedCarrier = new Carrier();
        partialUpdatedCarrier.setId(carrier.getId());

        partialUpdatedCarrier
            .company(UPDATED_COMPANY)
            .contactDesignation(UPDATED_CONTACT_DESIGNATION)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .preffredContactType(UPDATED_PREFFRED_CONTACT_TYPE)
            .website(UPDATED_WEBSITE)
            .alternateContactPerson(UPDATED_ALTERNATE_CONTACT_PERSON)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .postalCode(UPDATED_POSTAL_CODE)
            .customerSince(UPDATED_CUSTOMER_SINCE)
            .contract(UPDATED_CONTRACT)
            .contractContentType(UPDATED_CONTRACT_CONTENT_TYPE)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY)
            .timeZone(UPDATED_TIME_ZONE);

        restCarrierMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCarrier.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCarrier))
            )
            .andExpect(status().isOk());

        // Validate the Carrier in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCarrierUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedCarrier, carrier), getPersistedCarrier(carrier));
    }

    @Test
    @Transactional
    void fullUpdateCarrierWithPatch() throws Exception {
        // Initialize the database
        insertedCarrier = carrierRepository.saveAndFlush(carrier);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carrier using partial update
        Carrier partialUpdatedCarrier = new Carrier();
        partialUpdatedCarrier.setId(carrier.getId());

        partialUpdatedCarrier
            .company(UPDATED_COMPANY)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .contactDesignation(UPDATED_CONTACT_DESIGNATION)
            .email(UPDATED_EMAIL)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .phoneNumberExt(UPDATED_PHONE_NUMBER_EXT)
            .preffredContactType(UPDATED_PREFFRED_CONTACT_TYPE)
            .website(UPDATED_WEBSITE)
            .alternateContactPerson(UPDATED_ALTERNATE_CONTACT_PERSON)
            .alternateContactNumber(UPDATED_ALTERNATE_CONTACT_NUMBER)
            .alternatePhoneNumberExtention(UPDATED_ALTERNATE_PHONE_NUMBER_EXTENTION)
            .alternateContactEmail(UPDATED_ALTERNATE_CONTACT_EMAIL)
            .preferredContactTime(UPDATED_PREFERRED_CONTACT_TIME)
            .fax(UPDATED_FAX)
            .address(UPDATED_ADDRESS)
            .streetAddress(UPDATED_STREET_ADDRESS)
            .city(UPDATED_CITY)
            .stateProvince(UPDATED_STATE_PROVINCE)
            .country(UPDATED_COUNTRY)
            .postalCode(UPDATED_POSTAL_CODE)
            .dot(UPDATED_DOT)
            .mc(UPDATED_MC)
            .taxId(UPDATED_TAX_ID)
            .companyLogo(UPDATED_COMPANY_LOGO)
            .companyLogoContentType(UPDATED_COMPANY_LOGO_CONTENT_TYPE)
            .customerSince(UPDATED_CUSTOMER_SINCE)
            .notes(UPDATED_NOTES)
            .contract(UPDATED_CONTRACT)
            .contractContentType(UPDATED_CONTRACT_CONTENT_TYPE)
            .status(UPDATED_STATUS)
            .preffredCurrency(UPDATED_PREFFRED_CURRENCY)
            .payterms(UPDATED_PAYTERMS)
            .timeZone(UPDATED_TIME_ZONE);

        restCarrierMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCarrier.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCarrier))
            )
            .andExpect(status().isOk());

        // Validate the Carrier in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCarrierUpdatableFieldsEquals(partialUpdatedCarrier, getPersistedCarrier(partialUpdatedCarrier));
    }

    @Test
    @Transactional
    void patchNonExistingCarrier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrier.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCarrierMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, carrier.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(carrier))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCarrier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrier.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarrierMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(carrier))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCarrier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrier.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarrierMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(carrier)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Carrier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCarrier() throws Exception {
        // Initialize the database
        insertedCarrier = carrierRepository.saveAndFlush(carrier);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the carrier
        restCarrierMockMvc
            .perform(delete(ENTITY_API_URL_ID, carrier.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return carrierRepository.count();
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

    protected Carrier getPersistedCarrier(Carrier carrier) {
        return carrierRepository.findById(carrier.getId()).orElseThrow();
    }

    protected void assertPersistedCarrierToMatchAllProperties(Carrier expectedCarrier) {
        assertCarrierAllPropertiesEquals(expectedCarrier, getPersistedCarrier(expectedCarrier));
    }

    protected void assertPersistedCarrierToMatchUpdatableProperties(Carrier expectedCarrier) {
        assertCarrierAllUpdatablePropertiesEquals(expectedCarrier, getPersistedCarrier(expectedCarrier));
    }
}
