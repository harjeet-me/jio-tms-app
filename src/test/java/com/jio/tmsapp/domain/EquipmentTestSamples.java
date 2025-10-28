package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EquipmentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Equipment getEquipmentSample1() {
        return new Equipment()
            .id(1L)
            .enumber("enumber1")
            .ownershiptype("ownershiptype1")
            .vin("vin1")
            .make("make1")
            .model("model1")
            .description("description1")
            .year("year1")
            .yearPurchased("yearPurchased1")
            .licensePlateNumber("licensePlateNumber1");
    }

    public static Equipment getEquipmentSample2() {
        return new Equipment()
            .id(2L)
            .enumber("enumber2")
            .ownershiptype("ownershiptype2")
            .vin("vin2")
            .make("make2")
            .model("model2")
            .description("description2")
            .year("year2")
            .yearPurchased("yearPurchased2")
            .licensePlateNumber("licensePlateNumber2");
    }

    public static Equipment getEquipmentRandomSampleGenerator() {
        return new Equipment()
            .id(longCount.incrementAndGet())
            .enumber(UUID.randomUUID().toString())
            .ownershiptype(UUID.randomUUID().toString())
            .vin(UUID.randomUUID().toString())
            .make(UUID.randomUUID().toString())
            .model(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .year(UUID.randomUUID().toString())
            .yearPurchased(UUID.randomUUID().toString())
            .licensePlateNumber(UUID.randomUUID().toString());
    }
}
