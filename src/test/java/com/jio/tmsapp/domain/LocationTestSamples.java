package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class LocationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Location getLocationSample1() {
        return new Location()
            .id(1L)
            .company("company1")
            .address("address1")
            .streetAddress("streetAddress1")
            .city("city1")
            .stateProvince("stateProvince1")
            .postalCode("postalCode1")
            .latitude(1)
            .longitude(1)
            .addressType("addressType1")
            .validFor("validFor1");
    }

    public static Location getLocationSample2() {
        return new Location()
            .id(2L)
            .company("company2")
            .address("address2")
            .streetAddress("streetAddress2")
            .city("city2")
            .stateProvince("stateProvince2")
            .postalCode("postalCode2")
            .latitude(2)
            .longitude(2)
            .addressType("addressType2")
            .validFor("validFor2");
    }

    public static Location getLocationRandomSampleGenerator() {
        return new Location()
            .id(longCount.incrementAndGet())
            .company(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .streetAddress(UUID.randomUUID().toString())
            .city(UUID.randomUUID().toString())
            .stateProvince(UUID.randomUUID().toString())
            .postalCode(UUID.randomUUID().toString())
            .latitude(intCount.incrementAndGet())
            .longitude(intCount.incrementAndGet())
            .addressType(UUID.randomUUID().toString())
            .validFor(UUID.randomUUID().toString());
    }
}
