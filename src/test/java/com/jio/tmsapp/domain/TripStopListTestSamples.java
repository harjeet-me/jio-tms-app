package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TripStopListTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static TripStopList getTripStopListSample1() {
        return new TripStopList().id(1L);
    }

    public static TripStopList getTripStopListSample2() {
        return new TripStopList().id(2L);
    }

    public static TripStopList getTripStopListRandomSampleGenerator() {
        return new TripStopList().id(longCount.incrementAndGet());
    }
}
