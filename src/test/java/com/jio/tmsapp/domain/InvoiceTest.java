package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceHistoryTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceItemTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceReportTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class InvoiceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Invoice.class);
        Invoice invoice1 = getInvoiceSample1();
        Invoice invoice2 = new Invoice();
        assertThat(invoice1).isNotEqualTo(invoice2);

        invoice2.setId(invoice1.getId());
        assertThat(invoice1).isEqualTo(invoice2);

        invoice2 = getInvoiceSample2();
        assertThat(invoice1).isNotEqualTo(invoice2);
    }

    @Test
    void dynamicDataTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        invoice.setDynamicData(dynamicDataBack);
        assertThat(invoice.getDynamicData()).isEqualTo(dynamicDataBack);

        invoice.dynamicData(null);
        assertThat(invoice.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        invoice.setAuditInfo(auditInfoBack);
        assertThat(invoice.getAuditInfo()).isEqualTo(auditInfoBack);

        invoice.auditInfo(null);
        assertThat(invoice.getAuditInfo()).isNull();
    }

    @Test
    void conversationTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        invoice.setConversation(conversationBack);
        assertThat(invoice.getConversation()).isEqualTo(conversationBack);

        invoice.conversation(null);
        assertThat(invoice.getConversation()).isNull();
    }

    @Test
    void filesTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        invoice.setFiles(fileEnvelopeBack);
        assertThat(invoice.getFiles()).isEqualTo(fileEnvelopeBack);

        invoice.files(null);
        assertThat(invoice.getFiles()).isNull();
    }

    @Test
    void invoiceItemTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        InvoiceItem invoiceItemBack = getInvoiceItemRandomSampleGenerator();

        invoice.addInvoiceItem(invoiceItemBack);
        assertThat(invoice.getInvoiceItems()).containsOnly(invoiceItemBack);
        assertThat(invoiceItemBack.getInvoice()).isEqualTo(invoice);

        invoice.removeInvoiceItem(invoiceItemBack);
        assertThat(invoice.getInvoiceItems()).doesNotContain(invoiceItemBack);
        assertThat(invoiceItemBack.getInvoice()).isNull();

        invoice.invoiceItems(new HashSet<>(Set.of(invoiceItemBack)));
        assertThat(invoice.getInvoiceItems()).containsOnly(invoiceItemBack);
        assertThat(invoiceItemBack.getInvoice()).isEqualTo(invoice);

        invoice.setInvoiceItems(new HashSet<>());
        assertThat(invoice.getInvoiceItems()).doesNotContain(invoiceItemBack);
        assertThat(invoiceItemBack.getInvoice()).isNull();
    }

    @Test
    void invoiceHistoryTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        InvoiceHistory invoiceHistoryBack = getInvoiceHistoryRandomSampleGenerator();

        invoice.addInvoiceHistory(invoiceHistoryBack);
        assertThat(invoice.getInvoiceHistories()).containsOnly(invoiceHistoryBack);
        assertThat(invoiceHistoryBack.getInvoice()).isEqualTo(invoice);

        invoice.removeInvoiceHistory(invoiceHistoryBack);
        assertThat(invoice.getInvoiceHistories()).doesNotContain(invoiceHistoryBack);
        assertThat(invoiceHistoryBack.getInvoice()).isNull();

        invoice.invoiceHistories(new HashSet<>(Set.of(invoiceHistoryBack)));
        assertThat(invoice.getInvoiceHistories()).containsOnly(invoiceHistoryBack);
        assertThat(invoiceHistoryBack.getInvoice()).isEqualTo(invoice);

        invoice.setInvoiceHistories(new HashSet<>());
        assertThat(invoice.getInvoiceHistories()).doesNotContain(invoiceHistoryBack);
        assertThat(invoiceHistoryBack.getInvoice()).isNull();
    }

    @Test
    void discrimTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        invoice.setDiscrim(discrimBack);
        assertThat(invoice.getDiscrim()).isEqualTo(discrimBack);

        invoice.discrim(null);
        assertThat(invoice.getDiscrim()).isNull();
    }

    @Test
    void tripTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        invoice.setTrip(tripBack);
        assertThat(invoice.getTrip()).isEqualTo(tripBack);

        invoice.trip(null);
        assertThat(invoice.getTrip()).isNull();
    }

    @Test
    void customerTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        invoice.setCustomer(customerBack);
        assertThat(invoice.getCustomer()).isEqualTo(customerBack);

        invoice.customer(null);
        assertThat(invoice.getCustomer()).isNull();
    }

    @Test
    void invoiceReportTest() {
        Invoice invoice = getInvoiceRandomSampleGenerator();
        InvoiceReport invoiceReportBack = getInvoiceReportRandomSampleGenerator();

        invoice.addInvoiceReport(invoiceReportBack);
        assertThat(invoice.getInvoiceReports()).containsOnly(invoiceReportBack);
        assertThat(invoiceReportBack.getInvoices()).containsOnly(invoice);

        invoice.removeInvoiceReport(invoiceReportBack);
        assertThat(invoice.getInvoiceReports()).doesNotContain(invoiceReportBack);
        assertThat(invoiceReportBack.getInvoices()).doesNotContain(invoice);

        invoice.invoiceReports(new HashSet<>(Set.of(invoiceReportBack)));
        assertThat(invoice.getInvoiceReports()).containsOnly(invoiceReportBack);
        assertThat(invoiceReportBack.getInvoices()).containsOnly(invoice);

        invoice.setInvoiceReports(new HashSet<>());
        assertThat(invoice.getInvoiceReports()).doesNotContain(invoiceReportBack);
        assertThat(invoiceReportBack.getInvoices()).doesNotContain(invoice);
    }
}
