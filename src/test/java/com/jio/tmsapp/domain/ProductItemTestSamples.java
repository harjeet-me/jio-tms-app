package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProductItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ProductItem getProductItemSample1() {
        return new ProductItem().id(1L).itemName("itemName1").description("description1").defaultQty(1);
    }

    public static ProductItem getProductItemSample2() {
        return new ProductItem().id(2L).itemName("itemName2").description("description2").defaultQty(2);
    }

    public static ProductItem getProductItemRandomSampleGenerator() {
        return new ProductItem()
            .id(longCount.incrementAndGet())
            .itemName(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .defaultQty(intCount.incrementAndGet());
    }
}
