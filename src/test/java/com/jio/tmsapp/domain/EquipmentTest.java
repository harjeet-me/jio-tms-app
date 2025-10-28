package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EquipmentTestSamples.*;
import static com.jio.tmsapp.domain.InsuranceTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class EquipmentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Equipment.class);
        Equipment equipment1 = getEquipmentSample1();
        Equipment equipment2 = new Equipment();
        assertThat(equipment1).isNotEqualTo(equipment2);

        equipment2.setId(equipment1.getId());
        assertThat(equipment1).isEqualTo(equipment2);

        equipment2 = getEquipmentSample2();
        assertThat(equipment1).isNotEqualTo(equipment2);
    }

    @Test
    void dynamicDataTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        equipment.setDynamicData(dynamicDataBack);
        assertThat(equipment.getDynamicData()).isEqualTo(dynamicDataBack);

        equipment.dynamicData(null);
        assertThat(equipment.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        equipment.setAuditInfo(auditInfoBack);
        assertThat(equipment.getAuditInfo()).isEqualTo(auditInfoBack);

        equipment.auditInfo(null);
        assertThat(equipment.getAuditInfo()).isNull();
    }

    @Test
    void insuranceTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        Insurance insuranceBack = getInsuranceRandomSampleGenerator();

        equipment.setInsurance(insuranceBack);
        assertThat(equipment.getInsurance()).isEqualTo(insuranceBack);

        equipment.insurance(null);
        assertThat(equipment.getInsurance()).isNull();
    }

    @Test
    void tripTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        equipment.addTrip(tripBack);
        assertThat(equipment.getTrips()).containsOnly(tripBack);
        assertThat(tripBack.getEquipment()).isEqualTo(equipment);

        equipment.removeTrip(tripBack);
        assertThat(equipment.getTrips()).doesNotContain(tripBack);
        assertThat(tripBack.getEquipment()).isNull();

        equipment.trips(new HashSet<>(Set.of(tripBack)));
        assertThat(equipment.getTrips()).containsOnly(tripBack);
        assertThat(tripBack.getEquipment()).isEqualTo(equipment);

        equipment.setTrips(new HashSet<>());
        assertThat(equipment.getTrips()).doesNotContain(tripBack);
        assertThat(tripBack.getEquipment()).isNull();
    }

    @Test
    void discrimTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        equipment.setDiscrim(discrimBack);
        assertThat(equipment.getDiscrim()).isEqualTo(discrimBack);

        equipment.discrim(null);
        assertThat(equipment.getDiscrim()).isNull();
    }
}
