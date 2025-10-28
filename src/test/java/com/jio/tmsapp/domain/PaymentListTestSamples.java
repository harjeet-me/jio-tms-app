package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class PaymentListTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static PaymentList getPaymentListSample1() {
        return new PaymentList().id(1L);
    }

    public static PaymentList getPaymentListSample2() {
        return new PaymentList().id(2L);
    }

    public static PaymentList getPaymentListRandomSampleGenerator() {
        return new PaymentList().id(longCount.incrementAndGet());
    }
}
