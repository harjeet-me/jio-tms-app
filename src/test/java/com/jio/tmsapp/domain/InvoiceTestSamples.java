package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class InvoiceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Invoice getInvoiceSample1() {
        return new Invoice()
            .id(1L)
            .orderNo("orderNo1")
            .invoiceNo("invoiceNo1")
            .refValue1("refValue11")
            .refValue2("refValue21")
            .refValue3("refValue31")
            .payRefNo("payRefNo1")
            .remarks("remarks1")
            .customerInfo("customerInfo1")
            .payterm("payterm1");
    }

    public static Invoice getInvoiceSample2() {
        return new Invoice()
            .id(2L)
            .orderNo("orderNo2")
            .invoiceNo("invoiceNo2")
            .refValue1("refValue12")
            .refValue2("refValue22")
            .refValue3("refValue32")
            .payRefNo("payRefNo2")
            .remarks("remarks2")
            .customerInfo("customerInfo2")
            .payterm("payterm2");
    }

    public static Invoice getInvoiceRandomSampleGenerator() {
        return new Invoice()
            .id(longCount.incrementAndGet())
            .orderNo(UUID.randomUUID().toString())
            .invoiceNo(UUID.randomUUID().toString())
            .refValue1(UUID.randomUUID().toString())
            .refValue2(UUID.randomUUID().toString())
            .refValue3(UUID.randomUUID().toString())
            .payRefNo(UUID.randomUUID().toString())
            .remarks(UUID.randomUUID().toString())
            .customerInfo(UUID.randomUUID().toString())
            .payterm(UUID.randomUUID().toString());
    }
}
