package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DynamicObjectTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static DynamicObject getDynamicObjectSample1() {
        return new DynamicObject().id(1L).dataKey("dataKey1").dataValue("dataValue1");
    }

    public static DynamicObject getDynamicObjectSample2() {
        return new DynamicObject().id(2L).dataKey("dataKey2").dataValue("dataValue2");
    }

    public static DynamicObject getDynamicObjectRandomSampleGenerator() {
        return new DynamicObject()
            .id(longCount.incrementAndGet())
            .dataKey(UUID.randomUUID().toString())
            .dataValue(UUID.randomUUID().toString());
    }
}
