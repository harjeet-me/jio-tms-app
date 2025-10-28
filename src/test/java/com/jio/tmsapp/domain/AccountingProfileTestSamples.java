package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AccountingProfileTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AccountingProfile getAccountingProfileSample1() {
        return new AccountingProfile()
            .id(1L)
            .name("name1")
            .company("company1")
            .address("address1")
            .phone(1L)
            .email("email1")
            .profile("profile1");
    }

    public static AccountingProfile getAccountingProfileSample2() {
        return new AccountingProfile()
            .id(2L)
            .name("name2")
            .company("company2")
            .address("address2")
            .phone(2L)
            .email("email2")
            .profile("profile2");
    }

    public static AccountingProfile getAccountingProfileRandomSampleGenerator() {
        return new AccountingProfile()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .company(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .phone(longCount.incrementAndGet())
            .email(UUID.randomUUID().toString())
            .profile(UUID.randomUUID().toString());
    }
}
