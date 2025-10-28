package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ConsigneeTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ConsigneeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Consignee.class);
        Consignee consignee1 = getConsigneeSample1();
        Consignee consignee2 = new Consignee();
        assertThat(consignee1).isNotEqualTo(consignee2);

        consignee2.setId(consignee1.getId());
        assertThat(consignee1).isEqualTo(consignee2);

        consignee2 = getConsigneeSample2();
        assertThat(consignee1).isNotEqualTo(consignee2);
    }

    @Test
    void dynamicDataTest() {
        Consignee consignee = getConsigneeRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        consignee.setDynamicData(dynamicDataBack);
        assertThat(consignee.getDynamicData()).isEqualTo(dynamicDataBack);

        consignee.dynamicData(null);
        assertThat(consignee.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Consignee consignee = getConsigneeRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        consignee.setAuditInfo(auditInfoBack);
        assertThat(consignee.getAuditInfo()).isEqualTo(auditInfoBack);

        consignee.auditInfo(null);
        assertThat(consignee.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Consignee consignee = getConsigneeRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        consignee.setDiscrim(discrimBack);
        assertThat(consignee.getDiscrim()).isEqualTo(discrimBack);

        consignee.discrim(null);
        assertThat(consignee.getDiscrim()).isNull();
    }

    @Test
    void tripTest() {
        Consignee consignee = getConsigneeRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        consignee.setTrip(tripBack);
        assertThat(consignee.getTrip()).isEqualTo(tripBack);

        consignee.trip(null);
        assertThat(consignee.getTrip()).isNull();
    }
}
