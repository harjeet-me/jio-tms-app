package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.PaymentListTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PaymentListTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PaymentList.class);
        PaymentList paymentList1 = getPaymentListSample1();
        PaymentList paymentList2 = new PaymentList();
        assertThat(paymentList1).isNotEqualTo(paymentList2);

        paymentList2.setId(paymentList1.getId());
        assertThat(paymentList1).isEqualTo(paymentList2);

        paymentList2 = getPaymentListSample2();
        assertThat(paymentList1).isNotEqualTo(paymentList2);
    }

    @Test
    void hashCodeVerifier() {
        PaymentList paymentList = new PaymentList();
        assertThat(paymentList.hashCode()).isZero();

        PaymentList paymentList1 = getPaymentListSample1();
        paymentList.setId(paymentList1.getId());
        assertThat(paymentList).hasSameHashCodeAs(paymentList1);
    }
}
