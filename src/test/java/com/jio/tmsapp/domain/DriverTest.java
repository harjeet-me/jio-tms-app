package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DriverTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.TripStopTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DriverTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Driver.class);
        Driver driver1 = getDriverSample1();
        Driver driver2 = new Driver();
        assertThat(driver1).isNotEqualTo(driver2);

        driver2.setId(driver1.getId());
        assertThat(driver1).isEqualTo(driver2);

        driver2 = getDriverSample2();
        assertThat(driver1).isNotEqualTo(driver2);
    }

    @Test
    void dynamicDataTest() {
        Driver driver = getDriverRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        driver.setDynamicData(dynamicDataBack);
        assertThat(driver.getDynamicData()).isEqualTo(dynamicDataBack);

        driver.dynamicData(null);
        assertThat(driver.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Driver driver = getDriverRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        driver.setAuditInfo(auditInfoBack);
        assertThat(driver.getAuditInfo()).isEqualTo(auditInfoBack);

        driver.auditInfo(null);
        assertThat(driver.getAuditInfo()).isNull();
    }

    @Test
    void filesTest() {
        Driver driver = getDriverRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        driver.setFiles(fileEnvelopeBack);
        assertThat(driver.getFiles()).isEqualTo(fileEnvelopeBack);

        driver.files(null);
        assertThat(driver.getFiles()).isNull();
    }

    @Test
    void conversationTest() {
        Driver driver = getDriverRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        driver.setConversation(conversationBack);
        assertThat(driver.getConversation()).isEqualTo(conversationBack);

        driver.conversation(null);
        assertThat(driver.getConversation()).isNull();
    }

    @Test
    void tripStopTest() {
        Driver driver = getDriverRandomSampleGenerator();
        TripStop tripStopBack = getTripStopRandomSampleGenerator();

        driver.addTripStop(tripStopBack);
        assertThat(driver.getTripStops()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getDriver()).isEqualTo(driver);

        driver.removeTripStop(tripStopBack);
        assertThat(driver.getTripStops()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getDriver()).isNull();

        driver.tripStops(new HashSet<>(Set.of(tripStopBack)));
        assertThat(driver.getTripStops()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getDriver()).isEqualTo(driver);

        driver.setTripStops(new HashSet<>());
        assertThat(driver.getTripStops()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getDriver()).isNull();
    }

    @Test
    void discrimTest() {
        Driver driver = getDriverRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        driver.setDiscrim(discrimBack);
        assertThat(driver.getDiscrim()).isEqualTo(discrimBack);

        driver.discrim(null);
        assertThat(driver.getDiscrim()).isNull();
    }
}
