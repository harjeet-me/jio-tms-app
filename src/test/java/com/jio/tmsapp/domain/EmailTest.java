package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EmailTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EmailTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Email.class);
        Email email1 = getEmailSample1();
        Email email2 = new Email();
        assertThat(email1).isNotEqualTo(email2);

        email2.setId(email1.getId());
        assertThat(email1).isEqualTo(email2);

        email2 = getEmailSample2();
        assertThat(email1).isNotEqualTo(email2);
    }

    @Test
    void dynamicDataTest() {
        Email email = getEmailRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        email.setDynamicData(dynamicDataBack);
        assertThat(email.getDynamicData()).isEqualTo(dynamicDataBack);

        email.dynamicData(null);
        assertThat(email.getDynamicData()).isNull();
    }

    @Test
    void filesTest() {
        Email email = getEmailRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        email.setFiles(fileEnvelopeBack);
        assertThat(email.getFiles()).isEqualTo(fileEnvelopeBack);

        email.files(null);
        assertThat(email.getFiles()).isNull();
    }

    @Test
    void auditInfoTest() {
        Email email = getEmailRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        email.setAuditInfo(auditInfoBack);
        assertThat(email.getAuditInfo()).isEqualTo(auditInfoBack);

        email.auditInfo(null);
        assertThat(email.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Email email = getEmailRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        email.setDiscrim(discrimBack);
        assertThat(email.getDiscrim()).isEqualTo(discrimBack);

        email.discrim(null);
        assertThat(email.getDiscrim()).isNull();
    }

    @Test
    void conversationTest() {
        Email email = getEmailRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        email.setConversation(conversationBack);
        assertThat(email.getConversation()).isEqualTo(conversationBack);

        email.conversation(null);
        assertThat(email.getConversation()).isNull();
    }
}
