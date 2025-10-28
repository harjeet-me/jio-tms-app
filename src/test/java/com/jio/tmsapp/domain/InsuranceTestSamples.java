package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class InsuranceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Insurance getInsuranceSample1() {
        return new Insurance().id(1L).providerName("providerName1").coverageStatement("coverageStatement1");
    }

    public static Insurance getInsuranceSample2() {
        return new Insurance().id(2L).providerName("providerName2").coverageStatement("coverageStatement2");
    }

    public static Insurance getInsuranceRandomSampleGenerator() {
        return new Insurance()
            .id(longCount.incrementAndGet())
            .providerName(UUID.randomUUID().toString())
            .coverageStatement(UUID.randomUUID().toString());
    }
}
