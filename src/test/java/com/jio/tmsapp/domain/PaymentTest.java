package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.PaymentTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PaymentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Payment.class);
        Payment payment1 = getPaymentSample1();
        Payment payment2 = new Payment();
        assertThat(payment1).isNotEqualTo(payment2);

        payment2.setId(payment1.getId());
        assertThat(payment1).isEqualTo(payment2);

        payment2 = getPaymentSample2();
        assertThat(payment1).isNotEqualTo(payment2);
    }

    @Test
    void dynamicDataTest() {
        Payment payment = getPaymentRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        payment.setDynamicData(dynamicDataBack);
        assertThat(payment.getDynamicData()).isEqualTo(dynamicDataBack);

        payment.dynamicData(null);
        assertThat(payment.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Payment payment = getPaymentRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        payment.setAuditInfo(auditInfoBack);
        assertThat(payment.getAuditInfo()).isEqualTo(auditInfoBack);

        payment.auditInfo(null);
        assertThat(payment.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Payment payment = getPaymentRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        payment.setDiscrim(discrimBack);
        assertThat(payment.getDiscrim()).isEqualTo(discrimBack);

        payment.discrim(null);
        assertThat(payment.getDiscrim()).isNull();
    }

    @Test
    void customerTest() {
        Payment payment = getPaymentRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        payment.setCustomer(customerBack);
        assertThat(payment.getCustomer()).isEqualTo(customerBack);

        payment.customer(null);
        assertThat(payment.getCustomer()).isNull();
    }
}
