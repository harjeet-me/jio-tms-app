package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DriverTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EmailTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.FileSystemTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class FileEnvelopeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FileEnvelope.class);
        FileEnvelope fileEnvelope1 = getFileEnvelopeSample1();
        FileEnvelope fileEnvelope2 = new FileEnvelope();
        assertThat(fileEnvelope1).isNotEqualTo(fileEnvelope2);

        fileEnvelope2.setId(fileEnvelope1.getId());
        assertThat(fileEnvelope1).isEqualTo(fileEnvelope2);

        fileEnvelope2 = getFileEnvelopeSample2();
        assertThat(fileEnvelope1).isNotEqualTo(fileEnvelope2);
    }

    @Test
    void dynamicDataTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        fileEnvelope.setDynamicData(dynamicDataBack);
        assertThat(fileEnvelope.getDynamicData()).isEqualTo(dynamicDataBack);

        fileEnvelope.dynamicData(null);
        assertThat(fileEnvelope.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        fileEnvelope.setAuditInfo(auditInfoBack);
        assertThat(fileEnvelope.getAuditInfo()).isEqualTo(auditInfoBack);

        fileEnvelope.auditInfo(null);
        assertThat(fileEnvelope.getAuditInfo()).isNull();
    }

    @Test
    void fileSystemTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        FileSystem fileSystemBack = getFileSystemRandomSampleGenerator();

        fileEnvelope.addFileSystem(fileSystemBack);
        assertThat(fileEnvelope.getFileSystems()).containsOnly(fileSystemBack);
        assertThat(fileSystemBack.getFileEnvelope()).isEqualTo(fileEnvelope);

        fileEnvelope.removeFileSystem(fileSystemBack);
        assertThat(fileEnvelope.getFileSystems()).doesNotContain(fileSystemBack);
        assertThat(fileSystemBack.getFileEnvelope()).isNull();

        fileEnvelope.fileSystems(new HashSet<>(Set.of(fileSystemBack)));
        assertThat(fileEnvelope.getFileSystems()).containsOnly(fileSystemBack);
        assertThat(fileSystemBack.getFileEnvelope()).isEqualTo(fileEnvelope);

        fileEnvelope.setFileSystems(new HashSet<>());
        assertThat(fileEnvelope.getFileSystems()).doesNotContain(fileSystemBack);
        assertThat(fileSystemBack.getFileEnvelope()).isNull();
    }

    @Test
    void fileEnvelopeTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        fileEnvelope.addFileEnvelope(fileEnvelopeBack);
        assertThat(fileEnvelope.getFileEnvelopes()).containsOnly(fileEnvelopeBack);
        assertThat(fileEnvelopeBack.getOwner()).isEqualTo(fileEnvelope);

        fileEnvelope.removeFileEnvelope(fileEnvelopeBack);
        assertThat(fileEnvelope.getFileEnvelopes()).doesNotContain(fileEnvelopeBack);
        assertThat(fileEnvelopeBack.getOwner()).isNull();

        fileEnvelope.fileEnvelopes(new HashSet<>(Set.of(fileEnvelopeBack)));
        assertThat(fileEnvelope.getFileEnvelopes()).containsOnly(fileEnvelopeBack);
        assertThat(fileEnvelopeBack.getOwner()).isEqualTo(fileEnvelope);

        fileEnvelope.setFileEnvelopes(new HashSet<>());
        assertThat(fileEnvelope.getFileEnvelopes()).doesNotContain(fileEnvelopeBack);
        assertThat(fileEnvelopeBack.getOwner()).isNull();
    }

    @Test
    void discrimTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        fileEnvelope.setDiscrim(discrimBack);
        assertThat(fileEnvelope.getDiscrim()).isEqualTo(discrimBack);

        fileEnvelope.discrim(null);
        assertThat(fileEnvelope.getDiscrim()).isNull();
    }

    @Test
    void ownerTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        fileEnvelope.setOwner(fileEnvelopeBack);
        assertThat(fileEnvelope.getOwner()).isEqualTo(fileEnvelopeBack);

        fileEnvelope.owner(null);
        assertThat(fileEnvelope.getOwner()).isNull();
    }

    @Test
    void emailTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        Email emailBack = getEmailRandomSampleGenerator();

        fileEnvelope.setEmail(emailBack);
        assertThat(fileEnvelope.getEmail()).isEqualTo(emailBack);
        assertThat(emailBack.getFiles()).isEqualTo(fileEnvelope);

        fileEnvelope.email(null);
        assertThat(fileEnvelope.getEmail()).isNull();
        assertThat(emailBack.getFiles()).isNull();
    }

    @Test
    void customerTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        fileEnvelope.setCustomer(customerBack);
        assertThat(fileEnvelope.getCustomer()).isEqualTo(customerBack);
        assertThat(customerBack.getFiles()).isEqualTo(fileEnvelope);

        fileEnvelope.customer(null);
        assertThat(fileEnvelope.getCustomer()).isNull();
        assertThat(customerBack.getFiles()).isNull();
    }

    @Test
    void tripTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        fileEnvelope.setTrip(tripBack);
        assertThat(fileEnvelope.getTrip()).isEqualTo(tripBack);
        assertThat(tripBack.getFiles()).isEqualTo(fileEnvelope);

        fileEnvelope.trip(null);
        assertThat(fileEnvelope.getTrip()).isNull();
        assertThat(tripBack.getFiles()).isNull();
    }

    @Test
    void invoiceTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        fileEnvelope.setInvoice(invoiceBack);
        assertThat(fileEnvelope.getInvoice()).isEqualTo(invoiceBack);
        assertThat(invoiceBack.getFiles()).isEqualTo(fileEnvelope);

        fileEnvelope.invoice(null);
        assertThat(fileEnvelope.getInvoice()).isNull();
        assertThat(invoiceBack.getFiles()).isNull();
    }

    @Test
    void driverTest() {
        FileEnvelope fileEnvelope = getFileEnvelopeRandomSampleGenerator();
        Driver driverBack = getDriverRandomSampleGenerator();

        fileEnvelope.setDriver(driverBack);
        assertThat(fileEnvelope.getDriver()).isEqualTo(driverBack);
        assertThat(driverBack.getFiles()).isEqualTo(fileEnvelope);

        fileEnvelope.driver(null);
        assertThat(fileEnvelope.getDriver()).isNull();
        assertThat(driverBack.getFiles()).isNull();
    }
}
