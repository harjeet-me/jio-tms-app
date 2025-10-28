package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.MessageTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MessageTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Message.class);
        Message message1 = getMessageSample1();
        Message message2 = new Message();
        assertThat(message1).isNotEqualTo(message2);

        message2.setId(message1.getId());
        assertThat(message1).isEqualTo(message2);

        message2 = getMessageSample2();
        assertThat(message1).isNotEqualTo(message2);
    }

    @Test
    void auditInfoTest() {
        Message message = getMessageRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        message.setAuditInfo(auditInfoBack);
        assertThat(message.getAuditInfo()).isEqualTo(auditInfoBack);

        message.auditInfo(null);
        assertThat(message.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Message message = getMessageRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        message.setDiscrim(discrimBack);
        assertThat(message.getDiscrim()).isEqualTo(discrimBack);

        message.discrim(null);
        assertThat(message.getDiscrim()).isNull();
    }

    @Test
    void conversationTest() {
        Message message = getMessageRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        message.setConversation(conversationBack);
        assertThat(message.getConversation()).isEqualTo(conversationBack);
        assertThat(conversationBack.getMessage()).isEqualTo(message);

        message.conversation(null);
        assertThat(message.getConversation()).isNull();
        assertThat(conversationBack.getMessage()).isNull();
    }
}
