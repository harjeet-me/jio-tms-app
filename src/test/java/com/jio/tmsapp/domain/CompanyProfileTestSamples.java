package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CompanyProfileTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static CompanyProfile getCompanyProfileSample1() {
        return new CompanyProfile()
            .id(1L)
            .company("company1")
            .address("address1")
            .streetAddress("streetAddress1")
            .city("city1")
            .stateProvince("stateProvince1")
            .postalCode("postalCode1")
            .email("email1")
            .website("website1")
            .phoneNumber(1L)
            .dot("dot1")
            .mc(1L);
    }

    public static CompanyProfile getCompanyProfileSample2() {
        return new CompanyProfile()
            .id(2L)
            .company("company2")
            .address("address2")
            .streetAddress("streetAddress2")
            .city("city2")
            .stateProvince("stateProvince2")
            .postalCode("postalCode2")
            .email("email2")
            .website("website2")
            .phoneNumber(2L)
            .dot("dot2")
            .mc(2L);
    }

    public static CompanyProfile getCompanyProfileRandomSampleGenerator() {
        return new CompanyProfile()
            .id(longCount.incrementAndGet())
            .company(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .streetAddress(UUID.randomUUID().toString())
            .city(UUID.randomUUID().toString())
            .stateProvince(UUID.randomUUID().toString())
            .postalCode(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .website(UUID.randomUUID().toString())
            .phoneNumber(longCount.incrementAndGet())
            .dot(UUID.randomUUID().toString())
            .mc(longCount.incrementAndGet());
    }
}
