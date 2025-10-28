package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.CommodityTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CommodityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Commodity.class);
        Commodity commodity1 = getCommoditySample1();
        Commodity commodity2 = new Commodity();
        assertThat(commodity1).isNotEqualTo(commodity2);

        commodity2.setId(commodity1.getId());
        assertThat(commodity1).isEqualTo(commodity2);

        commodity2 = getCommoditySample2();
        assertThat(commodity1).isNotEqualTo(commodity2);
    }

    @Test
    void tripTest() {
        Commodity commodity = getCommodityRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        commodity.setTrip(tripBack);
        assertThat(commodity.getTrip()).isEqualTo(tripBack);
        assertThat(tripBack.getCommodity()).isEqualTo(commodity);

        commodity.trip(null);
        assertThat(commodity.getTrip()).isNull();
        assertThat(tripBack.getCommodity()).isNull();
    }
}
