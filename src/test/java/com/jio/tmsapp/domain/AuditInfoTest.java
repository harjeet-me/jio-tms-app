package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AccountingProfileTestSamples.*;
import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CarrierTestSamples.*;
import static com.jio.tmsapp.domain.CompanyProfileTestSamples.*;
import static com.jio.tmsapp.domain.ConsigneeTestSamples.*;
import static com.jio.tmsapp.domain.ContactListTestSamples.*;
import static com.jio.tmsapp.domain.ContactTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DriverTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EmailTestSamples.*;
import static com.jio.tmsapp.domain.EquipmentTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.FileSystemTestSamples.*;
import static com.jio.tmsapp.domain.InsuranceTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceItemTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.LocationTestSamples.*;
import static com.jio.tmsapp.domain.MessageTestSamples.*;
import static com.jio.tmsapp.domain.PaymentTestSamples.*;
import static com.jio.tmsapp.domain.ProductItemTestSamples.*;
import static com.jio.tmsapp.domain.ReportTestSamples.*;
import static com.jio.tmsapp.domain.ShipperTestSamples.*;
import static com.jio.tmsapp.domain.TransactionTestSamples.*;
import static com.jio.tmsapp.domain.TripStopTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AuditInfoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AuditInfo.class);
        AuditInfo auditInfo1 = getAuditInfoSample1();
        AuditInfo auditInfo2 = new AuditInfo();
        assertThat(auditInfo1).isNotEqualTo(auditInfo2);

        auditInfo2.setId(auditInfo1.getId());
        assertThat(auditInfo1).isEqualTo(auditInfo2);

        auditInfo2 = getAuditInfoSample2();
        assertThat(auditInfo1).isNotEqualTo(auditInfo2);
    }

    @Test
    void fileEnvelopeTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        auditInfo.setFileEnvelope(fileEnvelopeBack);
        assertThat(auditInfo.getFileEnvelope()).isEqualTo(fileEnvelopeBack);
        assertThat(fileEnvelopeBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.fileEnvelope(null);
        assertThat(auditInfo.getFileEnvelope()).isNull();
        assertThat(fileEnvelopeBack.getAuditInfo()).isNull();
    }

    @Test
    void fileSystemTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        FileSystem fileSystemBack = getFileSystemRandomSampleGenerator();

        auditInfo.setFileSystem(fileSystemBack);
        assertThat(auditInfo.getFileSystem()).isEqualTo(fileSystemBack);
        assertThat(fileSystemBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.fileSystem(null);
        assertThat(auditInfo.getFileSystem()).isNull();
        assertThat(fileSystemBack.getAuditInfo()).isNull();
    }

    @Test
    void emailTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Email emailBack = getEmailRandomSampleGenerator();

        auditInfo.setEmail(emailBack);
        assertThat(auditInfo.getEmail()).isEqualTo(emailBack);
        assertThat(emailBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.email(null);
        assertThat(auditInfo.getEmail()).isNull();
        assertThat(emailBack.getAuditInfo()).isNull();
    }

    @Test
    void conversationTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        auditInfo.setConversation(conversationBack);
        assertThat(auditInfo.getConversation()).isEqualTo(conversationBack);
        assertThat(conversationBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.conversation(null);
        assertThat(auditInfo.getConversation()).isNull();
        assertThat(conversationBack.getAuditInfo()).isNull();
    }

    @Test
    void messageTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Message messageBack = getMessageRandomSampleGenerator();

        auditInfo.setMessage(messageBack);
        assertThat(auditInfo.getMessage()).isEqualTo(messageBack);
        assertThat(messageBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.message(null);
        assertThat(auditInfo.getMessage()).isNull();
        assertThat(messageBack.getAuditInfo()).isNull();
    }

    @Test
    void dynamicDataTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        auditInfo.setDynamicData(dynamicDataBack);
        assertThat(auditInfo.getDynamicData()).isEqualTo(dynamicDataBack);
        assertThat(dynamicDataBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.dynamicData(null);
        assertThat(auditInfo.getDynamicData()).isNull();
        assertThat(dynamicDataBack.getAuditInfo()).isNull();
    }

    @Test
    void companyProfileTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        CompanyProfile companyProfileBack = getCompanyProfileRandomSampleGenerator();

        auditInfo.setCompanyProfile(companyProfileBack);
        assertThat(auditInfo.getCompanyProfile()).isEqualTo(companyProfileBack);
        assertThat(companyProfileBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.companyProfile(null);
        assertThat(auditInfo.getCompanyProfile()).isNull();
        assertThat(companyProfileBack.getAuditInfo()).isNull();
    }

    @Test
    void customerTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        auditInfo.setCustomer(customerBack);
        assertThat(auditInfo.getCustomer()).isEqualTo(customerBack);
        assertThat(customerBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.customer(null);
        assertThat(auditInfo.getCustomer()).isNull();
        assertThat(customerBack.getAuditInfo()).isNull();
    }

    @Test
    void tripTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        auditInfo.setTrip(tripBack);
        assertThat(auditInfo.getTrip()).isEqualTo(tripBack);
        assertThat(tripBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.trip(null);
        assertThat(auditInfo.getTrip()).isNull();
        assertThat(tripBack.getAuditInfo()).isNull();
    }

    @Test
    void invoiceTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        auditInfo.setInvoice(invoiceBack);
        assertThat(auditInfo.getInvoice()).isEqualTo(invoiceBack);
        assertThat(invoiceBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.invoice(null);
        assertThat(auditInfo.getInvoice()).isNull();
        assertThat(invoiceBack.getAuditInfo()).isNull();
    }

    @Test
    void paymentTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Payment paymentBack = getPaymentRandomSampleGenerator();

        auditInfo.setPayment(paymentBack);
        assertThat(auditInfo.getPayment()).isEqualTo(paymentBack);
        assertThat(paymentBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.payment(null);
        assertThat(auditInfo.getPayment()).isNull();
        assertThat(paymentBack.getAuditInfo()).isNull();
    }

    @Test
    void invoiceItemTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        InvoiceItem invoiceItemBack = getInvoiceItemRandomSampleGenerator();

        auditInfo.setInvoiceItem(invoiceItemBack);
        assertThat(auditInfo.getInvoiceItem()).isEqualTo(invoiceItemBack);
        assertThat(invoiceItemBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.invoiceItem(null);
        assertThat(auditInfo.getInvoiceItem()).isNull();
        assertThat(invoiceItemBack.getAuditInfo()).isNull();
    }

    @Test
    void productItemTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        ProductItem productItemBack = getProductItemRandomSampleGenerator();

        auditInfo.setProductItem(productItemBack);
        assertThat(auditInfo.getProductItem()).isEqualTo(productItemBack);
        assertThat(productItemBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.productItem(null);
        assertThat(auditInfo.getProductItem()).isNull();
        assertThat(productItemBack.getAuditInfo()).isNull();
    }

    @Test
    void accountingProfileTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        AccountingProfile accountingProfileBack = getAccountingProfileRandomSampleGenerator();

        auditInfo.setAccountingProfile(accountingProfileBack);
        assertThat(auditInfo.getAccountingProfile()).isEqualTo(accountingProfileBack);
        assertThat(accountingProfileBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.accountingProfile(null);
        assertThat(auditInfo.getAccountingProfile()).isNull();
        assertThat(accountingProfileBack.getAuditInfo()).isNull();
    }

    @Test
    void transactionTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Transaction transactionBack = getTransactionRandomSampleGenerator();

        auditInfo.setTransaction(transactionBack);
        assertThat(auditInfo.getTransaction()).isEqualTo(transactionBack);
        assertThat(transactionBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.transaction(null);
        assertThat(auditInfo.getTransaction()).isNull();
        assertThat(transactionBack.getAuditInfo()).isNull();
    }

    @Test
    void tripStopTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        TripStop tripStopBack = getTripStopRandomSampleGenerator();

        auditInfo.setTripStop(tripStopBack);
        assertThat(auditInfo.getTripStop()).isEqualTo(tripStopBack);
        assertThat(tripStopBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.tripStop(null);
        assertThat(auditInfo.getTripStop()).isNull();
        assertThat(tripStopBack.getAuditInfo()).isNull();
    }

    @Test
    void equipmentTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        auditInfo.setEquipment(equipmentBack);
        assertThat(auditInfo.getEquipment()).isEqualTo(equipmentBack);
        assertThat(equipmentBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.equipment(null);
        assertThat(auditInfo.getEquipment()).isNull();
        assertThat(equipmentBack.getAuditInfo()).isNull();
    }

    @Test
    void insuranceTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Insurance insuranceBack = getInsuranceRandomSampleGenerator();

        auditInfo.setInsurance(insuranceBack);
        assertThat(auditInfo.getInsurance()).isEqualTo(insuranceBack);
        assertThat(insuranceBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.insurance(null);
        assertThat(auditInfo.getInsurance()).isNull();
        assertThat(insuranceBack.getAuditInfo()).isNull();
    }

    @Test
    void contactListTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        ContactList contactListBack = getContactListRandomSampleGenerator();

        auditInfo.setContactList(contactListBack);
        assertThat(auditInfo.getContactList()).isEqualTo(contactListBack);
        assertThat(contactListBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.contactList(null);
        assertThat(auditInfo.getContactList()).isNull();
        assertThat(contactListBack.getAuditInfo()).isNull();
    }

    @Test
    void contactTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Contact contactBack = getContactRandomSampleGenerator();

        auditInfo.setContact(contactBack);
        assertThat(auditInfo.getContact()).isEqualTo(contactBack);
        assertThat(contactBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.contact(null);
        assertThat(auditInfo.getContact()).isNull();
        assertThat(contactBack.getAuditInfo()).isNull();
    }

    @Test
    void driverTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Driver driverBack = getDriverRandomSampleGenerator();

        auditInfo.setDriver(driverBack);
        assertThat(auditInfo.getDriver()).isEqualTo(driverBack);
        assertThat(driverBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.driver(null);
        assertThat(auditInfo.getDriver()).isNull();
        assertThat(driverBack.getAuditInfo()).isNull();
    }

    @Test
    void carrierTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Carrier carrierBack = getCarrierRandomSampleGenerator();

        auditInfo.setCarrier(carrierBack);
        assertThat(auditInfo.getCarrier()).isEqualTo(carrierBack);
        assertThat(carrierBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.carrier(null);
        assertThat(auditInfo.getCarrier()).isNull();
        assertThat(carrierBack.getAuditInfo()).isNull();
    }

    @Test
    void locationTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        auditInfo.setLocation(locationBack);
        assertThat(auditInfo.getLocation()).isEqualTo(locationBack);
        assertThat(locationBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.location(null);
        assertThat(auditInfo.getLocation()).isNull();
        assertThat(locationBack.getAuditInfo()).isNull();
    }

    @Test
    void shipperTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Shipper shipperBack = getShipperRandomSampleGenerator();

        auditInfo.setShipper(shipperBack);
        assertThat(auditInfo.getShipper()).isEqualTo(shipperBack);
        assertThat(shipperBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.shipper(null);
        assertThat(auditInfo.getShipper()).isNull();
        assertThat(shipperBack.getAuditInfo()).isNull();
    }

    @Test
    void consigneeTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Consignee consigneeBack = getConsigneeRandomSampleGenerator();

        auditInfo.setConsignee(consigneeBack);
        assertThat(auditInfo.getConsignee()).isEqualTo(consigneeBack);
        assertThat(consigneeBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.consignee(null);
        assertThat(auditInfo.getConsignee()).isNull();
        assertThat(consigneeBack.getAuditInfo()).isNull();
    }

    @Test
    void reportTest() {
        AuditInfo auditInfo = getAuditInfoRandomSampleGenerator();
        Report reportBack = getReportRandomSampleGenerator();

        auditInfo.setReport(reportBack);
        assertThat(auditInfo.getReport()).isEqualTo(reportBack);
        assertThat(reportBack.getAuditInfo()).isEqualTo(auditInfo);

        auditInfo.report(null);
        assertThat(auditInfo.getReport()).isNull();
        assertThat(reportBack.getAuditInfo()).isNull();
    }
}
