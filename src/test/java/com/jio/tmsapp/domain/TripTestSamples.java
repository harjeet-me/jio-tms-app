package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TripTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Trip getTripSample1() {
        return new Trip()
            .id(1L)
            .customTripNumber("customTripNumber1")
            .description("description1")
            .shipmentNumber("shipmentNumber1")
            .orderNumber("orderNumber1")
            .bol("bol1")
            .currentLocation("currentLocation1")
            .detention(1L)
            .recievedBy("recievedBy1")
            .noOfContainer(1)
            .comments("comments1");
    }

    public static Trip getTripSample2() {
        return new Trip()
            .id(2L)
            .customTripNumber("customTripNumber2")
            .description("description2")
            .shipmentNumber("shipmentNumber2")
            .orderNumber("orderNumber2")
            .bol("bol2")
            .currentLocation("currentLocation2")
            .detention(2L)
            .recievedBy("recievedBy2")
            .noOfContainer(2)
            .comments("comments2");
    }

    public static Trip getTripRandomSampleGenerator() {
        return new Trip()
            .id(longCount.incrementAndGet())
            .customTripNumber(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .shipmentNumber(UUID.randomUUID().toString())
            .orderNumber(UUID.randomUUID().toString())
            .bol(UUID.randomUUID().toString())
            .currentLocation(UUID.randomUUID().toString())
            .detention(longCount.incrementAndGet())
            .recievedBy(UUID.randomUUID().toString())
            .noOfContainer(intCount.incrementAndGet())
            .comments(UUID.randomUUID().toString());
    }
}
