package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class InvoiceReportTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static InvoiceReport getInvoiceReportSample1() {
        return new InvoiceReport().id(1L).customer(1L).remarks("remarks1");
    }

    public static InvoiceReport getInvoiceReportSample2() {
        return new InvoiceReport().id(2L).customer(2L).remarks("remarks2");
    }

    public static InvoiceReport getInvoiceReportRandomSampleGenerator() {
        return new InvoiceReport()
            .id(longCount.incrementAndGet())
            .customer(longCount.incrementAndGet())
            .remarks(UUID.randomUUID().toString());
    }
}
