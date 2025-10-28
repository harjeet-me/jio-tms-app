package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.InvoiceHistoryTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InvoiceHistoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InvoiceHistory.class);
        InvoiceHistory invoiceHistory1 = getInvoiceHistorySample1();
        InvoiceHistory invoiceHistory2 = new InvoiceHistory();
        assertThat(invoiceHistory1).isNotEqualTo(invoiceHistory2);

        invoiceHistory2.setId(invoiceHistory1.getId());
        assertThat(invoiceHistory1).isEqualTo(invoiceHistory2);

        invoiceHistory2 = getInvoiceHistorySample2();
        assertThat(invoiceHistory1).isNotEqualTo(invoiceHistory2);
    }

    @Test
    void invoiceTest() {
        InvoiceHistory invoiceHistory = getInvoiceHistoryRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        invoiceHistory.setInvoice(invoiceBack);
        assertThat(invoiceHistory.getInvoice()).isEqualTo(invoiceBack);

        invoiceHistory.invoice(null);
        assertThat(invoiceHistory.getInvoice()).isNull();
    }
}
