package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ReportTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Report getReportSample1() {
        return new Report().id(1L).description("description1").emailTo("emailTo1");
    }

    public static Report getReportSample2() {
        return new Report().id(2L).description("description2").emailTo("emailTo2");
    }

    public static Report getReportRandomSampleGenerator() {
        return new Report().id(longCount.incrementAndGet()).description(UUID.randomUUID().toString()).emailTo(UUID.randomUUID().toString());
    }
}
