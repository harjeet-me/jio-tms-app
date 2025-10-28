package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DriverTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Driver getDriverSample1() {
        return new Driver()
            .id(1L)
            .company("company1")
            .firstName("firstName1")
            .lastName("lastName1")
            .email("email1")
            .phoneNumber(1L)
            .licenceNumber("licenceNumber1")
            .remarks("remarks1");
    }

    public static Driver getDriverSample2() {
        return new Driver()
            .id(2L)
            .company("company2")
            .firstName("firstName2")
            .lastName("lastName2")
            .email("email2")
            .phoneNumber(2L)
            .licenceNumber("licenceNumber2")
            .remarks("remarks2");
    }

    public static Driver getDriverRandomSampleGenerator() {
        return new Driver()
            .id(longCount.incrementAndGet())
            .company(UUID.randomUUID().toString())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .phoneNumber(longCount.incrementAndGet())
            .licenceNumber(UUID.randomUUID().toString())
            .remarks(UUID.randomUUID().toString());
    }
}
