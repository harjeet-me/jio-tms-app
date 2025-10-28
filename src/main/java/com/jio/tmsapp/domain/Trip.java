package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.COVEREDBY;
import com.jio.tmsapp.domain.enumeration.LoadType;
import com.jio.tmsapp.domain.enumeration.SizeEnum;
import com.jio.tmsapp.domain.enumeration.StatusEnum;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Trip.
 */
@Entity
@Table(name = "trip")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Trip implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "custom_trip_number")
    private String customTripNumber;

    @Column(name = "description")
    private String description;

    @Column(name = "shipment_number")
    private String shipmentNumber;

    @Column(name = "order_number")
    private String orderNumber;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "load_value")
    private Double loadValue;

    @Column(name = "bol")
    private String bol;

    @Column(name = "current_location")
    private String currentLocation;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusEnum status;

    @Column(name = "detention")
    private Long detention;

    @Column(name = "chasis_in_time")
    private Instant chasisInTime;

    @Column(name = "hazmat")
    private Boolean hazmat;

    @Column(name = "refrigerated")
    private Boolean refrigerated;

    @Column(name = "liftgate")
    private Boolean liftgate;

    @Column(name = "recieved_by")
    private String recievedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "covered_by")
    private COVEREDBY coveredBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "load_type")
    private LoadType loadType;

    @Enumerated(EnumType.STRING)
    @Column(name = "container_size")
    private SizeEnum containerSize;

    @Column(name = "no_of_container")
    private Integer noOfContainer;

    @Column(name = "comments")
    private String comments;

    @Column(name = "auto_generate_invoice")
    private Boolean autoGenerateInvoice;

    @JsonIgnoreProperties(
        value = {
            "auditInfo",
            "dynamicObjects",
            "discrim",
            "fileEnvelope",
            "fileSystem",
            "email",
            "conversation",
            "companyProfile",
            "customer",
            "trip",
            "invoice",
            "payment",
            "invoiceItem",
            "productItem",
            "accountingProfile",
            "transaction",
            "tripStop",
            "equipment",
            "insurance",
            "contactList",
            "contact",
            "driver",
            "carrier",
            "location",
            "shipper",
            "consignee",
            "report",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private DynamicData dynamicData;

    @JsonIgnoreProperties(
        value = {
            "fileEnvelope",
            "fileSystem",
            "email",
            "conversation",
            "message",
            "dynamicData",
            "companyProfile",
            "customer",
            "trip",
            "invoice",
            "payment",
            "invoiceItem",
            "productItem",
            "accountingProfile",
            "transaction",
            "tripStop",
            "equipment",
            "insurance",
            "contactList",
            "contact",
            "driver",
            "carrier",
            "location",
            "shipper",
            "consignee",
            "report",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private AuditInfo auditInfo;

    @JsonIgnoreProperties(value = { "trip" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private Commodity commodity;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "message", "emails", "discrim", "customer", "trip", "invoice", "driver" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private Conversation conversation;

    @JsonIgnoreProperties(
        value = {
            "dynamicData",
            "auditInfo",
            "fileSystems",
            "fileEnvelopes",
            "discrim",
            "owner",
            "email",
            "customer",
            "trip",
            "invoice",
            "driver",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private FileEnvelope files;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "trip")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "dynamicData",
            "auditInfo",
            "conversation",
            "files",
            "invoiceItems",
            "invoiceHistories",
            "discrim",
            "trip",
            "customer",
            "invoiceReports",
        },
        allowSetters = true
    )
    private Set<Invoice> invoices = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "trip")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "trip" }, allowSetters = true)
    private Set<Shipper> shippers = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "trip")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "trip" }, allowSetters = true)
    private Set<Consignee> consignees = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "trip")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "discrim", "trip", "driver", "pickupLocation", "dropLocation" },
        allowSetters = true
    )
    private Set<TripStop> tripStops = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "addressList", "contactList", "operInsurance", "loadOrders", "discrim" },
        allowSetters = true
    )
    private Carrier carrier;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "dynamicData",
            "auditInfo",
            "addressList",
            "contactList",
            "conversation",
            "files",
            "loadOrders",
            "invoices",
            "payments",
            "discrim",
            "charges",
        },
        allowSetters = true
    )
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "insurance", "trips", "discrim" }, allowSetters = true)
    private Equipment equipment;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Trip id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomTripNumber() {
        return this.customTripNumber;
    }

    public Trip customTripNumber(String customTripNumber) {
        this.setCustomTripNumber(customTripNumber);
        return this;
    }

    public void setCustomTripNumber(String customTripNumber) {
        this.customTripNumber = customTripNumber;
    }

    public String getDescription() {
        return this.description;
    }

    public Trip description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getShipmentNumber() {
        return this.shipmentNumber;
    }

    public Trip shipmentNumber(String shipmentNumber) {
        this.setShipmentNumber(shipmentNumber);
        return this;
    }

    public void setShipmentNumber(String shipmentNumber) {
        this.shipmentNumber = shipmentNumber;
    }

    public String getOrderNumber() {
        return this.orderNumber;
    }

    public Trip orderNumber(String orderNumber) {
        this.setOrderNumber(orderNumber);
        return this;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Double getWeight() {
        return this.weight;
    }

    public Trip weight(Double weight) {
        this.setWeight(weight);
        return this;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getLoadValue() {
        return this.loadValue;
    }

    public Trip loadValue(Double loadValue) {
        this.setLoadValue(loadValue);
        return this;
    }

    public void setLoadValue(Double loadValue) {
        this.loadValue = loadValue;
    }

    public String getBol() {
        return this.bol;
    }

    public Trip bol(String bol) {
        this.setBol(bol);
        return this;
    }

    public void setBol(String bol) {
        this.bol = bol;
    }

    public String getCurrentLocation() {
        return this.currentLocation;
    }

    public Trip currentLocation(String currentLocation) {
        this.setCurrentLocation(currentLocation);
        return this;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public StatusEnum getStatus() {
        return this.status;
    }

    public Trip status(StatusEnum status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public Long getDetention() {
        return this.detention;
    }

    public Trip detention(Long detention) {
        this.setDetention(detention);
        return this;
    }

    public void setDetention(Long detention) {
        this.detention = detention;
    }

    public Instant getChasisInTime() {
        return this.chasisInTime;
    }

    public Trip chasisInTime(Instant chasisInTime) {
        this.setChasisInTime(chasisInTime);
        return this;
    }

    public void setChasisInTime(Instant chasisInTime) {
        this.chasisInTime = chasisInTime;
    }

    public Boolean getHazmat() {
        return this.hazmat;
    }

    public Trip hazmat(Boolean hazmat) {
        this.setHazmat(hazmat);
        return this;
    }

    public void setHazmat(Boolean hazmat) {
        this.hazmat = hazmat;
    }

    public Boolean getRefrigerated() {
        return this.refrigerated;
    }

    public Trip refrigerated(Boolean refrigerated) {
        this.setRefrigerated(refrigerated);
        return this;
    }

    public void setRefrigerated(Boolean refrigerated) {
        this.refrigerated = refrigerated;
    }

    public Boolean getLiftgate() {
        return this.liftgate;
    }

    public Trip liftgate(Boolean liftgate) {
        this.setLiftgate(liftgate);
        return this;
    }

    public void setLiftgate(Boolean liftgate) {
        this.liftgate = liftgate;
    }

    public String getRecievedBy() {
        return this.recievedBy;
    }

    public Trip recievedBy(String recievedBy) {
        this.setRecievedBy(recievedBy);
        return this;
    }

    public void setRecievedBy(String recievedBy) {
        this.recievedBy = recievedBy;
    }

    public COVEREDBY getCoveredBy() {
        return this.coveredBy;
    }

    public Trip coveredBy(COVEREDBY coveredBy) {
        this.setCoveredBy(coveredBy);
        return this;
    }

    public void setCoveredBy(COVEREDBY coveredBy) {
        this.coveredBy = coveredBy;
    }

    public LoadType getLoadType() {
        return this.loadType;
    }

    public Trip loadType(LoadType loadType) {
        this.setLoadType(loadType);
        return this;
    }

    public void setLoadType(LoadType loadType) {
        this.loadType = loadType;
    }

    public SizeEnum getContainerSize() {
        return this.containerSize;
    }

    public Trip containerSize(SizeEnum containerSize) {
        this.setContainerSize(containerSize);
        return this;
    }

    public void setContainerSize(SizeEnum containerSize) {
        this.containerSize = containerSize;
    }

    public Integer getNoOfContainer() {
        return this.noOfContainer;
    }

    public Trip noOfContainer(Integer noOfContainer) {
        this.setNoOfContainer(noOfContainer);
        return this;
    }

    public void setNoOfContainer(Integer noOfContainer) {
        this.noOfContainer = noOfContainer;
    }

    public String getComments() {
        return this.comments;
    }

    public Trip comments(String comments) {
        this.setComments(comments);
        return this;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Boolean getAutoGenerateInvoice() {
        return this.autoGenerateInvoice;
    }

    public Trip autoGenerateInvoice(Boolean autoGenerateInvoice) {
        this.setAutoGenerateInvoice(autoGenerateInvoice);
        return this;
    }

    public void setAutoGenerateInvoice(Boolean autoGenerateInvoice) {
        this.autoGenerateInvoice = autoGenerateInvoice;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Trip dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Trip auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Commodity getCommodity() {
        return this.commodity;
    }

    public void setCommodity(Commodity commodity) {
        this.commodity = commodity;
    }

    public Trip commodity(Commodity commodity) {
        this.setCommodity(commodity);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public Trip conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    public FileEnvelope getFiles() {
        return this.files;
    }

    public void setFiles(FileEnvelope fileEnvelope) {
        this.files = fileEnvelope;
    }

    public Trip files(FileEnvelope fileEnvelope) {
        this.setFiles(fileEnvelope);
        return this;
    }

    public Set<Invoice> getInvoices() {
        return this.invoices;
    }

    public void setInvoices(Set<Invoice> invoices) {
        if (this.invoices != null) {
            this.invoices.forEach(i -> i.setTrip(null));
        }
        if (invoices != null) {
            invoices.forEach(i -> i.setTrip(this));
        }
        this.invoices = invoices;
    }

    public Trip invoices(Set<Invoice> invoices) {
        this.setInvoices(invoices);
        return this;
    }

    public Trip addInvoice(Invoice invoice) {
        this.invoices.add(invoice);
        invoice.setTrip(this);
        return this;
    }

    public Trip removeInvoice(Invoice invoice) {
        this.invoices.remove(invoice);
        invoice.setTrip(null);
        return this;
    }

    public Set<Shipper> getShippers() {
        return this.shippers;
    }

    public void setShippers(Set<Shipper> shippers) {
        if (this.shippers != null) {
            this.shippers.forEach(i -> i.setTrip(null));
        }
        if (shippers != null) {
            shippers.forEach(i -> i.setTrip(this));
        }
        this.shippers = shippers;
    }

    public Trip shippers(Set<Shipper> shippers) {
        this.setShippers(shippers);
        return this;
    }

    public Trip addShipper(Shipper shipper) {
        this.shippers.add(shipper);
        shipper.setTrip(this);
        return this;
    }

    public Trip removeShipper(Shipper shipper) {
        this.shippers.remove(shipper);
        shipper.setTrip(null);
        return this;
    }

    public Set<Consignee> getConsignees() {
        return this.consignees;
    }

    public void setConsignees(Set<Consignee> consignees) {
        if (this.consignees != null) {
            this.consignees.forEach(i -> i.setTrip(null));
        }
        if (consignees != null) {
            consignees.forEach(i -> i.setTrip(this));
        }
        this.consignees = consignees;
    }

    public Trip consignees(Set<Consignee> consignees) {
        this.setConsignees(consignees);
        return this;
    }

    public Trip addConsignee(Consignee consignee) {
        this.consignees.add(consignee);
        consignee.setTrip(this);
        return this;
    }

    public Trip removeConsignee(Consignee consignee) {
        this.consignees.remove(consignee);
        consignee.setTrip(null);
        return this;
    }

    public Set<TripStop> getTripStops() {
        return this.tripStops;
    }

    public void setTripStops(Set<TripStop> tripStops) {
        if (this.tripStops != null) {
            this.tripStops.forEach(i -> i.setTrip(null));
        }
        if (tripStops != null) {
            tripStops.forEach(i -> i.setTrip(this));
        }
        this.tripStops = tripStops;
    }

    public Trip tripStops(Set<TripStop> tripStops) {
        this.setTripStops(tripStops);
        return this;
    }

    public Trip addTripStop(TripStop tripStop) {
        this.tripStops.add(tripStop);
        tripStop.setTrip(this);
        return this;
    }

    public Trip removeTripStop(TripStop tripStop) {
        this.tripStops.remove(tripStop);
        tripStop.setTrip(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Trip discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Carrier getCarrier() {
        return this.carrier;
    }

    public void setCarrier(Carrier carrier) {
        this.carrier = carrier;
    }

    public Trip carrier(Carrier carrier) {
        this.setCarrier(carrier);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Trip customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public Trip equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Trip)) {
            return false;
        }
        return getId() != null && getId().equals(((Trip) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Trip{" +
            "id=" + getId() +
            ", customTripNumber='" + getCustomTripNumber() + "'" +
            ", description='" + getDescription() + "'" +
            ", shipmentNumber='" + getShipmentNumber() + "'" +
            ", orderNumber='" + getOrderNumber() + "'" +
            ", weight=" + getWeight() +
            ", loadValue=" + getLoadValue() +
            ", bol='" + getBol() + "'" +
            ", currentLocation='" + getCurrentLocation() + "'" +
            ", status='" + getStatus() + "'" +
            ", detention=" + getDetention() +
            ", chasisInTime='" + getChasisInTime() + "'" +
            ", hazmat='" + getHazmat() + "'" +
            ", refrigerated='" + getRefrigerated() + "'" +
            ", liftgate='" + getLiftgate() + "'" +
            ", recievedBy='" + getRecievedBy() + "'" +
            ", coveredBy='" + getCoveredBy() + "'" +
            ", loadType='" + getLoadType() + "'" +
            ", containerSize='" + getContainerSize() + "'" +
            ", noOfContainer=" + getNoOfContainer() +
            ", comments='" + getComments() + "'" +
            ", autoGenerateInvoice='" + getAutoGenerateInvoice() + "'" +
            "}";
    }
}
