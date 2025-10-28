package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DriverTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.LocationTestSamples.*;
import static com.jio.tmsapp.domain.TripStopTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TripStopTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TripStop.class);
        TripStop tripStop1 = getTripStopSample1();
        TripStop tripStop2 = new TripStop();
        assertThat(tripStop1).isNotEqualTo(tripStop2);

        tripStop2.setId(tripStop1.getId());
        assertThat(tripStop1).isEqualTo(tripStop2);

        tripStop2 = getTripStopSample2();
        assertThat(tripStop1).isNotEqualTo(tripStop2);
    }

    @Test
    void dynamicDataTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        tripStop.setDynamicData(dynamicDataBack);
        assertThat(tripStop.getDynamicData()).isEqualTo(dynamicDataBack);

        tripStop.dynamicData(null);
        assertThat(tripStop.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        tripStop.setAuditInfo(auditInfoBack);
        assertThat(tripStop.getAuditInfo()).isEqualTo(auditInfoBack);

        tripStop.auditInfo(null);
        assertThat(tripStop.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        tripStop.setDiscrim(discrimBack);
        assertThat(tripStop.getDiscrim()).isEqualTo(discrimBack);

        tripStop.discrim(null);
        assertThat(tripStop.getDiscrim()).isNull();
    }

    @Test
    void tripTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        tripStop.setTrip(tripBack);
        assertThat(tripStop.getTrip()).isEqualTo(tripBack);

        tripStop.trip(null);
        assertThat(tripStop.getTrip()).isNull();
    }

    @Test
    void driverTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        Driver driverBack = getDriverRandomSampleGenerator();

        tripStop.setDriver(driverBack);
        assertThat(tripStop.getDriver()).isEqualTo(driverBack);

        tripStop.driver(null);
        assertThat(tripStop.getDriver()).isNull();
    }

    @Test
    void pickupLocationTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        tripStop.setPickupLocation(locationBack);
        assertThat(tripStop.getPickupLocation()).isEqualTo(locationBack);

        tripStop.pickupLocation(null);
        assertThat(tripStop.getPickupLocation()).isNull();
    }

    @Test
    void dropLocationTest() {
        TripStop tripStop = getTripStopRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        tripStop.setDropLocation(locationBack);
        assertThat(tripStop.getDropLocation()).isEqualTo(locationBack);

        tripStop.dropLocation(null);
        assertThat(tripStop.getDropLocation()).isNull();
    }
}
