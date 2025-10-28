package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class InvoiceHistoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static InvoiceHistory getInvoiceHistorySample1() {
        return new InvoiceHistory().id(1L).comment("comment1");
    }

    public static InvoiceHistory getInvoiceHistorySample2() {
        return new InvoiceHistory().id(2L).comment("comment2");
    }

    public static InvoiceHistory getInvoiceHistoryRandomSampleGenerator() {
        return new InvoiceHistory().id(longCount.incrementAndGet()).comment(UUID.randomUUID().toString());
    }
}
