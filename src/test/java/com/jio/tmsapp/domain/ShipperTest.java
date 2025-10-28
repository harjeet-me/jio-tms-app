package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.ShipperTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ShipperTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Shipper.class);
        Shipper shipper1 = getShipperSample1();
        Shipper shipper2 = new Shipper();
        assertThat(shipper1).isNotEqualTo(shipper2);

        shipper2.setId(shipper1.getId());
        assertThat(shipper1).isEqualTo(shipper2);

        shipper2 = getShipperSample2();
        assertThat(shipper1).isNotEqualTo(shipper2);
    }

    @Test
    void dynamicDataTest() {
        Shipper shipper = getShipperRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        shipper.setDynamicData(dynamicDataBack);
        assertThat(shipper.getDynamicData()).isEqualTo(dynamicDataBack);

        shipper.dynamicData(null);
        assertThat(shipper.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Shipper shipper = getShipperRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        shipper.setAuditInfo(auditInfoBack);
        assertThat(shipper.getAuditInfo()).isEqualTo(auditInfoBack);

        shipper.auditInfo(null);
        assertThat(shipper.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Shipper shipper = getShipperRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        shipper.setDiscrim(discrimBack);
        assertThat(shipper.getDiscrim()).isEqualTo(discrimBack);

        shipper.discrim(null);
        assertThat(shipper.getDiscrim()).isNull();
    }

    @Test
    void tripTest() {
        Shipper shipper = getShipperRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        shipper.setTrip(tripBack);
        assertThat(shipper.getTrip()).isEqualTo(tripBack);

        shipper.trip(null);
        assertThat(shipper.getTrip()).isNull();
    }
}
