package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TransactionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Transaction getTransactionSample1() {
        return new Transaction().id(1L).ref("ref1").description("description1").custId(1L);
    }

    public static Transaction getTransactionSample2() {
        return new Transaction().id(2L).ref("ref2").description("description2").custId(2L);
    }

    public static Transaction getTransactionRandomSampleGenerator() {
        return new Transaction()
            .id(longCount.incrementAndGet())
            .ref(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .custId(longCount.incrementAndGet());
    }
}
