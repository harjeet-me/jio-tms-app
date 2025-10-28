package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.CURRENCY;
import com.jio.tmsapp.domain.enumeration.CountryEnum;
import com.jio.tmsapp.domain.enumeration.Designation;
import com.jio.tmsapp.domain.enumeration.PreffredContactType;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Carrier.
 */
@Entity
@Table(name = "carrier")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Carrier implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "company")
    private String company;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "contact_designation")
    private Designation contactDesignation;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private Long phoneNumber;

    @Column(name = "phone_number_ext")
    private Long phoneNumberExt;

    @Enumerated(EnumType.STRING)
    @Column(name = "preffred_contact_type")
    private PreffredContactType preffredContactType;

    @Column(name = "website")
    private String website;

    @Column(name = "alternate_contact_person")
    private String alternateContactPerson;

    @Column(name = "alternate_contact_number")
    private Long alternateContactNumber;

    @Column(name = "alternate_phone_number_extention")
    private Long alternatePhoneNumberExtention;

    @Column(name = "alternate_contact_email")
    private String alternateContactEmail;

    @Column(name = "preferred_contact_time")
    private String preferredContactTime;

    @Column(name = "fax")
    private Long fax;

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

    @Column(name = "dot")
    private String dot;

    @Column(name = "mc")
    private Long mc;

    @Column(name = "tax_id")
    private String taxId;

    @Lob
    @Column(name = "company_logo")
    private byte[] companyLogo;

    @Column(name = "company_logo_content_type")
    private String companyLogoContentType;

    @Column(name = "customer_since")
    private LocalDate customerSince;

    @Column(name = "notes")
    private String notes;

    @Lob
    @Column(name = "contract")
    private byte[] contract;

    @Column(name = "contract_content_type")
    private String contractContentType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ToggleStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "preffred_currency")
    private CURRENCY preffredCurrency;

    @Column(name = "payterms")
    private String payterms;

    @Column(name = "time_zone")
    private ZonedDateTime timeZone;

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

    @JsonIgnoreProperties(value = { "addresses", "customer", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private AddressList addressList;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "contacts", "discrim", "customer", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private ContactList contactList;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "equipment", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private Insurance operInsurance;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "carrier")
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
    private Set<Trip> loadOrders = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Carrier id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompany() {
        return this.company;
    }

    public Carrier company(String company) {
        this.setCompany(company);
        return this;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public Carrier firstName(String firstName) {
        this.setFirstName(firstName);
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Carrier lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Designation getContactDesignation() {
        return this.contactDesignation;
    }

    public Carrier contactDesignation(Designation contactDesignation) {
        this.setContactDesignation(contactDesignation);
        return this;
    }

    public void setContactDesignation(Designation contactDesignation) {
        this.contactDesignation = contactDesignation;
    }

    public String getEmail() {
        return this.email;
    }

    public Carrier email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhoneNumber() {
        return this.phoneNumber;
    }

    public Carrier phoneNumber(Long phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Long getPhoneNumberExt() {
        return this.phoneNumberExt;
    }

    public Carrier phoneNumberExt(Long phoneNumberExt) {
        this.setPhoneNumberExt(phoneNumberExt);
        return this;
    }

    public void setPhoneNumberExt(Long phoneNumberExt) {
        this.phoneNumberExt = phoneNumberExt;
    }

    public PreffredContactType getPreffredContactType() {
        return this.preffredContactType;
    }

    public Carrier preffredContactType(PreffredContactType preffredContactType) {
        this.setPreffredContactType(preffredContactType);
        return this;
    }

    public void setPreffredContactType(PreffredContactType preffredContactType) {
        this.preffredContactType = preffredContactType;
    }

    public String getWebsite() {
        return this.website;
    }

    public Carrier website(String website) {
        this.setWebsite(website);
        return this;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getAlternateContactPerson() {
        return this.alternateContactPerson;
    }

    public Carrier alternateContactPerson(String alternateContactPerson) {
        this.setAlternateContactPerson(alternateContactPerson);
        return this;
    }

    public void setAlternateContactPerson(String alternateContactPerson) {
        this.alternateContactPerson = alternateContactPerson;
    }

    public Long getAlternateContactNumber() {
        return this.alternateContactNumber;
    }

    public Carrier alternateContactNumber(Long alternateContactNumber) {
        this.setAlternateContactNumber(alternateContactNumber);
        return this;
    }

    public void setAlternateContactNumber(Long alternateContactNumber) {
        this.alternateContactNumber = alternateContactNumber;
    }

    public Long getAlternatePhoneNumberExtention() {
        return this.alternatePhoneNumberExtention;
    }

    public Carrier alternatePhoneNumberExtention(Long alternatePhoneNumberExtention) {
        this.setAlternatePhoneNumberExtention(alternatePhoneNumberExtention);
        return this;
    }

    public void setAlternatePhoneNumberExtention(Long alternatePhoneNumberExtention) {
        this.alternatePhoneNumberExtention = alternatePhoneNumberExtention;
    }

    public String getAlternateContactEmail() {
        return this.alternateContactEmail;
    }

    public Carrier alternateContactEmail(String alternateContactEmail) {
        this.setAlternateContactEmail(alternateContactEmail);
        return this;
    }

    public void setAlternateContactEmail(String alternateContactEmail) {
        this.alternateContactEmail = alternateContactEmail;
    }

    public String getPreferredContactTime() {
        return this.preferredContactTime;
    }

    public Carrier preferredContactTime(String preferredContactTime) {
        this.setPreferredContactTime(preferredContactTime);
        return this;
    }

    public void setPreferredContactTime(String preferredContactTime) {
        this.preferredContactTime = preferredContactTime;
    }

    public Long getFax() {
        return this.fax;
    }

    public Carrier fax(Long fax) {
        this.setFax(fax);
        return this;
    }

    public void setFax(Long fax) {
        this.fax = fax;
    }

    public String getAddress() {
        return this.address;
    }

    public Carrier address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStreetAddress() {
        return this.streetAddress;
    }

    public Carrier streetAddress(String streetAddress) {
        this.setStreetAddress(streetAddress);
        return this;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCity() {
        return this.city;
    }

    public Carrier city(String city) {
        this.setCity(city);
        return this;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStateProvince() {
        return this.stateProvince;
    }

    public Carrier stateProvince(String stateProvince) {
        this.setStateProvince(stateProvince);
        return this;
    }

    public void setStateProvince(String stateProvince) {
        this.stateProvince = stateProvince;
    }

    public CountryEnum getCountry() {
        return this.country;
    }

    public Carrier country(CountryEnum country) {
        this.setCountry(country);
        return this;
    }

    public void setCountry(CountryEnum country) {
        this.country = country;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public Carrier postalCode(String postalCode) {
        this.setPostalCode(postalCode);
        return this;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getDot() {
        return this.dot;
    }

    public Carrier dot(String dot) {
        this.setDot(dot);
        return this;
    }

    public void setDot(String dot) {
        this.dot = dot;
    }

    public Long getMc() {
        return this.mc;
    }

    public Carrier mc(Long mc) {
        this.setMc(mc);
        return this;
    }

    public void setMc(Long mc) {
        this.mc = mc;
    }

    public String getTaxId() {
        return this.taxId;
    }

    public Carrier taxId(String taxId) {
        this.setTaxId(taxId);
        return this;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public byte[] getCompanyLogo() {
        return this.companyLogo;
    }

    public Carrier companyLogo(byte[] companyLogo) {
        this.setCompanyLogo(companyLogo);
        return this;
    }

    public void setCompanyLogo(byte[] companyLogo) {
        this.companyLogo = companyLogo;
    }

    public String getCompanyLogoContentType() {
        return this.companyLogoContentType;
    }

    public Carrier companyLogoContentType(String companyLogoContentType) {
        this.companyLogoContentType = companyLogoContentType;
        return this;
    }

    public void setCompanyLogoContentType(String companyLogoContentType) {
        this.companyLogoContentType = companyLogoContentType;
    }

    public LocalDate getCustomerSince() {
        return this.customerSince;
    }

    public Carrier customerSince(LocalDate customerSince) {
        this.setCustomerSince(customerSince);
        return this;
    }

    public void setCustomerSince(LocalDate customerSince) {
        this.customerSince = customerSince;
    }

    public String getNotes() {
        return this.notes;
    }

    public Carrier notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public byte[] getContract() {
        return this.contract;
    }

    public Carrier contract(byte[] contract) {
        this.setContract(contract);
        return this;
    }

    public void setContract(byte[] contract) {
        this.contract = contract;
    }

    public String getContractContentType() {
        return this.contractContentType;
    }

    public Carrier contractContentType(String contractContentType) {
        this.contractContentType = contractContentType;
        return this;
    }

    public void setContractContentType(String contractContentType) {
        this.contractContentType = contractContentType;
    }

    public ToggleStatus getStatus() {
        return this.status;
    }

    public Carrier status(ToggleStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ToggleStatus status) {
        this.status = status;
    }

    public CURRENCY getPreffredCurrency() {
        return this.preffredCurrency;
    }

    public Carrier preffredCurrency(CURRENCY preffredCurrency) {
        this.setPreffredCurrency(preffredCurrency);
        return this;
    }

    public void setPreffredCurrency(CURRENCY preffredCurrency) {
        this.preffredCurrency = preffredCurrency;
    }

    public String getPayterms() {
        return this.payterms;
    }

    public Carrier payterms(String payterms) {
        this.setPayterms(payterms);
        return this;
    }

    public void setPayterms(String payterms) {
        this.payterms = payterms;
    }

    public ZonedDateTime getTimeZone() {
        return this.timeZone;
    }

    public Carrier timeZone(ZonedDateTime timeZone) {
        this.setTimeZone(timeZone);
        return this;
    }

    public void setTimeZone(ZonedDateTime timeZone) {
        this.timeZone = timeZone;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Carrier dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Carrier auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public AddressList getAddressList() {
        return this.addressList;
    }

    public void setAddressList(AddressList addressList) {
        this.addressList = addressList;
    }

    public Carrier addressList(AddressList addressList) {
        this.setAddressList(addressList);
        return this;
    }

    public ContactList getContactList() {
        return this.contactList;
    }

    public void setContactList(ContactList contactList) {
        this.contactList = contactList;
    }

    public Carrier contactList(ContactList contactList) {
        this.setContactList(contactList);
        return this;
    }

    public Insurance getOperInsurance() {
        return this.operInsurance;
    }

    public void setOperInsurance(Insurance insurance) {
        this.operInsurance = insurance;
    }

    public Carrier operInsurance(Insurance insurance) {
        this.setOperInsurance(insurance);
        return this;
    }

    public Set<Trip> getLoadOrders() {
        return this.loadOrders;
    }

    public void setLoadOrders(Set<Trip> trips) {
        if (this.loadOrders != null) {
            this.loadOrders.forEach(i -> i.setCarrier(null));
        }
        if (trips != null) {
            trips.forEach(i -> i.setCarrier(this));
        }
        this.loadOrders = trips;
    }

    public Carrier loadOrders(Set<Trip> trips) {
        this.setLoadOrders(trips);
        return this;
    }

    public Carrier addLoadOrder(Trip trip) {
        this.loadOrders.add(trip);
        trip.setCarrier(this);
        return this;
    }

    public Carrier removeLoadOrder(Trip trip) {
        this.loadOrders.remove(trip);
        trip.setCarrier(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Carrier discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Carrier)) {
            return false;
        }
        return getId() != null && getId().equals(((Carrier) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Carrier{" +
            "id=" + getId() +
            ", company='" + getCompany() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", contactDesignation='" + getContactDesignation() + "'" +
            ", email='" + getEmail() + "'" +
            ", phoneNumber=" + getPhoneNumber() +
            ", phoneNumberExt=" + getPhoneNumberExt() +
            ", preffredContactType='" + getPreffredContactType() + "'" +
            ", website='" + getWebsite() + "'" +
            ", alternateContactPerson='" + getAlternateContactPerson() + "'" +
            ", alternateContactNumber=" + getAlternateContactNumber() +
            ", alternatePhoneNumberExtention=" + getAlternatePhoneNumberExtention() +
            ", alternateContactEmail='" + getAlternateContactEmail() + "'" +
            ", preferredContactTime='" + getPreferredContactTime() + "'" +
            ", fax=" + getFax() +
            ", address='" + getAddress() + "'" +
            ", streetAddress='" + getStreetAddress() + "'" +
            ", city='" + getCity() + "'" +
            ", stateProvince='" + getStateProvince() + "'" +
            ", country='" + getCountry() + "'" +
            ", postalCode='" + getPostalCode() + "'" +
            ", dot='" + getDot() + "'" +
            ", mc=" + getMc() +
            ", taxId='" + getTaxId() + "'" +
            ", companyLogo='" + getCompanyLogo() + "'" +
            ", companyLogoContentType='" + getCompanyLogoContentType() + "'" +
            ", customerSince='" + getCustomerSince() + "'" +
            ", notes='" + getNotes() + "'" +
            ", contract='" + getContract() + "'" +
            ", contractContentType='" + getContractContentType() + "'" +
            ", status='" + getStatus() + "'" +
            ", preffredCurrency='" + getPreffredCurrency() + "'" +
            ", payterms='" + getPayterms() + "'" +
            ", timeZone='" + getTimeZone() + "'" +
            "}";
    }
}
