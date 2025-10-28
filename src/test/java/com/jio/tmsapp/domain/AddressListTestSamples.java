package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class AddressListTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AddressList getAddressListSample1() {
        return new AddressList().id(1L);
    }

    public static AddressList getAddressListSample2() {
        return new AddressList().id(2L);
    }

    public static AddressList getAddressListRandomSampleGenerator() {
        return new AddressList().id(longCount.incrementAndGet());
    }
}
