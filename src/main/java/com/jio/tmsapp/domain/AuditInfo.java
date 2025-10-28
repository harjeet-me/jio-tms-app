package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AuditInfo.
 */
@Entity
@Table(name = "audit_info")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AuditInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private FileEnvelope fileEnvelope;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "fileEnvelope" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private FileSystem fileSystem;

    @JsonIgnoreProperties(value = { "dynamicData", "files", "auditInfo", "discrim", "conversation" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Email email;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "message", "emails", "discrim", "customer", "trip", "invoice", "driver" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Conversation conversation;

    @JsonIgnoreProperties(value = { "auditInfo", "discrim", "conversation" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Message message;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private DynamicData dynamicData;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private CompanyProfile companyProfile;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Customer customer;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Trip trip;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Invoice invoice;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "customer" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Payment payment;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "invoice" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private InvoiceItem invoiceItem;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "customers" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private ProductItem productItem;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "transactions", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private AccountingProfile accountingProfile;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "account" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Transaction transaction;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "discrim", "trip", "driver", "pickupLocation", "dropLocation" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private TripStop tripStop;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "insurance", "trips", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Equipment equipment;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "equipment", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Insurance insurance;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "contacts", "discrim", "customer", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private ContactList contactList;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "contactList" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Contact contact;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "files", "conversation", "tripStops", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Driver driver;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "addressList", "contactList", "operInsurance", "loadOrders", "discrim" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Carrier carrier;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "trippicks", "tripdrops", "discrim", "addressList" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Location location;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "trip" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Shipper shipper;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "trip" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Consignee consignee;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "auditInfo")
    private Report report;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AuditInfo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public AuditInfo createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AuditInfo createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public AuditInfo lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public AuditInfo lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public FileEnvelope getFileEnvelope() {
        return this.fileEnvelope;
    }

    public void setFileEnvelope(FileEnvelope fileEnvelope) {
        if (this.fileEnvelope != null) {
            this.fileEnvelope.setAuditInfo(null);
        }
        if (fileEnvelope != null) {
            fileEnvelope.setAuditInfo(this);
        }
        this.fileEnvelope = fileEnvelope;
    }

    public AuditInfo fileEnvelope(FileEnvelope fileEnvelope) {
        this.setFileEnvelope(fileEnvelope);
        return this;
    }

    public FileSystem getFileSystem() {
        return this.fileSystem;
    }

    public void setFileSystem(FileSystem fileSystem) {
        if (this.fileSystem != null) {
            this.fileSystem.setAuditInfo(null);
        }
        if (fileSystem != null) {
            fileSystem.setAuditInfo(this);
        }
        this.fileSystem = fileSystem;
    }

    public AuditInfo fileSystem(FileSystem fileSystem) {
        this.setFileSystem(fileSystem);
        return this;
    }

    public Email getEmail() {
        return this.email;
    }

    public void setEmail(Email email) {
        if (this.email != null) {
            this.email.setAuditInfo(null);
        }
        if (email != null) {
            email.setAuditInfo(this);
        }
        this.email = email;
    }

    public AuditInfo email(Email email) {
        this.setEmail(email);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        if (this.conversation != null) {
            this.conversation.setAuditInfo(null);
        }
        if (conversation != null) {
            conversation.setAuditInfo(this);
        }
        this.conversation = conversation;
    }

    public AuditInfo conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    public Message getMessage() {
        return this.message;
    }

    public void setMessage(Message message) {
        if (this.message != null) {
            this.message.setAuditInfo(null);
        }
        if (message != null) {
            message.setAuditInfo(this);
        }
        this.message = message;
    }

    public AuditInfo message(Message message) {
        this.setMessage(message);
        return this;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        if (this.dynamicData != null) {
            this.dynamicData.setAuditInfo(null);
        }
        if (dynamicData != null) {
            dynamicData.setAuditInfo(this);
        }
        this.dynamicData = dynamicData;
    }

    public AuditInfo dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public CompanyProfile getCompanyProfile() {
        return this.companyProfile;
    }

    public void setCompanyProfile(CompanyProfile companyProfile) {
        if (this.companyProfile != null) {
            this.companyProfile.setAuditInfo(null);
        }
        if (companyProfile != null) {
            companyProfile.setAuditInfo(this);
        }
        this.companyProfile = companyProfile;
    }

    public AuditInfo companyProfile(CompanyProfile companyProfile) {
        this.setCompanyProfile(companyProfile);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.setAuditInfo(null);
        }
        if (customer != null) {
            customer.setAuditInfo(this);
        }
        this.customer = customer;
    }

    public AuditInfo customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Trip getTrip() {
        return this.trip;
    }

    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.setAuditInfo(null);
        }
        if (trip != null) {
            trip.setAuditInfo(this);
        }
        this.trip = trip;
    }

    public AuditInfo trip(Trip trip) {
        this.setTrip(trip);
        return this;
    }

    public Invoice getInvoice() {
        return this.invoice;
    }

    public void setInvoice(Invoice invoice) {
        if (this.invoice != null) {
            this.invoice.setAuditInfo(null);
        }
        if (invoice != null) {
            invoice.setAuditInfo(this);
        }
        this.invoice = invoice;
    }

    public AuditInfo invoice(Invoice invoice) {
        this.setInvoice(invoice);
        return this;
    }

    public Payment getPayment() {
        return this.payment;
    }

    public void setPayment(Payment payment) {
        if (this.payment != null) {
            this.payment.setAuditInfo(null);
        }
        if (payment != null) {
            payment.setAuditInfo(this);
        }
        this.payment = payment;
    }

    public AuditInfo payment(Payment payment) {
        this.setPayment(payment);
        return this;
    }

    public InvoiceItem getInvoiceItem() {
        return this.invoiceItem;
    }

    public void setInvoiceItem(InvoiceItem invoiceItem) {
        if (this.invoiceItem != null) {
            this.invoiceItem.setAuditInfo(null);
        }
        if (invoiceItem != null) {
            invoiceItem.setAuditInfo(this);
        }
        this.invoiceItem = invoiceItem;
    }

    public AuditInfo invoiceItem(InvoiceItem invoiceItem) {
        this.setInvoiceItem(invoiceItem);
        return this;
    }

    public ProductItem getProductItem() {
        return this.productItem;
    }

    public void setProductItem(ProductItem productItem) {
        if (this.productItem != null) {
            this.productItem.setAuditInfo(null);
        }
        if (productItem != null) {
            productItem.setAuditInfo(this);
        }
        this.productItem = productItem;
    }

    public AuditInfo productItem(ProductItem productItem) {
        this.setProductItem(productItem);
        return this;
    }

    public AccountingProfile getAccountingProfile() {
        return this.accountingProfile;
    }

    public void setAccountingProfile(AccountingProfile accountingProfile) {
        if (this.accountingProfile != null) {
            this.accountingProfile.setAuditInfo(null);
        }
        if (accountingProfile != null) {
            accountingProfile.setAuditInfo(this);
        }
        this.accountingProfile = accountingProfile;
    }

    public AuditInfo accountingProfile(AccountingProfile accountingProfile) {
        this.setAccountingProfile(accountingProfile);
        return this;
    }

    public Transaction getTransaction() {
        return this.transaction;
    }

    public void setTransaction(Transaction transaction) {
        if (this.transaction != null) {
            this.transaction.setAuditInfo(null);
        }
        if (transaction != null) {
            transaction.setAuditInfo(this);
        }
        this.transaction = transaction;
    }

    public AuditInfo transaction(Transaction transaction) {
        this.setTransaction(transaction);
        return this;
    }

    public TripStop getTripStop() {
        return this.tripStop;
    }

    public void setTripStop(TripStop tripStop) {
        if (this.tripStop != null) {
            this.tripStop.setAuditInfo(null);
        }
        if (tripStop != null) {
            tripStop.setAuditInfo(this);
        }
        this.tripStop = tripStop;
    }

    public AuditInfo tripStop(TripStop tripStop) {
        this.setTripStop(tripStop);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        if (this.equipment != null) {
            this.equipment.setAuditInfo(null);
        }
        if (equipment != null) {
            equipment.setAuditInfo(this);
        }
        this.equipment = equipment;
    }

    public AuditInfo equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public Insurance getInsurance() {
        return this.insurance;
    }

    public void setInsurance(Insurance insurance) {
        if (this.insurance != null) {
            this.insurance.setAuditInfo(null);
        }
        if (insurance != null) {
            insurance.setAuditInfo(this);
        }
        this.insurance = insurance;
    }

    public AuditInfo insurance(Insurance insurance) {
        this.setInsurance(insurance);
        return this;
    }

    public ContactList getContactList() {
        return this.contactList;
    }

    public void setContactList(ContactList contactList) {
        if (this.contactList != null) {
            this.contactList.setAuditInfo(null);
        }
        if (contactList != null) {
            contactList.setAuditInfo(this);
        }
        this.contactList = contactList;
    }

    public AuditInfo contactList(ContactList contactList) {
        this.setContactList(contactList);
        return this;
    }

    public Contact getContact() {
        return this.contact;
    }

    public void setContact(Contact contact) {
        if (this.contact != null) {
            this.contact.setAuditInfo(null);
        }
        if (contact != null) {
            contact.setAuditInfo(this);
        }
        this.contact = contact;
    }

    public AuditInfo contact(Contact contact) {
        this.setContact(contact);
        return this;
    }

    public Driver getDriver() {
        return this.driver;
    }

    public void setDriver(Driver driver) {
        if (this.driver != null) {
            this.driver.setAuditInfo(null);
        }
        if (driver != null) {
            driver.setAuditInfo(this);
        }
        this.driver = driver;
    }

    public AuditInfo driver(Driver driver) {
        this.setDriver(driver);
        return this;
    }

    public Carrier getCarrier() {
        return this.carrier;
    }

    public void setCarrier(Carrier carrier) {
        if (this.carrier != null) {
            this.carrier.setAuditInfo(null);
        }
        if (carrier != null) {
            carrier.setAuditInfo(this);
        }
        this.carrier = carrier;
    }

    public AuditInfo carrier(Carrier carrier) {
        this.setCarrier(carrier);
        return this;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        if (this.location != null) {
            this.location.setAuditInfo(null);
        }
        if (location != null) {
            location.setAuditInfo(this);
        }
        this.location = location;
    }

    public AuditInfo location(Location location) {
        this.setLocation(location);
        return this;
    }

    public Shipper getShipper() {
        return this.shipper;
    }

    public void setShipper(Shipper shipper) {
        if (this.shipper != null) {
            this.shipper.setAuditInfo(null);
        }
        if (shipper != null) {
            shipper.setAuditInfo(this);
        }
        this.shipper = shipper;
    }

    public AuditInfo shipper(Shipper shipper) {
        this.setShipper(shipper);
        return this;
    }

    public Consignee getConsignee() {
        return this.consignee;
    }

    public void setConsignee(Consignee consignee) {
        if (this.consignee != null) {
            this.consignee.setAuditInfo(null);
        }
        if (consignee != null) {
            consignee.setAuditInfo(this);
        }
        this.consignee = consignee;
    }

    public AuditInfo consignee(Consignee consignee) {
        this.setConsignee(consignee);
        return this;
    }

    public Report getReport() {
        return this.report;
    }

    public void setReport(Report report) {
        if (this.report != null) {
            this.report.setAuditInfo(null);
        }
        if (report != null) {
            report.setAuditInfo(this);
        }
        this.report = report;
    }

    public AuditInfo report(Report report) {
        this.setReport(report);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AuditInfo)) {
            return false;
        }
        return getId() != null && getId().equals(((AuditInfo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AuditInfo{" +
            "id=" + getId() +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            "}";
    }
}
