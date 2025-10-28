package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DynamicDataTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static DynamicData getDynamicDataSample1() {
        return new DynamicData().id(1L).desc("desc1");
    }

    public static DynamicData getDynamicDataSample2() {
        return new DynamicData().id(2L).desc("desc2");
    }

    public static DynamicData getDynamicDataRandomSampleGenerator() {
        return new DynamicData().id(longCount.incrementAndGet()).desc(UUID.randomUUID().toString());
    }
}
