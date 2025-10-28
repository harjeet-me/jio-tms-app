package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ContactListTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ContactList getContactListSample1() {
        return new ContactList().id(1L).name("name1");
    }

    public static ContactList getContactListSample2() {
        return new ContactList().id(2L).name("name2");
    }

    public static ContactList getContactListRandomSampleGenerator() {
        return new ContactList().id(longCount.incrementAndGet()).name(UUID.randomUUID().toString());
    }
}
