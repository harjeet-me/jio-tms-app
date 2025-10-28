package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A DynamicData.
 */
@Entity
@Table(name = "dynamic_data")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DynamicData implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "jhi_desc")
    private String desc;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "discrim", "dynamicData" }, allowSetters = true)
    private Set<DynamicObject> dynamicObjects = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private FileEnvelope fileEnvelope;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "fileEnvelope" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private FileSystem fileSystem;

    @JsonIgnoreProperties(value = { "dynamicData", "files", "auditInfo", "discrim", "conversation" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Email email;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "message", "emails", "discrim", "customer", "trip", "invoice", "driver" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Conversation conversation;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Invoice invoice;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "customer" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Payment payment;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "invoice" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private InvoiceItem invoiceItem;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "customers" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private ProductItem productItem;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "transactions", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private AccountingProfile accountingProfile;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "account" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Transaction transaction;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "discrim", "trip", "driver", "pickupLocation", "dropLocation" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private TripStop tripStop;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "insurance", "trips", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Equipment equipment;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "equipment", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Insurance insurance;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "contacts", "discrim", "customer", "carrier" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private ContactList contactList;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "contactList" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Contact contact;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "files", "conversation", "tripStops", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Driver driver;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "addressList", "contactList", "operInsurance", "loadOrders", "discrim" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Carrier carrier;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "trippicks", "tripdrops", "discrim", "addressList" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Location location;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "trip" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Shipper shipper;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "trip" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Consignee consignee;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "dynamicData")
    private Report report;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DynamicData id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDesc() {
        return this.desc;
    }

    public DynamicData desc(String desc) {
        this.setDesc(desc);
        return this;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public DynamicData auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Set<DynamicObject> getDynamicObjects() {
        return this.dynamicObjects;
    }

    public void setDynamicObjects(Set<DynamicObject> dynamicObjects) {
        if (this.dynamicObjects != null) {
            this.dynamicObjects.forEach(i -> i.setDynamicData(null));
        }
        if (dynamicObjects != null) {
            dynamicObjects.forEach(i -> i.setDynamicData(this));
        }
        this.dynamicObjects = dynamicObjects;
    }

    public DynamicData dynamicObjects(Set<DynamicObject> dynamicObjects) {
        this.setDynamicObjects(dynamicObjects);
        return this;
    }

    public DynamicData addDynamicObject(DynamicObject dynamicObject) {
        this.dynamicObjects.add(dynamicObject);
        dynamicObject.setDynamicData(this);
        return this;
    }

    public DynamicData removeDynamicObject(DynamicObject dynamicObject) {
        this.dynamicObjects.remove(dynamicObject);
        dynamicObject.setDynamicData(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public DynamicData discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public FileEnvelope getFileEnvelope() {
        return this.fileEnvelope;
    }

    public void setFileEnvelope(FileEnvelope fileEnvelope) {
        if (this.fileEnvelope != null) {
            this.fileEnvelope.setDynamicData(null);
        }
        if (fileEnvelope != null) {
            fileEnvelope.setDynamicData(this);
        }
        this.fileEnvelope = fileEnvelope;
    }

    public DynamicData fileEnvelope(FileEnvelope fileEnvelope) {
        this.setFileEnvelope(fileEnvelope);
        return this;
    }

    public FileSystem getFileSystem() {
        return this.fileSystem;
    }

    public void setFileSystem(FileSystem fileSystem) {
        if (this.fileSystem != null) {
            this.fileSystem.setDynamicData(null);
        }
        if (fileSystem != null) {
            fileSystem.setDynamicData(this);
        }
        this.fileSystem = fileSystem;
    }

    public DynamicData fileSystem(FileSystem fileSystem) {
        this.setFileSystem(fileSystem);
        return this;
    }

    public Email getEmail() {
        return this.email;
    }

    public void setEmail(Email email) {
        if (this.email != null) {
            this.email.setDynamicData(null);
        }
        if (email != null) {
            email.setDynamicData(this);
        }
        this.email = email;
    }

    public DynamicData email(Email email) {
        this.setEmail(email);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        if (this.conversation != null) {
            this.conversation.setDynamicData(null);
        }
        if (conversation != null) {
            conversation.setDynamicData(this);
        }
        this.conversation = conversation;
    }

    public DynamicData conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    public CompanyProfile getCompanyProfile() {
        return this.companyProfile;
    }

    public void setCompanyProfile(CompanyProfile companyProfile) {
        if (this.companyProfile != null) {
            this.companyProfile.setDynamicData(null);
        }
        if (companyProfile != null) {
            companyProfile.setDynamicData(this);
        }
        this.companyProfile = companyProfile;
    }

    public DynamicData companyProfile(CompanyProfile companyProfile) {
        this.setCompanyProfile(companyProfile);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.setDynamicData(null);
        }
        if (customer != null) {
            customer.setDynamicData(this);
        }
        this.customer = customer;
    }

    public DynamicData customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Trip getTrip() {
        return this.trip;
    }

    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.setDynamicData(null);
        }
        if (trip != null) {
            trip.setDynamicData(this);
        }
        this.trip = trip;
    }

    public DynamicData trip(Trip trip) {
        this.setTrip(trip);
        return this;
    }

    public Invoice getInvoice() {
        return this.invoice;
    }

    public void setInvoice(Invoice invoice) {
        if (this.invoice != null) {
            this.invoice.setDynamicData(null);
        }
        if (invoice != null) {
            invoice.setDynamicData(this);
        }
        this.invoice = invoice;
    }

    public DynamicData invoice(Invoice invoice) {
        this.setInvoice(invoice);
        return this;
    }

    public Payment getPayment() {
        return this.payment;
    }

    public void setPayment(Payment payment) {
        if (this.payment != null) {
            this.payment.setDynamicData(null);
        }
        if (payment != null) {
            payment.setDynamicData(this);
        }
        this.payment = payment;
    }

    public DynamicData payment(Payment payment) {
        this.setPayment(payment);
        return this;
    }

    public InvoiceItem getInvoiceItem() {
        return this.invoiceItem;
    }

    public void setInvoiceItem(InvoiceItem invoiceItem) {
        if (this.invoiceItem != null) {
            this.invoiceItem.setDynamicData(null);
        }
        if (invoiceItem != null) {
            invoiceItem.setDynamicData(this);
        }
        this.invoiceItem = invoiceItem;
    }

    public DynamicData invoiceItem(InvoiceItem invoiceItem) {
        this.setInvoiceItem(invoiceItem);
        return this;
    }

    public ProductItem getProductItem() {
        return this.productItem;
    }

    public void setProductItem(ProductItem productItem) {
        if (this.productItem != null) {
            this.productItem.setDynamicData(null);
        }
        if (productItem != null) {
            productItem.setDynamicData(this);
        }
        this.productItem = productItem;
    }

    public DynamicData productItem(ProductItem productItem) {
        this.setProductItem(productItem);
        return this;
    }

    public AccountingProfile getAccountingProfile() {
        return this.accountingProfile;
    }

    public void setAccountingProfile(AccountingProfile accountingProfile) {
        if (this.accountingProfile != null) {
            this.accountingProfile.setDynamicData(null);
        }
        if (accountingProfile != null) {
            accountingProfile.setDynamicData(this);
        }
        this.accountingProfile = accountingProfile;
    }

    public DynamicData accountingProfile(AccountingProfile accountingProfile) {
        this.setAccountingProfile(accountingProfile);
        return this;
    }

    public Transaction getTransaction() {
        return this.transaction;
    }

    public void setTransaction(Transaction transaction) {
        if (this.transaction != null) {
            this.transaction.setDynamicData(null);
        }
        if (transaction != null) {
            transaction.setDynamicData(this);
        }
        this.transaction = transaction;
    }

    public DynamicData transaction(Transaction transaction) {
        this.setTransaction(transaction);
        return this;
    }

    public TripStop getTripStop() {
        return this.tripStop;
    }

    public void setTripStop(TripStop tripStop) {
        if (this.tripStop != null) {
            this.tripStop.setDynamicData(null);
        }
        if (tripStop != null) {
            tripStop.setDynamicData(this);
        }
        this.tripStop = tripStop;
    }

    public DynamicData tripStop(TripStop tripStop) {
        this.setTripStop(tripStop);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        if (this.equipment != null) {
            this.equipment.setDynamicData(null);
        }
        if (equipment != null) {
            equipment.setDynamicData(this);
        }
        this.equipment = equipment;
    }

    public DynamicData equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public Insurance getInsurance() {
        return this.insurance;
    }

    public void setInsurance(Insurance insurance) {
        if (this.insurance != null) {
            this.insurance.setDynamicData(null);
        }
        if (insurance != null) {
            insurance.setDynamicData(this);
        }
        this.insurance = insurance;
    }

    public DynamicData insurance(Insurance insurance) {
        this.setInsurance(insurance);
        return this;
    }

    public ContactList getContactList() {
        return this.contactList;
    }

    public void setContactList(ContactList contactList) {
        if (this.contactList != null) {
            this.contactList.setDynamicData(null);
        }
        if (contactList != null) {
            contactList.setDynamicData(this);
        }
        this.contactList = contactList;
    }

    public DynamicData contactList(ContactList contactList) {
        this.setContactList(contactList);
        return this;
    }

    public Contact getContact() {
        return this.contact;
    }

    public void setContact(Contact contact) {
        if (this.contact != null) {
            this.contact.setDynamicData(null);
        }
        if (contact != null) {
            contact.setDynamicData(this);
        }
        this.contact = contact;
    }

    public DynamicData contact(Contact contact) {
        this.setContact(contact);
        return this;
    }

    public Driver getDriver() {
        return this.driver;
    }

    public void setDriver(Driver driver) {
        if (this.driver != null) {
            this.driver.setDynamicData(null);
        }
        if (driver != null) {
            driver.setDynamicData(this);
        }
        this.driver = driver;
    }

    public DynamicData driver(Driver driver) {
        this.setDriver(driver);
        return this;
    }

    public Carrier getCarrier() {
        return this.carrier;
    }

    public void setCarrier(Carrier carrier) {
        if (this.carrier != null) {
            this.carrier.setDynamicData(null);
        }
        if (carrier != null) {
            carrier.setDynamicData(this);
        }
        this.carrier = carrier;
    }

    public DynamicData carrier(Carrier carrier) {
        this.setCarrier(carrier);
        return this;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        if (this.location != null) {
            this.location.setDynamicData(null);
        }
        if (location != null) {
            location.setDynamicData(this);
        }
        this.location = location;
    }

    public DynamicData location(Location location) {
        this.setLocation(location);
        return this;
    }

    public Shipper getShipper() {
        return this.shipper;
    }

    public void setShipper(Shipper shipper) {
        if (this.shipper != null) {
            this.shipper.setDynamicData(null);
        }
        if (shipper != null) {
            shipper.setDynamicData(this);
        }
        this.shipper = shipper;
    }

    public DynamicData shipper(Shipper shipper) {
        this.setShipper(shipper);
        return this;
    }

    public Consignee getConsignee() {
        return this.consignee;
    }

    public void setConsignee(Consignee consignee) {
        if (this.consignee != null) {
            this.consignee.setDynamicData(null);
        }
        if (consignee != null) {
            consignee.setDynamicData(this);
        }
        this.consignee = consignee;
    }

    public DynamicData consignee(Consignee consignee) {
        this.setConsignee(consignee);
        return this;
    }

    public Report getReport() {
        return this.report;
    }

    public void setReport(Report report) {
        if (this.report != null) {
            this.report.setDynamicData(null);
        }
        if (report != null) {
            report.setDynamicData(this);
        }
        this.report = report;
    }

    public DynamicData report(Report report) {
        this.setReport(report);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DynamicData)) {
            return false;
        }
        return getId() != null && getId().equals(((DynamicData) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DynamicData{" +
            "id=" + getId() +
            ", desc='" + getDesc() + "'" +
            "}";
    }
}
