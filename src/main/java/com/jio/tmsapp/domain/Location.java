package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.CountryEnum;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Location.
 */
@Entity
@Table(name = "location")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Location implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "company")
    private String company;

    @Column(name = "address")
    private String address;

    @Column(name = "street_address")
    private String streetAddress;

    @Column(name = "city")
    private String city;

    @Column(name = "state_province")
    private String stateProvince;

    @Enumerated(EnumType.STRING)
    @Column(name = "country")
    private CountryEnum country;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "latitude")
    private Integer latitude;

    @Column(name = "longitude")
    private Integer longitude;

    @Column(name = "address_type")
    private String addressType;

    @Column(name = "valid_for")
    private String validFor;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "pickupLocation")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "discrim", "trip", "driver", "pickupLocation", "dropLocation" },
        allowSetters = true
    )
    private Set<TripStop> trippicks = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "dropLocation")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "discrim", "trip", "driver", "pickupLocation", "dropLocation" },
        allowSetters = true
    )
    private Set<TripStop> tripdrops = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "addresses", "customer", "carrier" }, allowSetters = true)
    private AddressList addressList;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Location id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompany() {
        return this.company;
    }

    public Location company(String company) {
        this.setCompany(company);
        return this;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getAddress() {
        return this.address;
    }

    public Location address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStreetAddress() {
        return this.streetAddress;
    }

    public Location streetAddress(String streetAddress) {
        this.setStreetAddress(streetAddress);
        return this;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCity() {
        return this.city;
    }

    public Location city(String city) {
        this.setCity(city);
        return this;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStateProvince() {
        return this.stateProvince;
    }

    public Location stateProvince(String stateProvince) {
        this.setStateProvince(stateProvince);
        return this;
    }

    public void setStateProvince(String stateProvince) {
        this.stateProvince = stateProvince;
    }

    public CountryEnum getCountry() {
        return this.country;
    }

    public Location country(CountryEnum country) {
        this.setCountry(country);
        return this;
    }

    public void setCountry(CountryEnum country) {
        this.country = country;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public Location postalCode(String postalCode) {
        this.setPostalCode(postalCode);
        return this;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Location latitude(Integer latitude) {
        this.setLatitude(latitude);
        return this;
    }

    public void setLatitude(Integer latitude) {
        this.latitude = latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public Location longitude(Integer longitude) {
        this.setLongitude(longitude);
        return this;
    }

    public void setLongitude(Integer longitude) {
        this.longitude = longitude;
    }

    public String getAddressType() {
        return this.addressType;
    }

    public Location addressType(String addressType) {
        this.setAddressType(addressType);
        return this;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    public String getValidFor() {
        return this.validFor;
    }

    public Location validFor(String validFor) {
        this.setValidFor(validFor);
        return this;
    }

    public void setValidFor(String validFor) {
        this.validFor = validFor;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Location dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Location auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Set<TripStop> getTrippicks() {
        return this.trippicks;
    }

    public void setTrippicks(Set<TripStop> tripStops) {
        if (this.trippicks != null) {
            this.trippicks.forEach(i -> i.setPickupLocation(null));
        }
        if (tripStops != null) {
            tripStops.forEach(i -> i.setPickupLocation(this));
        }
        this.trippicks = tripStops;
    }

    public Location trippicks(Set<TripStop> tripStops) {
        this.setTrippicks(tripStops);
        return this;
    }

    public Location addTrippick(TripStop tripStop) {
        this.trippicks.add(tripStop);
        tripStop.setPickupLocation(this);
        return this;
    }

    public Location removeTrippick(TripStop tripStop) {
        this.trippicks.remove(tripStop);
        tripStop.setPickupLocation(null);
        return this;
    }

    public Set<TripStop> getTripdrops() {
        return this.tripdrops;
    }

    public void setTripdrops(Set<TripStop> tripStops) {
        if (this.tripdrops != null) {
            this.tripdrops.forEach(i -> i.setDropLocation(null));
        }
        if (tripStops != null) {
            tripStops.forEach(i -> i.setDropLocation(this));
        }
        this.tripdrops = tripStops;
    }

    public Location tripdrops(Set<TripStop> tripStops) {
        this.setTripdrops(tripStops);
        return this;
    }

    public Location addTripdrop(TripStop tripStop) {
        this.tripdrops.add(tripStop);
        tripStop.setDropLocation(this);
        return this;
    }

    public Location removeTripdrop(TripStop tripStop) {
        this.tripdrops.remove(tripStop);
        tripStop.setDropLocation(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Location discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public AddressList getAddressList() {
        return this.addressList;
    }

    public void setAddressList(AddressList addressList) {
        this.addressList = addressList;
    }

    public Location addressList(AddressList addressList) {
        this.setAddressList(addressList);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Location)) {
            return false;
        }
        return getId() != null && getId().equals(((Location) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Location{" +
            "id=" + getId() +
            ", company='" + getCompany() + "'" +
            ", address='" + getAddress() + "'" +
            ", streetAddress='" + getStreetAddress() + "'" +
            ", city='" + getCity() + "'" +
            ", stateProvince='" + getStateProvince() + "'" +
            ", country='" + getCountry() + "'" +
            ", postalCode='" + getPostalCode() + "'" +
            ", latitude=" + getLatitude() +
            ", longitude=" + getLongitude() +
            ", addressType='" + getAddressType() + "'" +
            ", validFor='" + getValidFor() + "'" +
            "}";
    }
}
