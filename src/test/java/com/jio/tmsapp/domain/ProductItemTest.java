package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.ProductItemTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProductItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductItem.class);
        ProductItem productItem1 = getProductItemSample1();
        ProductItem productItem2 = new ProductItem();
        assertThat(productItem1).isNotEqualTo(productItem2);

        productItem2.setId(productItem1.getId());
        assertThat(productItem1).isEqualTo(productItem2);

        productItem2 = getProductItemSample2();
        assertThat(productItem1).isNotEqualTo(productItem2);
    }

    @Test
    void dynamicDataTest() {
        ProductItem productItem = getProductItemRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        productItem.setDynamicData(dynamicDataBack);
        assertThat(productItem.getDynamicData()).isEqualTo(dynamicDataBack);

        productItem.dynamicData(null);
        assertThat(productItem.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        ProductItem productItem = getProductItemRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        productItem.setAuditInfo(auditInfoBack);
        assertThat(productItem.getAuditInfo()).isEqualTo(auditInfoBack);

        productItem.auditInfo(null);
        assertThat(productItem.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        ProductItem productItem = getProductItemRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        productItem.setDiscrim(discrimBack);
        assertThat(productItem.getDiscrim()).isEqualTo(discrimBack);

        productItem.discrim(null);
        assertThat(productItem.getDiscrim()).isNull();
    }

    @Test
    void customerTest() {
        ProductItem productItem = getProductItemRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        productItem.addCustomer(customerBack);
        assertThat(productItem.getCustomers()).containsOnly(customerBack);
        assertThat(customerBack.getCharges()).containsOnly(productItem);

        productItem.removeCustomer(customerBack);
        assertThat(productItem.getCustomers()).doesNotContain(customerBack);
        assertThat(customerBack.getCharges()).doesNotContain(productItem);

        productItem.customers(new HashSet<>(Set.of(customerBack)));
        assertThat(productItem.getCustomers()).containsOnly(customerBack);
        assertThat(customerBack.getCharges()).containsOnly(productItem);

        productItem.setCustomers(new HashSet<>());
        assertThat(productItem.getCustomers()).doesNotContain(customerBack);
        assertThat(customerBack.getCharges()).doesNotContain(productItem);
    }
}
