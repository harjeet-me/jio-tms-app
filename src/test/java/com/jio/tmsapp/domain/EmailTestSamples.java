package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EmailTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Email getEmailSample1() {
        return new Email()
            .id(1L)
            .userto("userto1")
            .usercc("usercc1")
            .userbcc("userbcc1")
            .subject("subject1")
            .message("message1")
            .status("status1");
    }

    public static Email getEmailSample2() {
        return new Email()
            .id(2L)
            .userto("userto2")
            .usercc("usercc2")
            .userbcc("userbcc2")
            .subject("subject2")
            .message("message2")
            .status("status2");
    }

    public static Email getEmailRandomSampleGenerator() {
        return new Email()
            .id(longCount.incrementAndGet())
            .userto(UUID.randomUUID().toString())
            .usercc(UUID.randomUUID().toString())
            .userbcc(UUID.randomUUID().toString())
            .subject(UUID.randomUUID().toString())
            .message(UUID.randomUUID().toString())
            .status(UUID.randomUUID().toString());
    }
}
