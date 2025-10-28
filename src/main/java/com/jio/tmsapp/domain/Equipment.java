package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.EquipmentEnum;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Equipment.
 */
@Entity
@Table(name = "equipment")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Equipment implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "enumber")
    private String enumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private EquipmentEnum type;

    @Column(name = "ownershiptype")
    private String ownershiptype;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ToggleStatus status;

    @Column(name = "vin")
    private String vin;

    @Column(name = "make")
    private String make;

    @Column(name = "model")
    private String model;

    @Column(name = "description")
    private String description;

    @Column(name = "year")
    private String year;

    @Column(name = "year_purchased")
    private String yearPurchased;

    @Column(name = "license_plate_number")
    private String licensePlateNumber;

    @Column(name = "license_plate_exp")
    private LocalDate licensePlateExp;

    @Column(name = "inspection_sticker_exp")
    private LocalDate inspectionStickerExp;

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

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "equipment", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private Insurance insurance;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "equipment")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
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
    private Set<Trip> trips = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Equipment id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEnumber() {
        return this.enumber;
    }

    public Equipment enumber(String enumber) {
        this.setEnumber(enumber);
        return this;
    }

    public void setEnumber(String enumber) {
        this.enumber = enumber;
    }

    public EquipmentEnum getType() {
        return this.type;
    }

    public Equipment type(EquipmentEnum type) {
        this.setType(type);
        return this;
    }

    public void setType(EquipmentEnum type) {
        this.type = type;
    }

    public String getOwnershiptype() {
        return this.ownershiptype;
    }

    public Equipment ownershiptype(String ownershiptype) {
        this.setOwnershiptype(ownershiptype);
        return this;
    }

    public void setOwnershiptype(String ownershiptype) {
        this.ownershiptype = ownershiptype;
    }

    public ToggleStatus getStatus() {
        return this.status;
    }

    public Equipment status(ToggleStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ToggleStatus status) {
        this.status = status;
    }

    public String getVin() {
        return this.vin;
    }

    public Equipment vin(String vin) {
        this.setVin(vin);
        return this;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getMake() {
        return this.make;
    }

    public Equipment make(String make) {
        this.setMake(make);
        return this;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return this.model;
    }

    public Equipment model(String model) {
        this.setModel(model);
        return this;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getDescription() {
        return this.description;
    }

    public Equipment description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getYear() {
        return this.year;
    }

    public Equipment year(String year) {
        this.setYear(year);
        return this;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getYearPurchased() {
        return this.yearPurchased;
    }

    public Equipment yearPurchased(String yearPurchased) {
        this.setYearPurchased(yearPurchased);
        return this;
    }

    public void setYearPurchased(String yearPurchased) {
        this.yearPurchased = yearPurchased;
    }

    public String getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    public Equipment licensePlateNumber(String licensePlateNumber) {
        this.setLicensePlateNumber(licensePlateNumber);
        return this;
    }

    public void setLicensePlateNumber(String licensePlateNumber) {
        this.licensePlateNumber = licensePlateNumber;
    }

    public LocalDate getLicensePlateExp() {
        return this.licensePlateExp;
    }

    public Equipment licensePlateExp(LocalDate licensePlateExp) {
        this.setLicensePlateExp(licensePlateExp);
        return this;
    }

    public void setLicensePlateExp(LocalDate licensePlateExp) {
        this.licensePlateExp = licensePlateExp;
    }

    public LocalDate getInspectionStickerExp() {
        return this.inspectionStickerExp;
    }

    public Equipment inspectionStickerExp(LocalDate inspectionStickerExp) {
        this.setInspectionStickerExp(inspectionStickerExp);
        return this;
    }

    public void setInspectionStickerExp(LocalDate inspectionStickerExp) {
        this.inspectionStickerExp = inspectionStickerExp;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Equipment dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Equipment auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Insurance getInsurance() {
        return this.insurance;
    }

    public void setInsurance(Insurance insurance) {
        this.insurance = insurance;
    }

    public Equipment insurance(Insurance insurance) {
        this.setInsurance(insurance);
        return this;
    }

    public Set<Trip> getTrips() {
        return this.trips;
    }

    public void setTrips(Set<Trip> trips) {
        if (this.trips != null) {
            this.trips.forEach(i -> i.setEquipment(null));
        }
        if (trips != null) {
            trips.forEach(i -> i.setEquipment(this));
        }
        this.trips = trips;
    }

    public Equipment trips(Set<Trip> trips) {
        this.setTrips(trips);
        return this;
    }

    public Equipment addTrip(Trip trip) {
        this.trips.add(trip);
        trip.setEquipment(this);
        return this;
    }

    public Equipment removeTrip(Trip trip) {
        this.trips.remove(trip);
        trip.setEquipment(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Equipment discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Equipment)) {
            return false;
        }
        return getId() != null && getId().equals(((Equipment) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Equipment{" +
            "id=" + getId() +
            ", enumber='" + getEnumber() + "'" +
            ", type='" + getType() + "'" +
            ", ownershiptype='" + getOwnershiptype() + "'" +
            ", status='" + getStatus() + "'" +
            ", vin='" + getVin() + "'" +
            ", make='" + getMake() + "'" +
            ", model='" + getModel() + "'" +
            ", description='" + getDescription() + "'" +
            ", year='" + getYear() + "'" +
            ", yearPurchased='" + getYearPurchased() + "'" +
            ", licensePlateNumber='" + getLicensePlateNumber() + "'" +
            ", licensePlateExp='" + getLicensePlateExp() + "'" +
            ", inspectionStickerExp='" + getInspectionStickerExp() + "'" +
            "}";
    }
}
