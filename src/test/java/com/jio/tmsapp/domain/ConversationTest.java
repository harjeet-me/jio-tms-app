package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DriverTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EmailTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.MessageTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ConversationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Conversation.class);
        Conversation conversation1 = getConversationSample1();
        Conversation conversation2 = new Conversation();
        assertThat(conversation1).isNotEqualTo(conversation2);

        conversation2.setId(conversation1.getId());
        assertThat(conversation1).isEqualTo(conversation2);

        conversation2 = getConversationSample2();
        assertThat(conversation1).isNotEqualTo(conversation2);
    }

    @Test
    void dynamicDataTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        conversation.setDynamicData(dynamicDataBack);
        assertThat(conversation.getDynamicData()).isEqualTo(dynamicDataBack);

        conversation.dynamicData(null);
        assertThat(conversation.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        conversation.setAuditInfo(auditInfoBack);
        assertThat(conversation.getAuditInfo()).isEqualTo(auditInfoBack);

        conversation.auditInfo(null);
        assertThat(conversation.getAuditInfo()).isNull();
    }

    @Test
    void messageTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Message messageBack = getMessageRandomSampleGenerator();

        conversation.setMessage(messageBack);
        assertThat(conversation.getMessage()).isEqualTo(messageBack);

        conversation.message(null);
        assertThat(conversation.getMessage()).isNull();
    }

    @Test
    void emailTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Email emailBack = getEmailRandomSampleGenerator();

        conversation.addEmail(emailBack);
        assertThat(conversation.getEmails()).containsOnly(emailBack);
        assertThat(emailBack.getConversation()).isEqualTo(conversation);

        conversation.removeEmail(emailBack);
        assertThat(conversation.getEmails()).doesNotContain(emailBack);
        assertThat(emailBack.getConversation()).isNull();

        conversation.emails(new HashSet<>(Set.of(emailBack)));
        assertThat(conversation.getEmails()).containsOnly(emailBack);
        assertThat(emailBack.getConversation()).isEqualTo(conversation);

        conversation.setEmails(new HashSet<>());
        assertThat(conversation.getEmails()).doesNotContain(emailBack);
        assertThat(emailBack.getConversation()).isNull();
    }

    @Test
    void discrimTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        conversation.setDiscrim(discrimBack);
        assertThat(conversation.getDiscrim()).isEqualTo(discrimBack);

        conversation.discrim(null);
        assertThat(conversation.getDiscrim()).isNull();
    }

    @Test
    void customerTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        conversation.setCustomer(customerBack);
        assertThat(conversation.getCustomer()).isEqualTo(customerBack);
        assertThat(customerBack.getConversation()).isEqualTo(conversation);

        conversation.customer(null);
        assertThat(conversation.getCustomer()).isNull();
        assertThat(customerBack.getConversation()).isNull();
    }

    @Test
    void tripTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        conversation.setTrip(tripBack);
        assertThat(conversation.getTrip()).isEqualTo(tripBack);
        assertThat(tripBack.getConversation()).isEqualTo(conversation);

        conversation.trip(null);
        assertThat(conversation.getTrip()).isNull();
        assertThat(tripBack.getConversation()).isNull();
    }

    @Test
    void invoiceTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        conversation.setInvoice(invoiceBack);
        assertThat(conversation.getInvoice()).isEqualTo(invoiceBack);
        assertThat(invoiceBack.getConversation()).isEqualTo(conversation);

        conversation.invoice(null);
        assertThat(conversation.getInvoice()).isNull();
        assertThat(invoiceBack.getConversation()).isNull();
    }

    @Test
    void driverTest() {
        Conversation conversation = getConversationRandomSampleGenerator();
        Driver driverBack = getDriverRandomSampleGenerator();

        conversation.setDriver(driverBack);
        assertThat(conversation.getDriver()).isEqualTo(driverBack);
        assertThat(driverBack.getConversation()).isEqualTo(conversation);

        conversation.driver(null);
        assertThat(conversation.getDriver()).isNull();
        assertThat(driverBack.getConversation()).isNull();
    }
}
