package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AuditInfoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AuditInfo getAuditInfoSample1() {
        return new AuditInfo().id(1L).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static AuditInfo getAuditInfoSample2() {
        return new AuditInfo().id(2L).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static AuditInfo getAuditInfoRandomSampleGenerator() {
        return new AuditInfo()
            .id(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
