package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.InvoiceReportTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class InvoiceReportTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InvoiceReport.class);
        InvoiceReport invoiceReport1 = getInvoiceReportSample1();
        InvoiceReport invoiceReport2 = new InvoiceReport();
        assertThat(invoiceReport1).isNotEqualTo(invoiceReport2);

        invoiceReport2.setId(invoiceReport1.getId());
        assertThat(invoiceReport1).isEqualTo(invoiceReport2);

        invoiceReport2 = getInvoiceReportSample2();
        assertThat(invoiceReport1).isNotEqualTo(invoiceReport2);
    }

    @Test
    void invoiceTest() {
        InvoiceReport invoiceReport = getInvoiceReportRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        invoiceReport.addInvoice(invoiceBack);
        assertThat(invoiceReport.getInvoices()).containsOnly(invoiceBack);

        invoiceReport.removeInvoice(invoiceBack);
        assertThat(invoiceReport.getInvoices()).doesNotContain(invoiceBack);

        invoiceReport.invoices(new HashSet<>(Set.of(invoiceBack)));
        assertThat(invoiceReport.getInvoices()).containsOnly(invoiceBack);

        invoiceReport.setInvoices(new HashSet<>());
        assertThat(invoiceReport.getInvoices()).doesNotContain(invoiceBack);
    }
}
