package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CustomerTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Customer getCustomerSample1() {
        return new Customer()
            .id(1L)
            .company("company1")
            .firstName("firstName1")
            .lastName("lastName1")
            .email("email1")
            .website("website1")
            .phoneNumber(1L)
            .phoneNumberExt(1L)
            .fax(1L)
            .address("address1")
            .streetAddress("streetAddress1")
            .city("city1")
            .stateProvince("stateProvince1")
            .postalCode("postalCode1")
            .dot("dot1")
            .mc(1L)
            .taxId("taxId1")
            .notes("notes1")
            .payterms("payterms1");
    }

    public static Customer getCustomerSample2() {
        return new Customer()
            .id(2L)
            .company("company2")
            .firstName("firstName2")
            .lastName("lastName2")
            .email("email2")
            .website("website2")
            .phoneNumber(2L)
            .phoneNumberExt(2L)
            .fax(2L)
            .address("address2")
            .streetAddress("streetAddress2")
            .city("city2")
            .stateProvince("stateProvince2")
            .postalCode("postalCode2")
            .dot("dot2")
            .mc(2L)
            .taxId("taxId2")
            .notes("notes2")
            .payterms("payterms2");
    }

    public static Customer getCustomerRandomSampleGenerator() {
        return new Customer()
            .id(longCount.incrementAndGet())
            .company(UUID.randomUUID().toString())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .website(UUID.randomUUID().toString())
            .phoneNumber(longCount.incrementAndGet())
            .phoneNumberExt(longCount.incrementAndGet())
            .fax(longCount.incrementAndGet())
            .address(UUID.randomUUID().toString())
            .streetAddress(UUID.randomUUID().toString())
            .city(UUID.randomUUID().toString())
            .stateProvince(UUID.randomUUID().toString())
            .postalCode(UUID.randomUUID().toString())
            .dot(UUID.randomUUID().toString())
            .mc(longCount.incrementAndGet())
            .taxId(UUID.randomUUID().toString())
            .notes(UUID.randomUUID().toString())
            .payterms(UUID.randomUUID().toString());
    }
}
