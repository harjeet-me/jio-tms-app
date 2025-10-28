package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DiscrimTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Discrim getDiscrimSample1() {
        return new Discrim().id(1L).name("name1");
    }

    public static Discrim getDiscrimSample2() {
        return new Discrim().id(2L).name("name2");
    }

    public static Discrim getDiscrimRandomSampleGenerator() {
        return new Discrim().id(longCount.incrementAndGet()).name(UUID.randomUUID().toString());
    }
}
