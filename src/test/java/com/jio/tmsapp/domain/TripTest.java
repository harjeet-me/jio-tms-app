package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CarrierTestSamples.*;
import static com.jio.tmsapp.domain.CommodityTestSamples.*;
import static com.jio.tmsapp.domain.ConsigneeTestSamples.*;
import static com.jio.tmsapp.domain.ConversationTestSamples.*;
import static com.jio.tmsapp.domain.CustomerTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.EquipmentTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.InvoiceTestSamples.*;
import static com.jio.tmsapp.domain.ShipperTestSamples.*;
import static com.jio.tmsapp.domain.TripStopTestSamples.*;
import static com.jio.tmsapp.domain.TripTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TripTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Trip.class);
        Trip trip1 = getTripSample1();
        Trip trip2 = new Trip();
        assertThat(trip1).isNotEqualTo(trip2);

        trip2.setId(trip1.getId());
        assertThat(trip1).isEqualTo(trip2);

        trip2 = getTripSample2();
        assertThat(trip1).isNotEqualTo(trip2);
    }

    @Test
    void dynamicDataTest() {
        Trip trip = getTripRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        trip.setDynamicData(dynamicDataBack);
        assertThat(trip.getDynamicData()).isEqualTo(dynamicDataBack);

        trip.dynamicData(null);
        assertThat(trip.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Trip trip = getTripRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        trip.setAuditInfo(auditInfoBack);
        assertThat(trip.getAuditInfo()).isEqualTo(auditInfoBack);

        trip.auditInfo(null);
        assertThat(trip.getAuditInfo()).isNull();
    }

    @Test
    void commodityTest() {
        Trip trip = getTripRandomSampleGenerator();
        Commodity commodityBack = getCommodityRandomSampleGenerator();

        trip.setCommodity(commodityBack);
        assertThat(trip.getCommodity()).isEqualTo(commodityBack);

        trip.commodity(null);
        assertThat(trip.getCommodity()).isNull();
    }

    @Test
    void conversationTest() {
        Trip trip = getTripRandomSampleGenerator();
        Conversation conversationBack = getConversationRandomSampleGenerator();

        trip.setConversation(conversationBack);
        assertThat(trip.getConversation()).isEqualTo(conversationBack);

        trip.conversation(null);
        assertThat(trip.getConversation()).isNull();
    }

    @Test
    void filesTest() {
        Trip trip = getTripRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        trip.setFiles(fileEnvelopeBack);
        assertThat(trip.getFiles()).isEqualTo(fileEnvelopeBack);

        trip.files(null);
        assertThat(trip.getFiles()).isNull();
    }

    @Test
    void invoiceTest() {
        Trip trip = getTripRandomSampleGenerator();
        Invoice invoiceBack = getInvoiceRandomSampleGenerator();

        trip.addInvoice(invoiceBack);
        assertThat(trip.getInvoices()).containsOnly(invoiceBack);
        assertThat(invoiceBack.getTrip()).isEqualTo(trip);

        trip.removeInvoice(invoiceBack);
        assertThat(trip.getInvoices()).doesNotContain(invoiceBack);
        assertThat(invoiceBack.getTrip()).isNull();

        trip.invoices(new HashSet<>(Set.of(invoiceBack)));
        assertThat(trip.getInvoices()).containsOnly(invoiceBack);
        assertThat(invoiceBack.getTrip()).isEqualTo(trip);

        trip.setInvoices(new HashSet<>());
        assertThat(trip.getInvoices()).doesNotContain(invoiceBack);
        assertThat(invoiceBack.getTrip()).isNull();
    }

    @Test
    void shipperTest() {
        Trip trip = getTripRandomSampleGenerator();
        Shipper shipperBack = getShipperRandomSampleGenerator();

        trip.addShipper(shipperBack);
        assertThat(trip.getShippers()).containsOnly(shipperBack);
        assertThat(shipperBack.getTrip()).isEqualTo(trip);

        trip.removeShipper(shipperBack);
        assertThat(trip.getShippers()).doesNotContain(shipperBack);
        assertThat(shipperBack.getTrip()).isNull();

        trip.shippers(new HashSet<>(Set.of(shipperBack)));
        assertThat(trip.getShippers()).containsOnly(shipperBack);
        assertThat(shipperBack.getTrip()).isEqualTo(trip);

        trip.setShippers(new HashSet<>());
        assertThat(trip.getShippers()).doesNotContain(shipperBack);
        assertThat(shipperBack.getTrip()).isNull();
    }

    @Test
    void consigneeTest() {
        Trip trip = getTripRandomSampleGenerator();
        Consignee consigneeBack = getConsigneeRandomSampleGenerator();

        trip.addConsignee(consigneeBack);
        assertThat(trip.getConsignees()).containsOnly(consigneeBack);
        assertThat(consigneeBack.getTrip()).isEqualTo(trip);

        trip.removeConsignee(consigneeBack);
        assertThat(trip.getConsignees()).doesNotContain(consigneeBack);
        assertThat(consigneeBack.getTrip()).isNull();

        trip.consignees(new HashSet<>(Set.of(consigneeBack)));
        assertThat(trip.getConsignees()).containsOnly(consigneeBack);
        assertThat(consigneeBack.getTrip()).isEqualTo(trip);

        trip.setConsignees(new HashSet<>());
        assertThat(trip.getConsignees()).doesNotContain(consigneeBack);
        assertThat(consigneeBack.getTrip()).isNull();
    }

    @Test
    void tripStopTest() {
        Trip trip = getTripRandomSampleGenerator();
        TripStop tripStopBack = getTripStopRandomSampleGenerator();

        trip.addTripStop(tripStopBack);
        assertThat(trip.getTripStops()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getTrip()).isEqualTo(trip);

        trip.removeTripStop(tripStopBack);
        assertThat(trip.getTripStops()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getTrip()).isNull();

        trip.tripStops(new HashSet<>(Set.of(tripStopBack)));
        assertThat(trip.getTripStops()).containsOnly(tripStopBack);
        assertThat(tripStopBack.getTrip()).isEqualTo(trip);

        trip.setTripStops(new HashSet<>());
        assertThat(trip.getTripStops()).doesNotContain(tripStopBack);
        assertThat(tripStopBack.getTrip()).isNull();
    }

    @Test
    void discrimTest() {
        Trip trip = getTripRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        trip.setDiscrim(discrimBack);
        assertThat(trip.getDiscrim()).isEqualTo(discrimBack);

        trip.discrim(null);
        assertThat(trip.getDiscrim()).isNull();
    }

    @Test
    void carrierTest() {
        Trip trip = getTripRandomSampleGenerator();
        Carrier carrierBack = getCarrierRandomSampleGenerator();

        trip.setCarrier(carrierBack);
        assertThat(trip.getCarrier()).isEqualTo(carrierBack);

        trip.carrier(null);
        assertThat(trip.getCarrier()).isNull();
    }

    @Test
    void customerTest() {
        Trip trip = getTripRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        trip.setCustomer(customerBack);
        assertThat(trip.getCustomer()).isEqualTo(customerBack);

        trip.customer(null);
        assertThat(trip.getCustomer()).isNull();
    }

    @Test
    void equipmentTest() {
        Trip trip = getTripRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        trip.setEquipment(equipmentBack);
        assertThat(trip.getEquipment()).isEqualTo(equipmentBack);

        trip.equipment(null);
        assertThat(trip.getEquipment()).isNull();
    }
}
