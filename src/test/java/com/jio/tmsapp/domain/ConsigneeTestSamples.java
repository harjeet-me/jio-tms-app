package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ConsigneeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Consignee getConsigneeSample1() {
        return new Consignee()
            .id(1L)
            .company("company1")
            .address("address1")
            .streetAddress("streetAddress1")
            .city("city1")
            .stateProvince("stateProvince1")
            .postalCode("postalCode1")
            .email("email1")
            .phoneNumber(1L)
            .dot("dot1")
            .mc(1L)
            .taxId("taxId1");
    }

    public static Consignee getConsigneeSample2() {
        return new Consignee()
            .id(2L)
            .company("company2")
            .address("address2")
            .streetAddress("streetAddress2")
            .city("city2")
            .stateProvince("stateProvince2")
            .postalCode("postalCode2")
            .email("email2")
            .phoneNumber(2L)
            .dot("dot2")
            .mc(2L)
            .taxId("taxId2");
    }

    public static Consignee getConsigneeRandomSampleGenerator() {
        return new Consignee()
            .id(longCount.incrementAndGet())
            .company(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .streetAddress(UUID.randomUUID().toString())
            .city(UUID.randomUUID().toString())
            .stateProvince(UUID.randomUUID().toString())
            .postalCode(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .phoneNumber(longCount.incrementAndGet())
            .dot(UUID.randomUUID().toString())
            .mc(longCount.incrementAndGet())
            .taxId(UUID.randomUUID().toString());
    }
}
