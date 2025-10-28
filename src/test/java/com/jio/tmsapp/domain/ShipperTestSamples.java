package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ShipperTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Shipper getShipperSample1() {
        return new Shipper()
            .id(1L)
            .company("company1")
            .address("address1")
            .streetAddress("streetAddress1")
            .city("city1")
            .stateProvince("stateProvince1")
            .postalCode("postalCode1")
            .email("email1")
            .phone(1L)
            .dot("dot1")
            .mc(1L)
            .taxId("taxId1")
            .shippingNotes("shippingNotes1");
    }

    public static Shipper getShipperSample2() {
        return new Shipper()
            .id(2L)
            .company("company2")
            .address("address2")
            .streetAddress("streetAddress2")
            .city("city2")
            .stateProvince("stateProvince2")
            .postalCode("postalCode2")
            .email("email2")
            .phone(2L)
            .dot("dot2")
            .mc(2L)
            .taxId("taxId2")
            .shippingNotes("shippingNotes2");
    }

    public static Shipper getShipperRandomSampleGenerator() {
        return new Shipper()
            .id(longCount.incrementAndGet())
            .company(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .streetAddress(UUID.randomUUID().toString())
            .city(UUID.randomUUID().toString())
            .stateProvince(UUID.randomUUID().toString())
            .postalCode(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .phone(longCount.incrementAndGet())
            .dot(UUID.randomUUID().toString())
            .mc(longCount.incrementAndGet())
            .taxId(UUID.randomUUID().toString())
            .shippingNotes(UUID.randomUUID().toString());
    }
}
