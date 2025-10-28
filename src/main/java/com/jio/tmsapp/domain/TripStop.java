package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.TripType;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TripStop.
 */
@Entity
@Table(name = "trip_stop")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TripStop implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "equipment_no")
    private String equipmentNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "trip_type")
    private TripType tripType;

    @Column(name = "pickup_date")
    private LocalDate pickupDate;

    @Column(name = "drop_date")
    private LocalDate dropDate;

    @Column(name = "driver_instruction")
    private String driverInstruction;

    @Column(name = "driver_charge")
    private Double driverCharge;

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

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "dynamicData",
            "auditInfo",
            "commodity",
            "conversation",
            "files",
            "invoices",
            "shippers",
            "consignees",
            "tripStops",
            "discrim",
            "carrier",
            "customer",
            "equipment",
        },
        allowSetters = true
    )
    private Trip trip;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "files", "conversation", "tripStops", "discrim" }, allowSetters = true)
    private Driver driver;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "trippicks", "tripdrops", "discrim", "addressList" }, allowSetters = true)
    private Location pickupLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "trippicks", "tripdrops", "discrim", "addressList" }, allowSetters = true)
    private Location dropLocation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TripStop id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEquipmentNo() {
        return this.equipmentNo;
    }

    public TripStop equipmentNo(String equipmentNo) {
        this.setEquipmentNo(equipmentNo);
        return this;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo;
    }

    public TripType getTripType() {
        return this.tripType;
    }

    public TripStop tripType(TripType tripType) {
        this.setTripType(tripType);
        return this;
    }

    public void setTripType(TripType tripType) {
        this.tripType = tripType;
    }

    public LocalDate getPickupDate() {
        return this.pickupDate;
    }

    public TripStop pickupDate(LocalDate pickupDate) {
        this.setPickupDate(pickupDate);
        return this;
    }

    public void setPickupDate(LocalDate pickupDate) {
        this.pickupDate = pickupDate;
    }

    public LocalDate getDropDate() {
        return this.dropDate;
    }

    public TripStop dropDate(LocalDate dropDate) {
        this.setDropDate(dropDate);
        return this;
    }

    public void setDropDate(LocalDate dropDate) {
        this.dropDate = dropDate;
    }

    public String getDriverInstruction() {
        return this.driverInstruction;
    }

    public TripStop driverInstruction(String driverInstruction) {
        this.setDriverInstruction(driverInstruction);
        return this;
    }

    public void setDriverInstruction(String driverInstruction) {
        this.driverInstruction = driverInstruction;
    }

    public Double getDriverCharge() {
        return this.driverCharge;
    }

    public TripStop driverCharge(Double driverCharge) {
        this.setDriverCharge(driverCharge);
        return this;
    }

    public void setDriverCharge(Double driverCharge) {
        this.driverCharge = driverCharge;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public TripStop dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public TripStop auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public TripStop discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Trip getTrip() {
        return this.trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public TripStop trip(Trip trip) {
        this.setTrip(trip);
        return this;
    }

    public Driver getDriver() {
        return this.driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public TripStop driver(Driver driver) {
        this.setDriver(driver);
        return this;
    }

    public Location getPickupLocation() {
        return this.pickupLocation;
    }

    public void setPickupLocation(Location location) {
        this.pickupLocation = location;
    }

    public TripStop pickupLocation(Location location) {
        this.setPickupLocation(location);
        return this;
    }

    public Location getDropLocation() {
        return this.dropLocation;
    }

    public void setDropLocation(Location location) {
        this.dropLocation = location;
    }

    public TripStop dropLocation(Location location) {
        this.setDropLocation(location);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TripStop)) {
            return false;
        }
        return getId() != null && getId().equals(((TripStop) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TripStop{" +
            "id=" + getId() +
            ", equipmentNo='" + getEquipmentNo() + "'" +
            ", tripType='" + getTripType() + "'" +
            ", pickupDate='" + getPickupDate() + "'" +
            ", dropDate='" + getDropDate() + "'" +
            ", driverInstruction='" + getDriverInstruction() + "'" +
            ", driverCharge=" + getDriverCharge() +
            "}";
    }
}
