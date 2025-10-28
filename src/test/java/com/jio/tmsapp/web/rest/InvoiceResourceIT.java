package com.jio.tmsapp.web.rest;

import static com.jio.tmsapp.domain.InvoiceAsserts.*;
import static com.jio.tmsapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jio.tmsapp.IntegrationTest;
import com.jio.tmsapp.domain.Invoice;
import com.jio.tmsapp.domain.enumeration.CURRENCY;
import com.jio.tmsapp.domain.enumeration.InvoiceStatus;
import com.jio.tmsapp.domain.enumeration.InvoiveRef;
import com.jio.tmsapp.domain.enumeration.InvoiveRef;
import com.jio.tmsapp.domain.enumeration.InvoiveRef;
import com.jio.tmsapp.domain.enumeration.TaxType;
import com.jio.tmsapp.repository.InvoiceRepository;
import com.jio.tmsapp.service.InvoiceService;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Base64;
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
 * Integration tests for the {@link InvoiceResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class InvoiceResourceIT {

    private static final String DEFAULT_ORDER_NO = "AAAAAAAAAA";
    private static final String UPDATED_ORDER_NO = "BBBBBBBBBB";

    private static final String DEFAULT_INVOICE_NO = "AAAAAAAAAA";
    private static final String UPDATED_INVOICE_NO = "BBBBBBBBBB";

    private static final Double DEFAULT_TAX_RATE = 1D;
    private static final Double UPDATED_TAX_RATE = 2D;

    private static final TaxType DEFAULT_TAX_TYPE = TaxType.GST;
    private static final TaxType UPDATED_TAX_TYPE = TaxType.FEDRAL;

    private static final CURRENCY DEFAULT_CURRENCY = CURRENCY.USD;
    private static final CURRENCY UPDATED_CURRENCY = CURRENCY.CAD;

    private static final Double DEFAULT_INVOICE_TAX_TOTAL = 1D;
    private static final Double UPDATED_INVOICE_TAX_TOTAL = 2D;

    private static final Double DEFAULT_INVOICE_SUB_TOTAL = 1D;
    private static final Double UPDATED_INVOICE_SUB_TOTAL = 2D;

    private static final Double DEFAULT_INVOICE_TOTAL = 1D;
    private static final Double UPDATED_INVOICE_TOTAL = 2D;

    private static final LocalDate DEFAULT_INVOICE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INVOICE_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_INVOICE_PAID_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INVOICE_PAID_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final InvoiveRef DEFAULT_REF_OPTION_1 = InvoiveRef.ORDER_NO;
    private static final InvoiveRef UPDATED_REF_OPTION_1 = InvoiveRef.SHIPMENT_NO;

    private static final String DEFAULT_REF_VALUE_1 = "AAAAAAAAAA";
    private static final String UPDATED_REF_VALUE_1 = "BBBBBBBBBB";

    private static final InvoiveRef DEFAULT_REF_OPTION_2 = InvoiveRef.ORDER_NO;
    private static final InvoiveRef UPDATED_REF_OPTION_2 = InvoiveRef.SHIPMENT_NO;

    private static final String DEFAULT_REF_VALUE_2 = "AAAAAAAAAA";
    private static final String UPDATED_REF_VALUE_2 = "BBBBBBBBBB";

    private static final InvoiveRef DEFAULT_REF_OPTION_3 = InvoiveRef.ORDER_NO;
    private static final InvoiveRef UPDATED_REF_OPTION_3 = InvoiveRef.SHIPMENT_NO;

    private static final String DEFAULT_REF_VALUE_3 = "AAAAAAAAAA";
    private static final String UPDATED_REF_VALUE_3 = "BBBBBBBBBB";

    private static final String DEFAULT_PAY_REF_NO = "AAAAAAAAAA";
    private static final String UPDATED_PAY_REF_NO = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_INVOICE_DUE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INVOICE_DUE_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final InvoiceStatus DEFAULT_STATUS = InvoiceStatus.DRAFT;
    private static final InvoiceStatus UPDATED_STATUS = InvoiceStatus.GENERATED;

    private static final byte[] DEFAULT_INVOICE_PDF = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_INVOICE_PDF = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_INVOICE_PDF_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_INVOICE_PDF_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_REMARKS = "AAAAAAAAAA";
    private static final String UPDATED_REMARKS = "BBBBBBBBBB";

    private static final String DEFAULT_CUSTOMER_INFO = "AAAAAAAAAA";
    private static final String UPDATED_CUSTOMER_INFO = "BBBBBBBBBB";

    private static final String DEFAULT_PAYTERM = "AAAAAAAAAA";
    private static final String UPDATED_PAYTERM = "BBBBBBBBBB";

    private static final Double DEFAULT_BALANCE = 1D;
    private static final Double UPDATED_BALANCE = 2D;

    private static final Double DEFAULT_ADVANCE = 1D;
    private static final Double UPDATED_ADVANCE = 2D;

    private static final Double DEFAULT_DISCOUNT = 1D;
    private static final Double UPDATED_DISCOUNT = 2D;

    private static final String ENTITY_API_URL = "/api/invoices";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Mock
    private InvoiceRepository invoiceRepositoryMock;

    @Mock
    private InvoiceService invoiceServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInvoiceMockMvc;

    private Invoice invoice;

    private Invoice insertedInvoice;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Invoice createEntity() {
        return new Invoice()
            .orderNo(DEFAULT_ORDER_NO)
            .invoiceNo(DEFAULT_INVOICE_NO)
            .taxRate(DEFAULT_TAX_RATE)
            .taxType(DEFAULT_TAX_TYPE)
            .currency(DEFAULT_CURRENCY)
            .invoiceTaxTotal(DEFAULT_INVOICE_TAX_TOTAL)
            .invoiceSubTotal(DEFAULT_INVOICE_SUB_TOTAL)
            .invoiceTotal(DEFAULT_INVOICE_TOTAL)
            .invoiceDate(DEFAULT_INVOICE_DATE)
            .invoicePaidDate(DEFAULT_INVOICE_PAID_DATE)
            .refOption1(DEFAULT_REF_OPTION_1)
            .refValue1(DEFAULT_REF_VALUE_1)
            .refOption2(DEFAULT_REF_OPTION_2)
            .refValue2(DEFAULT_REF_VALUE_2)
            .refOption3(DEFAULT_REF_OPTION_3)
            .refValue3(DEFAULT_REF_VALUE_3)
            .payRefNo(DEFAULT_PAY_REF_NO)
            .invoiceDueDate(DEFAULT_INVOICE_DUE_DATE)
            .status(DEFAULT_STATUS)
            .invoicePdf(DEFAULT_INVOICE_PDF)
            .invoicePdfContentType(DEFAULT_INVOICE_PDF_CONTENT_TYPE)
            .remarks(DEFAULT_REMARKS)
            .customerInfo(DEFAULT_CUSTOMER_INFO)
            .payterm(DEFAULT_PAYTERM)
            .balance(DEFAULT_BALANCE)
            .advance(DEFAULT_ADVANCE)
            .discount(DEFAULT_DISCOUNT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Invoice createUpdatedEntity() {
        return new Invoice()
            .orderNo(UPDATED_ORDER_NO)
            .invoiceNo(UPDATED_INVOICE_NO)
            .taxRate(UPDATED_TAX_RATE)
            .taxType(UPDATED_TAX_TYPE)
            .currency(UPDATED_CURRENCY)
            .invoiceTaxTotal(UPDATED_INVOICE_TAX_TOTAL)
            .invoiceSubTotal(UPDATED_INVOICE_SUB_TOTAL)
            .invoiceTotal(UPDATED_INVOICE_TOTAL)
            .invoiceDate(UPDATED_INVOICE_DATE)
            .invoicePaidDate(UPDATED_INVOICE_PAID_DATE)
            .refOption1(UPDATED_REF_OPTION_1)
            .refValue1(UPDATED_REF_VALUE_1)
            .refOption2(UPDATED_REF_OPTION_2)
            .refValue2(UPDATED_REF_VALUE_2)
            .refOption3(UPDATED_REF_OPTION_3)
            .refValue3(UPDATED_REF_VALUE_3)
            .payRefNo(UPDATED_PAY_REF_NO)
            .invoiceDueDate(UPDATED_INVOICE_DUE_DATE)
            .status(UPDATED_STATUS)
            .invoicePdf(UPDATED_INVOICE_PDF)
            .invoicePdfContentType(UPDATED_INVOICE_PDF_CONTENT_TYPE)
            .remarks(UPDATED_REMARKS)
            .customerInfo(UPDATED_CUSTOMER_INFO)
            .payterm(UPDATED_PAYTERM)
            .balance(UPDATED_BALANCE)
            .advance(UPDATED_ADVANCE)
            .discount(UPDATED_DISCOUNT);
    }

    @BeforeEach
    void initTest() {
        invoice = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedInvoice != null) {
            invoiceRepository.delete(insertedInvoice);
            insertedInvoice = null;
        }
    }

    @Test
    @Transactional
    void createInvoice() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Invoice
        var returnedInvoice = om.readValue(
            restInvoiceMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoice)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Invoice.class
        );

        // Validate the Invoice in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertInvoiceUpdatableFieldsEquals(returnedInvoice, getPersistedInvoice(returnedInvoice));

        insertedInvoice = returnedInvoice;
    }

    @Test
    @Transactional
    void createInvoiceWithExistingId() throws Exception {
        // Create the Invoice with an existing ID
        invoice.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInvoiceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoice)))
            .andExpect(status().isBadRequest());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllInvoices() throws Exception {
        // Initialize the database
        insertedInvoice = invoiceRepository.saveAndFlush(invoice);

        // Get all the invoiceList
        restInvoiceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(invoice.getId().intValue())))
            .andExpect(jsonPath("$.[*].orderNo").value(hasItem(DEFAULT_ORDER_NO)))
            .andExpect(jsonPath("$.[*].invoiceNo").value(hasItem(DEFAULT_INVOICE_NO)))
            .andExpect(jsonPath("$.[*].taxRate").value(hasItem(DEFAULT_TAX_RATE)))
            .andExpect(jsonPath("$.[*].taxType").value(hasItem(DEFAULT_TAX_TYPE.toString())))
            .andExpect(jsonPath("$.[*].currency").value(hasItem(DEFAULT_CURRENCY.toString())))
            .andExpect(jsonPath("$.[*].invoiceTaxTotal").value(hasItem(DEFAULT_INVOICE_TAX_TOTAL)))
            .andExpect(jsonPath("$.[*].invoiceSubTotal").value(hasItem(DEFAULT_INVOICE_SUB_TOTAL)))
            .andExpect(jsonPath("$.[*].invoiceTotal").value(hasItem(DEFAULT_INVOICE_TOTAL)))
            .andExpect(jsonPath("$.[*].invoiceDate").value(hasItem(DEFAULT_INVOICE_DATE.toString())))
            .andExpect(jsonPath("$.[*].invoicePaidDate").value(hasItem(DEFAULT_INVOICE_PAID_DATE.toString())))
            .andExpect(jsonPath("$.[*].refOption1").value(hasItem(DEFAULT_REF_OPTION_1.toString())))
            .andExpect(jsonPath("$.[*].refValue1").value(hasItem(DEFAULT_REF_VALUE_1)))
            .andExpect(jsonPath("$.[*].refOption2").value(hasItem(DEFAULT_REF_OPTION_2.toString())))
            .andExpect(jsonPath("$.[*].refValue2").value(hasItem(DEFAULT_REF_VALUE_2)))
            .andExpect(jsonPath("$.[*].refOption3").value(hasItem(DEFAULT_REF_OPTION_3.toString())))
            .andExpect(jsonPath("$.[*].refValue3").value(hasItem(DEFAULT_REF_VALUE_3)))
            .andExpect(jsonPath("$.[*].payRefNo").value(hasItem(DEFAULT_PAY_REF_NO)))
            .andExpect(jsonPath("$.[*].invoiceDueDate").value(hasItem(DEFAULT_INVOICE_DUE_DATE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].invoicePdfContentType").value(hasItem(DEFAULT_INVOICE_PDF_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].invoicePdf").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_INVOICE_PDF))))
            .andExpect(jsonPath("$.[*].remarks").value(hasItem(DEFAULT_REMARKS)))
            .andExpect(jsonPath("$.[*].customerInfo").value(hasItem(DEFAULT_CUSTOMER_INFO)))
            .andExpect(jsonPath("$.[*].payterm").value(hasItem(DEFAULT_PAYTERM)))
            .andExpect(jsonPath("$.[*].balance").value(hasItem(DEFAULT_BALANCE)))
            .andExpect(jsonPath("$.[*].advance").value(hasItem(DEFAULT_ADVANCE)))
            .andExpect(jsonPath("$.[*].discount").value(hasItem(DEFAULT_DISCOUNT)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInvoicesWithEagerRelationshipsIsEnabled() throws Exception {
        when(invoiceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restInvoiceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(invoiceServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInvoicesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(invoiceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restInvoiceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(invoiceRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getInvoice() throws Exception {
        // Initialize the database
        insertedInvoice = invoiceRepository.saveAndFlush(invoice);

        // Get the invoice
        restInvoiceMockMvc
            .perform(get(ENTITY_API_URL_ID, invoice.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(invoice.getId().intValue()))
            .andExpect(jsonPath("$.orderNo").value(DEFAULT_ORDER_NO))
            .andExpect(jsonPath("$.invoiceNo").value(DEFAULT_INVOICE_NO))
            .andExpect(jsonPath("$.taxRate").value(DEFAULT_TAX_RATE))
            .andExpect(jsonPath("$.taxType").value(DEFAULT_TAX_TYPE.toString()))
            .andExpect(jsonPath("$.currency").value(DEFAULT_CURRENCY.toString()))
            .andExpect(jsonPath("$.invoiceTaxTotal").value(DEFAULT_INVOICE_TAX_TOTAL))
            .andExpect(jsonPath("$.invoiceSubTotal").value(DEFAULT_INVOICE_SUB_TOTAL))
            .andExpect(jsonPath("$.invoiceTotal").value(DEFAULT_INVOICE_TOTAL))
            .andExpect(jsonPath("$.invoiceDate").value(DEFAULT_INVOICE_DATE.toString()))
            .andExpect(jsonPath("$.invoicePaidDate").value(DEFAULT_INVOICE_PAID_DATE.toString()))
            .andExpect(jsonPath("$.refOption1").value(DEFAULT_REF_OPTION_1.toString()))
            .andExpect(jsonPath("$.refValue1").value(DEFAULT_REF_VALUE_1))
            .andExpect(jsonPath("$.refOption2").value(DEFAULT_REF_OPTION_2.toString()))
            .andExpect(jsonPath("$.refValue2").value(DEFAULT_REF_VALUE_2))
            .andExpect(jsonPath("$.refOption3").value(DEFAULT_REF_OPTION_3.toString()))
            .andExpect(jsonPath("$.refValue3").value(DEFAULT_REF_VALUE_3))
            .andExpect(jsonPath("$.payRefNo").value(DEFAULT_PAY_REF_NO))
            .andExpect(jsonPath("$.invoiceDueDate").value(DEFAULT_INVOICE_DUE_DATE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.invoicePdfContentType").value(DEFAULT_INVOICE_PDF_CONTENT_TYPE))
            .andExpect(jsonPath("$.invoicePdf").value(Base64.getEncoder().encodeToString(DEFAULT_INVOICE_PDF)))
            .andExpect(jsonPath("$.remarks").value(DEFAULT_REMARKS))
            .andExpect(jsonPath("$.customerInfo").value(DEFAULT_CUSTOMER_INFO))
            .andExpect(jsonPath("$.payterm").value(DEFAULT_PAYTERM))
            .andExpect(jsonPath("$.balance").value(DEFAULT_BALANCE))
            .andExpect(jsonPath("$.advance").value(DEFAULT_ADVANCE))
            .andExpect(jsonPath("$.discount").value(DEFAULT_DISCOUNT));
    }

    @Test
    @Transactional
    void getNonExistingInvoice() throws Exception {
        // Get the invoice
        restInvoiceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInvoice() throws Exception {
        // Initialize the database
        insertedInvoice = invoiceRepository.saveAndFlush(invoice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoice
        Invoice updatedInvoice = invoiceRepository.findById(invoice.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInvoice are not directly saved in db
        em.detach(updatedInvoice);
        updatedInvoice
            .orderNo(UPDATED_ORDER_NO)
            .invoiceNo(UPDATED_INVOICE_NO)
            .taxRate(UPDATED_TAX_RATE)
            .taxType(UPDATED_TAX_TYPE)
            .currency(UPDATED_CURRENCY)
            .invoiceTaxTotal(UPDATED_INVOICE_TAX_TOTAL)
            .invoiceSubTotal(UPDATED_INVOICE_SUB_TOTAL)
            .invoiceTotal(UPDATED_INVOICE_TOTAL)
            .invoiceDate(UPDATED_INVOICE_DATE)
            .invoicePaidDate(UPDATED_INVOICE_PAID_DATE)
            .refOption1(UPDATED_REF_OPTION_1)
            .refValue1(UPDATED_REF_VALUE_1)
            .refOption2(UPDATED_REF_OPTION_2)
            .refValue2(UPDATED_REF_VALUE_2)
            .refOption3(UPDATED_REF_OPTION_3)
            .refValue3(UPDATED_REF_VALUE_3)
            .payRefNo(UPDATED_PAY_REF_NO)
            .invoiceDueDate(UPDATED_INVOICE_DUE_DATE)
            .status(UPDATED_STATUS)
            .invoicePdf(UPDATED_INVOICE_PDF)
            .invoicePdfContentType(UPDATED_INVOICE_PDF_CONTENT_TYPE)
            .remarks(UPDATED_REMARKS)
            .customerInfo(UPDATED_CUSTOMER_INFO)
            .payterm(UPDATED_PAYTERM)
            .balance(UPDATED_BALANCE)
            .advance(UPDATED_ADVANCE)
            .discount(UPDATED_DISCOUNT);

        restInvoiceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedInvoice.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedInvoice))
            )
            .andExpect(status().isOk());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInvoiceToMatchAllProperties(updatedInvoice);
    }

    @Test
    @Transactional
    void putNonExistingInvoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoice.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInvoiceMockMvc
            .perform(put(ENTITY_API_URL_ID, invoice.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoice)))
            .andExpect(status().isBadRequest());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInvoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoice.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(invoice))
            )
            .andExpect(status().isBadRequest());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInvoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoice.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(invoice)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInvoiceWithPatch() throws Exception {
        // Initialize the database
        insertedInvoice = invoiceRepository.saveAndFlush(invoice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoice using partial update
        Invoice partialUpdatedInvoice = new Invoice();
        partialUpdatedInvoice.setId(invoice.getId());

        partialUpdatedInvoice
            .taxRate(UPDATED_TAX_RATE)
            .currency(UPDATED_CURRENCY)
            .invoiceSubTotal(UPDATED_INVOICE_SUB_TOTAL)
            .invoiceDate(UPDATED_INVOICE_DATE)
            .refOption3(UPDATED_REF_OPTION_3)
            .refValue3(UPDATED_REF_VALUE_3)
            .payRefNo(UPDATED_PAY_REF_NO)
            .invoiceDueDate(UPDATED_INVOICE_DUE_DATE)
            .remarks(UPDATED_REMARKS)
            .balance(UPDATED_BALANCE)
            .advance(UPDATED_ADVANCE)
            .discount(UPDATED_DISCOUNT);

        restInvoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInvoice.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInvoice))
            )
            .andExpect(status().isOk());

        // Validate the Invoice in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInvoiceUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedInvoice, invoice), getPersistedInvoice(invoice));
    }

    @Test
    @Transactional
    void fullUpdateInvoiceWithPatch() throws Exception {
        // Initialize the database
        insertedInvoice = invoiceRepository.saveAndFlush(invoice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the invoice using partial update
        Invoice partialUpdatedInvoice = new Invoice();
        partialUpdatedInvoice.setId(invoice.getId());

        partialUpdatedInvoice
            .orderNo(UPDATED_ORDER_NO)
            .invoiceNo(UPDATED_INVOICE_NO)
            .taxRate(UPDATED_TAX_RATE)
            .taxType(UPDATED_TAX_TYPE)
            .currency(UPDATED_CURRENCY)
            .invoiceTaxTotal(UPDATED_INVOICE_TAX_TOTAL)
            .invoiceSubTotal(UPDATED_INVOICE_SUB_TOTAL)
            .invoiceTotal(UPDATED_INVOICE_TOTAL)
            .invoiceDate(UPDATED_INVOICE_DATE)
            .invoicePaidDate(UPDATED_INVOICE_PAID_DATE)
            .refOption1(UPDATED_REF_OPTION_1)
            .refValue1(UPDATED_REF_VALUE_1)
            .refOption2(UPDATED_REF_OPTION_2)
            .refValue2(UPDATED_REF_VALUE_2)
            .refOption3(UPDATED_REF_OPTION_3)
            .refValue3(UPDATED_REF_VALUE_3)
            .payRefNo(UPDATED_PAY_REF_NO)
            .invoiceDueDate(UPDATED_INVOICE_DUE_DATE)
            .status(UPDATED_STATUS)
            .invoicePdf(UPDATED_INVOICE_PDF)
            .invoicePdfContentType(UPDATED_INVOICE_PDF_CONTENT_TYPE)
            .remarks(UPDATED_REMARKS)
            .customerInfo(UPDATED_CUSTOMER_INFO)
            .payterm(UPDATED_PAYTERM)
            .balance(UPDATED_BALANCE)
            .advance(UPDATED_ADVANCE)
            .discount(UPDATED_DISCOUNT);

        restInvoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInvoice.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInvoice))
            )
            .andExpect(status().isOk());

        // Validate the Invoice in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInvoiceUpdatableFieldsEquals(partialUpdatedInvoice, getPersistedInvoice(partialUpdatedInvoice));
    }

    @Test
    @Transactional
    void patchNonExistingInvoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoice.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInvoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, invoice.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(invoice))
            )
            .andExpect(status().isBadRequest());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInvoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoice.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(invoice))
            )
            .andExpect(status().isBadRequest());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInvoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        invoice.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInvoiceMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(invoice)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Invoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInvoice() throws Exception {
        // Initialize the database
        insertedInvoice = invoiceRepository.saveAndFlush(invoice);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the invoice
        restInvoiceMockMvc
            .perform(delete(ENTITY_API_URL_ID, invoice.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return invoiceRepository.count();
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

    protected Invoice getPersistedInvoice(Invoice invoice) {
        return invoiceRepository.findById(invoice.getId()).orElseThrow();
    }

    protected void assertPersistedInvoiceToMatchAllProperties(Invoice expectedInvoice) {
        assertInvoiceAllPropertiesEquals(expectedInvoice, getPersistedInvoice(expectedInvoice));
    }

    protected void assertPersistedInvoiceToMatchUpdatableProperties(Invoice expectedInvoice) {
        assertInvoiceAllUpdatablePropertiesEquals(expectedInvoice, getPersistedInvoice(expectedInvoice));
    }
}
