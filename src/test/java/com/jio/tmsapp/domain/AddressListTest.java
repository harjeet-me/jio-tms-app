package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AddressListTestSamples.*;
import static com.jio.tmsapp.domain.CarrierTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.LocationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AddressListTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AddressList.class);
        AddressList addressList1 = getAddressListSample1();
        AddressList addressList2 = new AddressList();
        assertThat(addressList1).isNotEqualTo(addressList2);

        addressList2.setId(addressList1.getId());
        assertThat(addressList1).isEqualTo(addressList2);

        addressList2 = getAddressListSample2();
        assertThat(addressList1).isNotEqualTo(addressList2);
    }

    @Test
    void hashCodeVerifier() {
        AddressList addressList = new AddressList();
        assertThat(addressList.hashCode()).isZero();

        AddressList addressList1 = getAddressListSample1();
        addressList.setId(addressList1.getId());
        assertThat(addressList).hasSameHashCodeAs(addressList1);
    }

    @Test
    void addressTest() {
        AddressList addressList = getAddressListRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        addressList.addAddress(locationBack);
        assertThat(addressList.getAddresses()).containsOnly(locationBack);
        assertThat(locationBack.getAddressList()).isEqualTo(addressList);

        addressList.removeAddress(locationBack);
        assertThat(addressList.getAddresses()).doesNotContain(locationBack);
        assertThat(locationBack.getAddressList()).isNull();

        addressList.addresses(new HashSet<>(Set.of(locationBack)));
        assertThat(addressList.getAddresses()).containsOnly(locationBack);
        assertThat(locationBack.getAddressList()).isEqualTo(addressList);

        addressList.setAddresses(new HashSet<>());
        assertThat(addressList.getAddresses()).doesNotContain(locationBack);
        assertThat(locationBack.getAddressList()).isNull();
    }

    @Test
    void customerTest() {
        AddressList addressList = getAddressListRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        addressList.setCustomer(customerBack);
        assertThat(addressList.getCustomer()).isEqualTo(customerBack);
        assertThat(customerBack.getAddressList()).isEqualTo(addressList);

        addressList.customer(null);
        assertThat(addressList.getCustomer()).isNull();
        assertThat(customerBack.getAddressList()).isNull();
    }

    @Test
    void carrierTest() {
        AddressList addressList = getAddressListRandomSampleGenerator();
        Carrier carrierBack = getCarrierRandomSampleGenerator();

        addressList.setCarrier(carrierBack);
        assertThat(addressList.getCarrier()).isEqualTo(carrierBack);
        assertThat(carrierBack.getAddressList()).isEqualTo(addressList);

        addressList.carrier(null);
        assertThat(addressList.getCarrier()).isNull();
        assertThat(carrierBack.getAddressList()).isNull();
    }
}
