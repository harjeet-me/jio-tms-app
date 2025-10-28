package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TripStopTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static TripStop getTripStopSample1() {
        return new TripStop().id(1L).equipmentNo("equipmentNo1").driverInstruction("driverInstruction1");
    }

    public static TripStop getTripStopSample2() {
        return new TripStop().id(2L).equipmentNo("equipmentNo2").driverInstruction("driverInstruction2");
    }

    public static TripStop getTripStopRandomSampleGenerator() {
        return new TripStop()
            .id(longCount.incrementAndGet())
            .equipmentNo(UUID.randomUUID().toString())
            .driverInstruction(UUID.randomUUID().toString());
    }
}
