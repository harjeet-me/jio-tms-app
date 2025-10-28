package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FileEnvelopeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static FileEnvelope getFileEnvelopeSample1() {
        return new FileEnvelope().id(1L).name("name1").desc("desc1");
    }

    public static FileEnvelope getFileEnvelopeSample2() {
        return new FileEnvelope().id(2L).name("name2").desc("desc2");
    }

    public static FileEnvelope getFileEnvelopeRandomSampleGenerator() {
        return new FileEnvelope().id(longCount.incrementAndGet()).name(UUID.randomUUID().toString()).desc(UUID.randomUUID().toString());
    }
}
