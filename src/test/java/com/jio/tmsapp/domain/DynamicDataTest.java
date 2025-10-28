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
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DriverTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.DynamicObjectTestSamples.*;
import static com.jio.tmsapp.domain.EmailTestSamples.*;
import static com.jio.tmsapp.domain.EquipmentTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.FileSystemTestSamples.*;
import static com.jio.tmsapp.domain.InsuranceTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceItemTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.LocationTestSamples.*;
import static com.jio.tmsapp.domain.PaymentTestSamples.*;
import static com.jio.tmsapp.domain.ProductItemTestSamples.*;
import static com.jio.tmsapp.domain.ReportTestSamples.*;
import static com.jio.tmsapp.domain.ShipperTestSamples.*;
import static com.jio.tmsapp.domain.TransactionTestSamples.*;
import static com.jio.tmsapp.domain.TripStopTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DynamicDataTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DynamicData.class);
        DynamicData dynamicData1 = getDynamicDataSample1();
        DynamicData dynamicData2 = new DynamicData();
        assertThat(dynamicData1).isNotEqualTo(dynamicData2);

        dynamicData2.setId(dynamicData1.getId());
        assertThat(dynamicData1).isEqualTo(dynamicData2);

        dynamicData2 = getDynamicDataSample2();
        assertThat(dynamicData1).isNotEqualTo(dynamicData2);
    }

    @Test
    void auditInfoTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        dynamicData.setAuditInfo(auditInfoBack);
        assertThat(dynamicData.getAuditInfo()).isEqualTo(auditInfoBack);

        dynamicData.auditInfo(null);
        assertThat(dynamicData.getAuditInfo()).isNull();
    }

    @Test
    void dynamicObjectTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        DynamicObject dynamicObjectBack = getDynamicObjectRandomSampleGenerator();

        dynamicData.addDynamicObject(dynamicObjectBack);
        assertThat(dynamicData.getDynamicObjects()).containsOnly(dynamicObjectBack);
        assertThat(dynamicObjectBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.removeDynamicObject(dynamicObjectBack);
        assertThat(dynamicData.getDynamicObjects()).doesNotContain(dynamicObjectBack);
        assertThat(dynamicObjectBack.getDynamicData()).isNull();

        dynamicData.dynamicObjects(new HashSet<>(Set.of(dynamicObjectBack)));
        assertThat(dynamicData.getDynamicObjects()).containsOnly(dynamicObjectBack);
        assertThat(dynamicObjectBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.setDynamicObjects(new HashSet<>());
        assertThat(dynamicData.getDynamicObjects()).doesNotContain(dynamicObjectBack);
        assertThat(dynamicObjectBack.getDynamicData()).isNull();
    }

    @Test
    void discrimTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        dynamicData.setDiscrim(discrimBack);
        assertThat(dynamicData.getDiscrim()).isEqualTo(discrimBack);

        dynamicData.discrim(null);
        assertThat(dynamicData.getDiscrim()).isNull();
    }

    @Test
    void fileEnvelopeTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        dynamicData.setFileEnvelope(fileEnvelopeBack);
        assertThat(dynamicData.getFileEnvelope()).isEqualTo(fileEnvelopeBack);
        assertThat(fileEnvelopeBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.fileEnvelope(null);
        assertThat(dynamicData.getFileEnvelope()).isNull();
        assertThat(fileEnvelopeBack.getDynamicData()).isNull();
    }

    @Test
    void fileSystemTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        FileSystem fileSystemBack = getFileSystemRandomSampleGenerator();

        dynamicData.setFileSystem(fileSystemBack);
        assertThat(dynamicData.getFileSystem()).isEqualTo(fileSystemBack);
        assertThat(fileSystemBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.fileSystem(null);
        assertThat(dynamicData.getFileSystem()).isNull();
        assertThat(fileSystemBack.getDynamicData()).isNull();
    }

    @Test
    void emailTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Email emailBack = getEmailRandomSampleGenerator();

        dynamicData.setEmail(emailBack);
        assertThat(dynamicData.getEmail()).isEqualTo(emailBack);
        assertThat(emailBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.email(null);
        assertThat(dynamicData.getEmail()).isNull();
        assertThat(emailBack.getDynamicData()).isNull();
    }

    @Test
    void conversationTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        dynamicData.setConversation(conversationBack);
        assertThat(dynamicData.getConversation()).isEqualTo(conversationBack);
        assertThat(conversationBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.conversation(null);
        assertThat(dynamicData.getConversation()).isNull();
        assertThat(conversationBack.getDynamicData()).isNull();
    }

    @Test
    void companyProfileTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        CompanyProfile companyProfileBack = getCompanyProfileRandomSampleGenerator();

        dynamicData.setCompanyProfile(companyProfileBack);
        assertThat(dynamicData.getCompanyProfile()).isEqualTo(companyProfileBack);
        assertThat(companyProfileBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.companyProfile(null);
        assertThat(dynamicData.getCompanyProfile()).isNull();
        assertThat(companyProfileBack.getDynamicData()).isNull();
    }

    @Test
    void customerTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        dynamicData.setCustomer(customerBack);
        assertThat(dynamicData.getCustomer()).isEqualTo(customerBack);
        assertThat(customerBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.customer(null);
        assertThat(dynamicData.getCustomer()).isNull();
        assertThat(customerBack.getDynamicData()).isNull();
    }

    @Test
    void tripTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Trip tripBack = getTripRandomSampleGenerator();

        dynamicData.setTrip(tripBack);
        assertThat(dynamicData.getTrip()).isEqualTo(tripBack);
        assertThat(tripBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.trip(null);
        assertThat(dynamicData.getTrip()).isNull();
        assertThat(tripBack.getDynamicData()).isNull();
    }

    @Test
    void invoiceTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        dynamicData.setInvoice(invoiceBack);
        assertThat(dynamicData.getInvoice()).isEqualTo(invoiceBack);
        assertThat(invoiceBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.invoice(null);
        assertThat(dynamicData.getInvoice()).isNull();
        assertThat(invoiceBack.getDynamicData()).isNull();
    }

    @Test
    void paymentTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Payment paymentBack = getPaymentRandomSampleGenerator();

        dynamicData.setPayment(paymentBack);
        assertThat(dynamicData.getPayment()).isEqualTo(paymentBack);
        assertThat(paymentBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.payment(null);
        assertThat(dynamicData.getPayment()).isNull();
        assertThat(paymentBack.getDynamicData()).isNull();
    }

    @Test
    void invoiceItemTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        InvoiceItem invoiceItemBack = getInvoiceItemRandomSampleGenerator();

        dynamicData.setInvoiceItem(invoiceItemBack);
        assertThat(dynamicData.getInvoiceItem()).isEqualTo(invoiceItemBack);
        assertThat(invoiceItemBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.invoiceItem(null);
        assertThat(dynamicData.getInvoiceItem()).isNull();
        assertThat(invoiceItemBack.getDynamicData()).isNull();
    }

    @Test
    void productItemTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        ProductItem productItemBack = getProductItemRandomSampleGenerator();

        dynamicData.setProductItem(productItemBack);
        assertThat(dynamicData.getProductItem()).isEqualTo(productItemBack);
        assertThat(productItemBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.productItem(null);
        assertThat(dynamicData.getProductItem()).isNull();
        assertThat(productItemBack.getDynamicData()).isNull();
    }

    @Test
    void accountingProfileTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        AccountingProfile accountingProfileBack = getAccountingProfileRandomSampleGenerator();

        dynamicData.setAccountingProfile(accountingProfileBack);
        assertThat(dynamicData.getAccountingProfile()).isEqualTo(accountingProfileBack);
        assertThat(accountingProfileBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.accountingProfile(null);
        assertThat(dynamicData.getAccountingProfile()).isNull();
        assertThat(accountingProfileBack.getDynamicData()).isNull();
    }

    @Test
    void transactionTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Transaction transactionBack = getTransactionRandomSampleGenerator();

        dynamicData.setTransaction(transactionBack);
        assertThat(dynamicData.getTransaction()).isEqualTo(transactionBack);
        assertThat(transactionBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.transaction(null);
        assertThat(dynamicData.getTransaction()).isNull();
        assertThat(transactionBack.getDynamicData()).isNull();
    }

    @Test
    void tripStopTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        TripStop tripStopBack = getTripStopRandomSampleGenerator();

        dynamicData.setTripStop(tripStopBack);
        assertThat(dynamicData.getTripStop()).isEqualTo(tripStopBack);
        assertThat(tripStopBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.tripStop(null);
        assertThat(dynamicData.getTripStop()).isNull();
        assertThat(tripStopBack.getDynamicData()).isNull();
    }

    @Test
    void equipmentTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        dynamicData.setEquipment(equipmentBack);
        assertThat(dynamicData.getEquipment()).isEqualTo(equipmentBack);
        assertThat(equipmentBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.equipment(null);
        assertThat(dynamicData.getEquipment()).isNull();
        assertThat(equipmentBack.getDynamicData()).isNull();
    }

    @Test
    void insuranceTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Insurance insuranceBack = getInsuranceRandomSampleGenerator();

        dynamicData.setInsurance(insuranceBack);
        assertThat(dynamicData.getInsurance()).isEqualTo(insuranceBack);
        assertThat(insuranceBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.insurance(null);
        assertThat(dynamicData.getInsurance()).isNull();
        assertThat(insuranceBack.getDynamicData()).isNull();
    }

    @Test
    void contactListTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        ContactList contactListBack = getContactListRandomSampleGenerator();

        dynamicData.setContactList(contactListBack);
        assertThat(dynamicData.getContactList()).isEqualTo(contactListBack);
        assertThat(contactListBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.contactList(null);
        assertThat(dynamicData.getContactList()).isNull();
        assertThat(contactListBack.getDynamicData()).isNull();
    }

    @Test
    void contactTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Contact contactBack = getContactRandomSampleGenerator();

        dynamicData.setContact(contactBack);
        assertThat(dynamicData.getContact()).isEqualTo(contactBack);
        assertThat(contactBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.contact(null);
        assertThat(dynamicData.getContact()).isNull();
        assertThat(contactBack.getDynamicData()).isNull();
    }

    @Test
    void driverTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Driver driverBack = getDriverRandomSampleGenerator();

        dynamicData.setDriver(driverBack);
        assertThat(dynamicData.getDriver()).isEqualTo(driverBack);
        assertThat(driverBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.driver(null);
        assertThat(dynamicData.getDriver()).isNull();
        assertThat(driverBack.getDynamicData()).isNull();
    }

    @Test
    void carrierTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Carrier carrierBack = getCarrierRandomSampleGenerator();

        dynamicData.setCarrier(carrierBack);
        assertThat(dynamicData.getCarrier()).isEqualTo(carrierBack);
        assertThat(carrierBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.carrier(null);
        assertThat(dynamicData.getCarrier()).isNull();
        assertThat(carrierBack.getDynamicData()).isNull();
    }

    @Test
    void locationTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        dynamicData.setLocation(locationBack);
        assertThat(dynamicData.getLocation()).isEqualTo(locationBack);
        assertThat(locationBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.location(null);
        assertThat(dynamicData.getLocation()).isNull();
        assertThat(locationBack.getDynamicData()).isNull();
    }

    @Test
    void shipperTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Shipper shipperBack = getShipperRandomSampleGenerator();

        dynamicData.setShipper(shipperBack);
        assertThat(dynamicData.getShipper()).isEqualTo(shipperBack);
        assertThat(shipperBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.shipper(null);
        assertThat(dynamicData.getShipper()).isNull();
        assertThat(shipperBack.getDynamicData()).isNull();
    }

    @Test
    void consigneeTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Consignee consigneeBack = getConsigneeRandomSampleGenerator();

        dynamicData.setConsignee(consigneeBack);
        assertThat(dynamicData.getConsignee()).isEqualTo(consigneeBack);
        assertThat(consigneeBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.consignee(null);
        assertThat(dynamicData.getConsignee()).isNull();
        assertThat(consigneeBack.getDynamicData()).isNull();
    }

    @Test
    void reportTest() {
        DynamicData dynamicData = getDynamicDataRandomSampleGenerator();
        Report reportBack = getReportRandomSampleGenerator();

        dynamicData.setReport(reportBack);
        assertThat(dynamicData.getReport()).isEqualTo(reportBack);
        assertThat(reportBack.getDynamicData()).isEqualTo(dynamicData);

        dynamicData.report(null);
        assertThat(dynamicData.getReport()).isNull();
        assertThat(reportBack.getDynamicData()).isNull();
    }
}
