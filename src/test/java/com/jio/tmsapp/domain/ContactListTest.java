package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CarrierTestSamples.*;
import static com.jio.tmsapp.domain.ContactListTestSamples.*;
import static com.jio.tmsapp.domain.ContactTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ContactListTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ContactList.class);
        ContactList contactList1 = getContactListSample1();
        ContactList contactList2 = new ContactList();
        assertThat(contactList1).isNotEqualTo(contactList2);

        contactList2.setId(contactList1.getId());
        assertThat(contactList1).isEqualTo(contactList2);

        contactList2 = getContactListSample2();
        assertThat(contactList1).isNotEqualTo(contactList2);
    }

    @Test
    void dynamicDataTest() {
        ContactList contactList = getContactListRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        contactList.setDynamicData(dynamicDataBack);
        assertThat(contactList.getDynamicData()).isEqualTo(dynamicDataBack);

        contactList.dynamicData(null);
        assertThat(contactList.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        ContactList contactList = getContactListRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        contactList.setAuditInfo(auditInfoBack);
        assertThat(contactList.getAuditInfo()).isEqualTo(auditInfoBack);

        contactList.auditInfo(null);
        assertThat(contactList.getAuditInfo()).isNull();
    }

    @Test
    void contactTest() {
        ContactList contactList = getContactListRandomSampleGenerator();
        Contact contactBack = getContactRandomSampleGenerator();

        contactList.addContact(contactBack);
        assertThat(contactList.getContacts()).containsOnly(contactBack);
        assertThat(contactBack.getContactList()).isEqualTo(contactList);

        contactList.removeContact(contactBack);
        assertThat(contactList.getContacts()).doesNotContain(contactBack);
        assertThat(contactBack.getContactList()).isNull();

        contactList.contacts(new HashSet<>(Set.of(contactBack)));
        assertThat(contactList.getContacts()).containsOnly(contactBack);
        assertThat(contactBack.getContactList()).isEqualTo(contactList);

        contactList.setContacts(new HashSet<>());
        assertThat(contactList.getContacts()).doesNotContain(contactBack);
        assertThat(contactBack.getContactList()).isNull();
    }

    @Test
    void discrimTest() {
        ContactList contactList = getContactListRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        contactList.setDiscrim(discrimBack);
        assertThat(contactList.getDiscrim()).isEqualTo(discrimBack);

        contactList.discrim(null);
        assertThat(contactList.getDiscrim()).isNull();
    }

    @Test
    void customerTest() {
        ContactList contactList = getContactListRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        contactList.setCustomer(customerBack);
        assertThat(contactList.getCustomer()).isEqualTo(customerBack);
        assertThat(customerBack.getContactList()).isEqualTo(contactList);

        contactList.customer(null);
        assertThat(contactList.getCustomer()).isNull();
        assertThat(customerBack.getContactList()).isNull();
    }

    @Test
    void carrierTest() {
        ContactList contactList = getContactListRandomSampleGenerator();
        Carrier carrierBack = getCarrierRandomSampleGenerator();

        contactList.setCarrier(carrierBack);
        assertThat(contactList.getCarrier()).isEqualTo(carrierBack);
        assertThat(carrierBack.getContactList()).isEqualTo(contactList);

        contactList.carrier(null);
        assertThat(contactList.getCarrier()).isNull();
        assertThat(carrierBack.getContactList()).isNull();
    }
}
