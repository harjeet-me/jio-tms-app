package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.ContactListTestSamples.*;
import static com.jio.tmsapp.domain.ContactTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Contact.class);
        Contact contact1 = getContactSample1();
        Contact contact2 = new Contact();
        assertThat(contact1).isNotEqualTo(contact2);

        contact2.setId(contact1.getId());
        assertThat(contact1).isEqualTo(contact2);

        contact2 = getContactSample2();
        assertThat(contact1).isNotEqualTo(contact2);
    }

    @Test
    void dynamicDataTest() {
        Contact contact = getContactRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        contact.setDynamicData(dynamicDataBack);
        assertThat(contact.getDynamicData()).isEqualTo(dynamicDataBack);

        contact.dynamicData(null);
        assertThat(contact.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Contact contact = getContactRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        contact.setAuditInfo(auditInfoBack);
        assertThat(contact.getAuditInfo()).isEqualTo(auditInfoBack);

        contact.auditInfo(null);
        assertThat(contact.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Contact contact = getContactRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        contact.setDiscrim(discrimBack);
        assertThat(contact.getDiscrim()).isEqualTo(discrimBack);

        contact.discrim(null);
        assertThat(contact.getDiscrim()).isNull();
    }

    @Test
    void contactListTest() {
        Contact contact = getContactRandomSampleGenerator();
        ContactList contactListBack = getContactListRandomSampleGenerator();

        contact.setContactList(contactListBack);
        assertThat(contact.getContactList()).isEqualTo(contactListBack);

        contact.contactList(null);
        assertThat(contact.getContactList()).isNull();
    }
}
