package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AccountHistoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AccountHistory getAccountHistorySample1() {
        return new AccountHistory().id(1L).enityName("enityName1").entityLink("entityLink1").action("action1");
    }

    public static AccountHistory getAccountHistorySample2() {
        return new AccountHistory().id(2L).enityName("enityName2").entityLink("entityLink2").action("action2");
    }

    public static AccountHistory getAccountHistoryRandomSampleGenerator() {
        return new AccountHistory()
            .id(longCount.incrementAndGet())
            .enityName(UUID.randomUUID().toString())
            .entityLink(UUID.randomUUID().toString())
            .action(UUID.randomUUID().toString());
    }
}
