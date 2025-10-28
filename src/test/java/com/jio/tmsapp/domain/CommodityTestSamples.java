package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class CommodityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Commodity getCommoditySample1() {
        return new Commodity().id(1L);
    }

    public static Commodity getCommoditySample2() {
        return new Commodity().id(2L);
    }

    public static Commodity getCommodityRandomSampleGenerator() {
        return new Commodity().id(longCount.incrementAndGet());
    }
}
