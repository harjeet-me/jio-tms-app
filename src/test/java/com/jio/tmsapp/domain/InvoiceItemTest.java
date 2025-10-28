package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceItemTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InvoiceItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InvoiceItem.class);
        InvoiceItem invoiceItem1 = getInvoiceItemSample1();
        InvoiceItem invoiceItem2 = new InvoiceItem();
        assertThat(invoiceItem1).isNotEqualTo(invoiceItem2);

        invoiceItem2.setId(invoiceItem1.getId());
        assertThat(invoiceItem1).isEqualTo(invoiceItem2);

        invoiceItem2 = getInvoiceItemSample2();
        assertThat(invoiceItem1).isNotEqualTo(invoiceItem2);
    }

    @Test
    void dynamicDataTest() {
        InvoiceItem invoiceItem = getInvoiceItemRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        invoiceItem.setDynamicData(dynamicDataBack);
        assertThat(invoiceItem.getDynamicData()).isEqualTo(dynamicDataBack);

        invoiceItem.dynamicData(null);
        assertThat(invoiceItem.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        InvoiceItem invoiceItem = getInvoiceItemRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        invoiceItem.setAuditInfo(auditInfoBack);
        assertThat(invoiceItem.getAuditInfo()).isEqualTo(auditInfoBack);

        invoiceItem.auditInfo(null);
        assertThat(invoiceItem.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        InvoiceItem invoiceItem = getInvoiceItemRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        invoiceItem.setDiscrim(discrimBack);
        assertThat(invoiceItem.getDiscrim()).isEqualTo(discrimBack);

        invoiceItem.discrim(null);
        assertThat(invoiceItem.getDiscrim()).isNull();
    }

    @Test
    void invoiceTest() {
        InvoiceItem invoiceItem = getInvoiceItemRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        invoiceItem.setInvoice(invoiceBack);
        assertThat(invoiceItem.getInvoice()).isEqualTo(invoiceBack);

        invoiceItem.invoice(null);
        assertThat(invoiceItem.getInvoice()).isNull();
    }
}
