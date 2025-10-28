package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CarrierTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EquipmentTestSamples.*;
import static com.jio.tmsapp.domain.InsuranceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InsuranceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Insurance.class);
        Insurance insurance1 = getInsuranceSample1();
        Insurance insurance2 = new Insurance();
        assertThat(insurance1).isNotEqualTo(insurance2);

        insurance2.setId(insurance1.getId());
        assertThat(insurance1).isEqualTo(insurance2);

        insurance2 = getInsuranceSample2();
        assertThat(insurance1).isNotEqualTo(insurance2);
    }

    @Test
    void dynamicDataTest() {
        Insurance insurance = getInsuranceRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        insurance.setDynamicData(dynamicDataBack);
        assertThat(insurance.getDynamicData()).isEqualTo(dynamicDataBack);

        insurance.dynamicData(null);
        assertThat(insurance.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Insurance insurance = getInsuranceRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        insurance.setAuditInfo(auditInfoBack);
        assertThat(insurance.getAuditInfo()).isEqualTo(auditInfoBack);

        insurance.auditInfo(null);
        assertThat(insurance.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Insurance insurance = getInsuranceRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        insurance.setDiscrim(discrimBack);
        assertThat(insurance.getDiscrim()).isEqualTo(discrimBack);

        insurance.discrim(null);
        assertThat(insurance.getDiscrim()).isNull();
    }

    @Test
    void equipmentTest() {
        Insurance insurance = getInsuranceRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        insurance.setEquipment(equipmentBack);
        assertThat(insurance.getEquipment()).isEqualTo(equipmentBack);
        assertThat(equipmentBack.getInsurance()).isEqualTo(insurance);

        insurance.equipment(null);
        assertThat(insurance.getEquipment()).isNull();
        assertThat(equipmentBack.getInsurance()).isNull();
    }

    @Test
    void carrierTest() {
        Insurance insurance = getInsuranceRandomSampleGenerator();
        Carrier carrierBack = getCarrierRandomSampleGenerator();

        insurance.setCarrier(carrierBack);
        assertThat(insurance.getCarrier()).isEqualTo(carrierBack);
        assertThat(carrierBack.getOperInsurance()).isEqualTo(insurance);

        insurance.carrier(null);
        assertThat(insurance.getCarrier()).isNull();
        assertThat(carrierBack.getOperInsurance()).isNull();
    }
}
