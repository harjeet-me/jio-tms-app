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
 * A Customer.
 */
@Entity
@Table(name = "customer")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Customer implements Serializable {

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
    @Column(name = "designation")
    private Designation designation;

    @Column(name = "email")
    private String email;

    @Column(name = "website")
    private String website;

    @Column(name = "phone_number")
    private Long phoneNumber;

    @Column(name = "phone_number_ext")
    private Long phoneNumberExt;

    @Enumerated(EnumType.STRING)
    @Column(name = "preffred_contact_type")
    private PreffredContactType preffredContactType;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "customer" }, allowSetters = true)
    private Set<Payment> payments = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_customer__charge",
        joinColumns = @JoinColumn(name = "customer_id"),
        inverseJoinColumns = @JoinColumn(name = "charge_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "customers" }, allowSetters = true)
    private Set<ProductItem> charges = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Customer id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompany() {
        return this.company;
    }

    public Customer company(String company) {
        this.setCompany(company);
        return this;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public Customer firstName(String firstName) {
        this.setFirstName(firstName);
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Customer lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Designation getDesignation() {
        return this.designation;
    }

    public Customer designation(Designation designation) {
        this.setDesignation(designation);
        return this;
    }

    public void setDesignation(Designation designation) {
        this.designation = designation;
    }

    public String getEmail() {
        return this.email;
    }

    public Customer email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWebsite() {
        return this.website;
    }

    public Customer website(String website) {
        this.setWebsite(website);
        return this;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Long getPhoneNumber() {
        return this.phoneNumber;
    }

    public Customer phoneNumber(Long phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Long getPhoneNumberExt() {
        return this.phoneNumberExt;
    }

    public Customer phoneNumberExt(Long phoneNumberExt) {
        this.setPhoneNumberExt(phoneNumberExt);
        return this;
    }

    public void setPhoneNumberExt(Long phoneNumberExt) {
        this.phoneNumberExt = phoneNumberExt;
    }

    public PreffredContactType getPreffredContactType() {
        return this.preffredContactType;
    }

    public Customer preffredContactType(PreffredContactType preffredContactType) {
        this.setPreffredContactType(preffredContactType);
        return this;
    }

    public void setPreffredContactType(PreffredContactType preffredContactType) {
        this.preffredContactType = preffredContactType;
    }

    public Long getFax() {
        return this.fax;
    }

    public Customer fax(Long fax) {
        this.setFax(fax);
        return this;
    }

    public void setFax(Long fax) {
        this.fax = fax;
    }

    public String getAddress() {
        return this.address;
    }

    public Customer address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStreetAddress() {
        return this.streetAddress;
    }

    public Customer streetAddress(String streetAddress) {
        this.setStreetAddress(streetAddress);
        return this;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCity() {
        return this.city;
    }

    public Customer city(String city) {
        this.setCity(city);
        return this;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStateProvince() {
        return this.stateProvince;
    }

    public Customer stateProvince(String stateProvince) {
        this.setStateProvince(stateProvince);
        return this;
    }

    public void setStateProvince(String stateProvince) {
        this.stateProvince = stateProvince;
    }

    public CountryEnum getCountry() {
        return this.country;
    }

    public Customer country(CountryEnum country) {
        this.setCountry(country);
        return this;
    }

    public void setCountry(CountryEnum country) {
        this.country = country;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public Customer postalCode(String postalCode) {
        this.setPostalCode(postalCode);
        return this;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getDot() {
        return this.dot;
    }

    public Customer dot(String dot) {
        this.setDot(dot);
        return this;
    }

    public void setDot(String dot) {
        this.dot = dot;
    }

    public Long getMc() {
        return this.mc;
    }

    public Customer mc(Long mc) {
        this.setMc(mc);
        return this;
    }

    public void setMc(Long mc) {
        this.mc = mc;
    }

    public String getTaxId() {
        return this.taxId;
    }

    public Customer taxId(String taxId) {
        this.setTaxId(taxId);
        return this;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public byte[] getCompanyLogo() {
        return this.companyLogo;
    }

    public Customer companyLogo(byte[] companyLogo) {
        this.setCompanyLogo(companyLogo);
        return this;
    }

    public void setCompanyLogo(byte[] companyLogo) {
        this.companyLogo = companyLogo;
    }

    public String getCompanyLogoContentType() {
        return this.companyLogoContentType;
    }

    public Customer companyLogoContentType(String companyLogoContentType) {
        this.companyLogoContentType = companyLogoContentType;
        return this;
    }

    public void setCompanyLogoContentType(String companyLogoContentType) {
        this.companyLogoContentType = companyLogoContentType;
    }

    public LocalDate getCustomerSince() {
        return this.customerSince;
    }

    public Customer customerSince(LocalDate customerSince) {
        this.setCustomerSince(customerSince);
        return this;
    }

    public void setCustomerSince(LocalDate customerSince) {
        this.customerSince = customerSince;
    }

    public String getNotes() {
        return this.notes;
    }

    public Customer notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public byte[] getContract() {
        return this.contract;
    }

    public Customer contract(byte[] contract) {
        this.setContract(contract);
        return this;
    }

    public void setContract(byte[] contract) {
        this.contract = contract;
    }

    public String getContractContentType() {
        return this.contractContentType;
    }

    public Customer contractContentType(String contractContentType) {
        this.contractContentType = contractContentType;
        return this;
    }

    public void setContractContentType(String contractContentType) {
        this.contractContentType = contractContentType;
    }

    public ToggleStatus getStatus() {
        return this.status;
    }

    public Customer status(ToggleStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ToggleStatus status) {
        this.status = status;
    }

    public CURRENCY getPreffredCurrency() {
        return this.preffredCurrency;
    }

    public Customer preffredCurrency(CURRENCY preffredCurrency) {
        this.setPreffredCurrency(preffredCurrency);
        return this;
    }

    public void setPreffredCurrency(CURRENCY preffredCurrency) {
        this.preffredCurrency = preffredCurrency;
    }

    public String getPayterms() {
        return this.payterms;
    }

    public Customer payterms(String payterms) {
        this.setPayterms(payterms);
        return this;
    }

    public void setPayterms(String payterms) {
        this.payterms = payterms;
    }

    public ZonedDateTime getTimeZone() {
        return this.timeZone;
    }

    public Customer timeZone(ZonedDateTime timeZone) {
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

    public Customer dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Customer auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public AddressList getAddressList() {
        return this.addressList;
    }

    public void setAddressList(AddressList addressList) {
        this.addressList = addressList;
    }

    public Customer addressList(AddressList addressList) {
        this.setAddressList(addressList);
        return this;
    }

    public ContactList getContactList() {
        return this.contactList;
    }

    public void setContactList(ContactList contactList) {
        this.contactList = contactList;
    }

    public Customer contactList(ContactList contactList) {
        this.setContactList(contactList);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public Customer conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    public FileEnvelope getFiles() {
        return this.files;
    }

    public void setFiles(FileEnvelope fileEnvelope) {
        this.files = fileEnvelope;
    }

    public Customer files(FileEnvelope fileEnvelope) {
        this.setFiles(fileEnvelope);
        return this;
    }

    public Set<Trip> getLoadOrders() {
        return this.loadOrders;
    }

    public void setLoadOrders(Set<Trip> trips) {
        if (this.loadOrders != null) {
            this.loadOrders.forEach(i -> i.setCustomer(null));
        }
        if (trips != null) {
            trips.forEach(i -> i.setCustomer(this));
        }
        this.loadOrders = trips;
    }

    public Customer loadOrders(Set<Trip> trips) {
        this.setLoadOrders(trips);
        return this;
    }

    public Customer addLoadOrder(Trip trip) {
        this.loadOrders.add(trip);
        trip.setCustomer(this);
        return this;
    }

    public Customer removeLoadOrder(Trip trip) {
        this.loadOrders.remove(trip);
        trip.setCustomer(null);
        return this;
    }

    public Set<Invoice> getInvoices() {
        return this.invoices;
    }

    public void setInvoices(Set<Invoice> invoices) {
        if (this.invoices != null) {
            this.invoices.forEach(i -> i.setCustomer(null));
        }
        if (invoices != null) {
            invoices.forEach(i -> i.setCustomer(this));
        }
        this.invoices = invoices;
    }

    public Customer invoices(Set<Invoice> invoices) {
        this.setInvoices(invoices);
        return this;
    }

    public Customer addInvoice(Invoice invoice) {
        this.invoices.add(invoice);
        invoice.setCustomer(this);
        return this;
    }

    public Customer removeInvoice(Invoice invoice) {
        this.invoices.remove(invoice);
        invoice.setCustomer(null);
        return this;
    }

    public Set<Payment> getPayments() {
        return this.payments;
    }

    public void setPayments(Set<Payment> payments) {
        if (this.payments != null) {
            this.payments.forEach(i -> i.setCustomer(null));
        }
        if (payments != null) {
            payments.forEach(i -> i.setCustomer(this));
        }
        this.payments = payments;
    }

    public Customer payments(Set<Payment> payments) {
        this.setPayments(payments);
        return this;
    }

    public Customer addPayment(Payment payment) {
        this.payments.add(payment);
        payment.setCustomer(this);
        return this;
    }

    public Customer removePayment(Payment payment) {
        this.payments.remove(payment);
        payment.setCustomer(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Customer discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Set<ProductItem> getCharges() {
        return this.charges;
    }

    public void setCharges(Set<ProductItem> productItems) {
        this.charges = productItems;
    }

    public Customer charges(Set<ProductItem> productItems) {
        this.setCharges(productItems);
        return this;
    }

    public Customer addCharge(ProductItem productItem) {
        this.charges.add(productItem);
        return this;
    }

    public Customer removeCharge(ProductItem productItem) {
        this.charges.remove(productItem);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Customer)) {
            return false;
        }
        return getId() != null && getId().equals(((Customer) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Customer{" +
            "id=" + getId() +
            ", company='" + getCompany() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", designation='" + getDesignation() + "'" +
            ", email='" + getEmail() + "'" +
            ", website='" + getWebsite() + "'" +
            ", phoneNumber=" + getPhoneNumber() +
            ", phoneNumberExt=" + getPhoneNumberExt() +
            ", preffredContactType='" + getPreffredContactType() + "'" +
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
