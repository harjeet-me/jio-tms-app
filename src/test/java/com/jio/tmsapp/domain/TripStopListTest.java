package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.TripStopListTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TripStopListTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TripStopList.class);
        TripStopList tripStopList1 = getTripStopListSample1();
        TripStopList tripStopList2 = new TripStopList();
        assertThat(tripStopList1).isNotEqualTo(tripStopList2);

        tripStopList2.setId(tripStopList1.getId());
        assertThat(tripStopList1).isEqualTo(tripStopList2);

        tripStopList2 = getTripStopListSample2();
        assertThat(tripStopList1).isNotEqualTo(tripStopList2);
    }

    @Test
    void hashCodeVerifier() {
        TripStopList tripStopList = new TripStopList();
        assertThat(tripStopList.hashCode()).isZero();

        TripStopList tripStopList1 = getTripStopListSample1();
        tripStopList.setId(tripStopList1.getId());
        assertThat(tripStopList).hasSameHashCodeAs(tripStopList1);
    }
}
