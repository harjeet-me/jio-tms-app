package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AddressListTestSamples.*;
import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CarrierTestSamples.*;
import static com.jio.tmsapp.domain.ContactListTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.InsuranceTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CarrierTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Carrier.class);
        Carrier carrier1 = getCarrierSample1();
        Carrier carrier2 = new Carrier();
        assertThat(carrier1).isNotEqualTo(carrier2);

        carrier2.setId(carrier1.getId());
        assertThat(carrier1).isEqualTo(carrier2);

        carrier2 = getCarrierSample2();
        assertThat(carrier1).isNotEqualTo(carrier2);
    }

    @Test
    void dynamicDataTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        carrier.setDynamicData(dynamicDataBack);
        assertThat(carrier.getDynamicData()).isEqualTo(dynamicDataBack);

        carrier.dynamicData(null);
        assertThat(carrier.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        carrier.setAuditInfo(auditInfoBack);
        assertThat(carrier.getAuditInfo()).isEqualTo(auditInfoBack);

        carrier.auditInfo(null);
        assertThat(carrier.getAuditInfo()).isNull();
    }

    @Test
    void addressListTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        AddressList addressListBack = getAddressListRandomSampleGenerator();

        carrier.setAddressList(addressListBack);
        assertThat(carrier.getAddressList()).isEqualTo(addressListBack);

        carrier.addressList(null);
        assertThat(carrier.getAddressList()).isNull();
    }

    @Test
    void contactListTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        ContactList contactListBack = getContactListRandomSampleGenerator();

        carrier.setContactList(contactListBack);
        assertThat(carrier.getContactList()).isEqualTo(contactListBack);

        carrier.contactList(null);
        assertThat(carrier.getContactList()).isNull();
    }

    @Test
    void operInsuranceTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        Insurance insuranceBack = getInsuranceRandomSampleGenerator();

        carrier.setOperInsurance(insuranceBack);
        assertThat(carrier.getOperInsurance()).isEqualTo(insuranceBack);

        carrier.operInsurance(null);
        assertThat(carrier.getOperInsurance()).isNull();
    }

    @Test
    void loadOrderTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        carrier.addLoadOrder(tripBack);
        assertThat(carrier.getLoadOrders()).containsOnly(tripBack);
        assertThat(tripBack.getCarrier()).isEqualTo(carrier);

        carrier.removeLoadOrder(tripBack);
        assertThat(carrier.getLoadOrders()).doesNotContain(tripBack);
        assertThat(tripBack.getCarrier()).isNull();

        carrier.loadOrders(new HashSet<>(Set.of(tripBack)));
        assertThat(carrier.getLoadOrders()).containsOnly(tripBack);
        assertThat(tripBack.getCarrier()).isEqualTo(carrier);

        carrier.setLoadOrders(new HashSet<>());
        assertThat(carrier.getLoadOrders()).doesNotContain(tripBack);
        assertThat(tripBack.getCarrier()).isNull();
    }

    @Test
    void discrimTest() {
        Carrier carrier = getCarrierRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        carrier.setDiscrim(discrimBack);
        assertThat(carrier.getDiscrim()).isEqualTo(discrimBack);

        carrier.discrim(null);
        assertThat(carrier.getDiscrim()).isNull();
    }
}
