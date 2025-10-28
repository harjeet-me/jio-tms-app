package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AddressListTestSamples.*;
import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.LocationTestSamples.*;
import static com.jio.tmsapp.domain.TripStopTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LocationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Location.class);
        Location location1 = getLocationSample1();
        Location location2 = new Location();
        assertThat(location1).isNotEqualTo(location2);

        location2.setId(location1.getId());
        assertThat(location1).isEqualTo(location2);

        location2 = getLocationSample2();
        assertThat(location1).isNotEqualTo(location2);
    }

    @Test
    void dynamicDataTest() {
        Location location = getLocationRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        location.setDynamicData(dynamicDataBack);
        assertThat(location.getDynamicData()).isEqualTo(dynamicDataBack);

        location.dynamicData(null);
        assertThat(location.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Location location = getLocationRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        location.setAuditInfo(auditInfoBack);
        assertThat(location.getAuditInfo()).isEqualTo(auditInfoBack);

        location.auditInfo(null);
        assertThat(location.getAuditInfo()).isNull();
    }

    @Test
    void trippickTest() {
        Location location = getLocationRandomSampleGenerator();
        TripStop tripStopBack = getTripStopRandomSampleGenerator();

        location.addTrippick(tripStopBack);
        assertThat(location.getTrippicks()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getPickupLocation()).isEqualTo(location);

        location.removeTrippick(tripStopBack);
        assertThat(location.getTrippicks()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getPickupLocation()).isNull();

        location.trippicks(new HashSet<>(Set.of(tripStopBack)));
        assertThat(location.getTrippicks()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getPickupLocation()).isEqualTo(location);

        location.setTrippicks(new HashSet<>());
        assertThat(location.getTrippicks()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getPickupLocation()).isNull();
    }

    @Test
    void tripdropTest() {
        Location location = getLocationRandomSampleGenerator();
        TripStop tripStopBack = getTripStopRandomSampleGenerator();

        location.addTripdrop(tripStopBack);
        assertThat(location.getTripdrops()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getDropLocation()).isEqualTo(location);

        location.removeTripdrop(tripStopBack);
        assertThat(location.getTripdrops()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getDropLocation()).isNull();

        location.tripdrops(new HashSet<>(Set.of(tripStopBack)));
        assertThat(location.getTripdrops()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getDropLocation()).isEqualTo(location);

        location.setTripdrops(new HashSet<>());
        assertThat(location.getTripdrops()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getDropLocation()).isNull();
    }

    @Test
    void discrimTest() {
        Location location = getLocationRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        location.setDiscrim(discrimBack);
        assertThat(location.getDiscrim()).isEqualTo(discrimBack);

        location.discrim(null);
        assertThat(location.getDiscrim()).isNull();
    }

    @Test
    void addressListTest() {
        Location location = getLocationRandomSampleGenerator();
        AddressList addressListBack = getAddressListRandomSampleGenerator();

        location.setAddressList(addressListBack);
        assertThat(location.getAddressList()).isEqualTo(addressListBack);

        location.addressList(null);
        assertThat(location.getAddressList()).isNull();
    }
}
