package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AddressListTestSamples.*;
import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ContactListTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.PaymentTestSamples.*;
import static com.jio.tmsapp.domain.ProductItemTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CustomerTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Customer.class);
        Customer customer1 = getCustomerSample1();
        Customer customer2 = new Customer();
        assertThat(customer1).isNotEqualTo(customer2);

        customer2.setId(customer1.getId());
        assertThat(customer1).isEqualTo(customer2);

        customer2 = getCustomerSample2();
        assertThat(customer1).isNotEqualTo(customer2);
    }

    @Test
    void dynamicDataTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        customer.setDynamicData(dynamicDataBack);
        assertThat(customer.getDynamicData()).isEqualTo(dynamicDataBack);

        customer.dynamicData(null);
        assertThat(customer.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        customer.setAuditInfo(auditInfoBack);
        assertThat(customer.getAuditInfo()).isEqualTo(auditInfoBack);

        customer.auditInfo(null);
        assertThat(customer.getAuditInfo()).isNull();
    }

    @Test
    void addressListTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        AddressList addressListBack = getAddressListRandomSampleGenerator();

        customer.setAddressList(addressListBack);
        assertThat(customer.getAddressList()).isEqualTo(addressListBack);

        customer.addressList(null);
        assertThat(customer.getAddressList()).isNull();
    }

    @Test
    void contactListTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        ContactList contactListBack = getContactListRandomSampleGenerator();

        customer.setContactList(contactListBack);
        assertThat(customer.getContactList()).isEqualTo(contactListBack);

        customer.contactList(null);
        assertThat(customer.getContactList()).isNull();
    }

    @Test
    void conversationTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        customer.setConversation(conversationBack);
        assertThat(customer.getConversation()).isEqualTo(conversationBack);

        customer.conversation(null);
        assertThat(customer.getConversation()).isNull();
    }

    @Test
    void filesTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        customer.setFiles(fileEnvelopeBack);
        assertThat(customer.getFiles()).isEqualTo(fileEnvelopeBack);

        customer.files(null);
        assertThat(customer.getFiles()).isNull();
    }

    @Test
    void loadOrderTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        customer.addLoadOrder(tripBack);
        assertThat(customer.getLoadOrders()).containsOnly(tripBack);
        assertThat(tripBack.getCustomer()).isEqualTo(customer);

        customer.removeLoadOrder(tripBack);
        assertThat(customer.getLoadOrders()).doesNotContain(tripBack);
        assertThat(tripBack.getCustomer()).isNull();

        customer.loadOrders(new HashSet<>(Set.of(tripBack)));
        assertThat(customer.getLoadOrders()).containsOnly(tripBack);
        assertThat(tripBack.getCustomer()).isEqualTo(customer);

        customer.setLoadOrders(new HashSet<>());
        assertThat(customer.getLoadOrders()).doesNotContain(tripBack);
        assertThat(tripBack.getCustomer()).isNull();
    }

    @Test
    void invoiceTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        customer.addInvoice(invoiceBack);
        assertThat(customer.getInvoices()).containsOnly(invoiceBack);
        assertThat(invoiceBack.getCustomer()).isEqualTo(customer);

        customer.removeInvoice(invoiceBack);
        assertThat(customer.getInvoices()).doesNotContain(invoiceBack);
        assertThat(invoiceBack.getCustomer()).isNull();

        customer.invoices(new HashSet<>(Set.of(invoiceBack)));
        assertThat(customer.getInvoices()).containsOnly(invoiceBack);
        assertThat(invoiceBack.getCustomer()).isEqualTo(customer);

        customer.setInvoices(new HashSet<>());
        assertThat(customer.getInvoices()).doesNotContain(invoiceBack);
        assertThat(invoiceBack.getCustomer()).isNull();
    }

    @Test
    void paymentTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Payment paymentBack = getPaymentRandomSampleGenerator();

        customer.addPayment(paymentBack);
        assertThat(customer.getPayments()).containsOnly(paymentBack);
        assertThat(paymentBack.getCustomer()).isEqualTo(customer);

        customer.removePayment(paymentBack);
        assertThat(customer.getPayments()).doesNotContain(paymentBack);
        assertThat(paymentBack.getCustomer()).isNull();

        customer.payments(new HashSet<>(Set.of(paymentBack)));
        assertThat(customer.getPayments()).containsOnly(paymentBack);
        assertThat(paymentBack.getCustomer()).isEqualTo(customer);

        customer.setPayments(new HashSet<>());
        assertThat(customer.getPayments()).doesNotContain(paymentBack);
        assertThat(paymentBack.getCustomer()).isNull();
    }

    @Test
    void discrimTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        customer.setDiscrim(discrimBack);
        assertThat(customer.getDiscrim()).isEqualTo(discrimBack);

        customer.discrim(null);
        assertThat(customer.getDiscrim()).isNull();
    }

    @Test
    void chargeTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        ProductItem productItemBack = getProductItemRandomSampleGenerator();

        customer.addCharge(productItemBack);
        assertThat(customer.getCharges()).containsOnly(productItemBack);

        customer.removeCharge(productItemBack);
        assertThat(customer.getCharges()).doesNotContain(productItemBack);

        customer.charges(new HashSet<>(Set.of(productItemBack)));
        assertThat(customer.getCharges()).containsOnly(productItemBack);

        customer.setCharges(new HashSet<>());
        assertThat(customer.getCharges()).doesNotContain(productItemBack);
    }
}
