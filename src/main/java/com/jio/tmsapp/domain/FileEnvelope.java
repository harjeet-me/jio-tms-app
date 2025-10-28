package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A FileEnvelope.
 */
@Entity
@Table(name = "file_envelope")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FileEnvelope implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "jhi_desc")
    private String desc;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "fileEnvelope")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "fileEnvelope" }, allowSetters = true)
    private Set<FileSystem> fileSystems = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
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
    private Set<FileEnvelope> fileEnvelopes = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    @ManyToOne(fetch = FetchType.LAZY)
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
    private FileEnvelope owner;

    @JsonIgnoreProperties(value = { "dynamicData", "files", "auditInfo", "discrim", "conversation" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "files")
    private Email email;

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "files")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "files")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "files")
    private Invoice invoice;

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "files", "conversation", "tripStops", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "files")
    private Driver driver;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FileEnvelope id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public FileEnvelope name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return this.desc;
    }

    public FileEnvelope desc(String desc) {
        this.setDesc(desc);
        return this;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public FileEnvelope dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public FileEnvelope auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Set<FileSystem> getFileSystems() {
        return this.fileSystems;
    }

    public void setFileSystems(Set<FileSystem> fileSystems) {
        if (this.fileSystems != null) {
            this.fileSystems.forEach(i -> i.setFileEnvelope(null));
        }
        if (fileSystems != null) {
            fileSystems.forEach(i -> i.setFileEnvelope(this));
        }
        this.fileSystems = fileSystems;
    }

    public FileEnvelope fileSystems(Set<FileSystem> fileSystems) {
        this.setFileSystems(fileSystems);
        return this;
    }

    public FileEnvelope addFileSystem(FileSystem fileSystem) {
        this.fileSystems.add(fileSystem);
        fileSystem.setFileEnvelope(this);
        return this;
    }

    public FileEnvelope removeFileSystem(FileSystem fileSystem) {
        this.fileSystems.remove(fileSystem);
        fileSystem.setFileEnvelope(null);
        return this;
    }

    public Set<FileEnvelope> getFileEnvelopes() {
        return this.fileEnvelopes;
    }

    public void setFileEnvelopes(Set<FileEnvelope> fileEnvelopes) {
        if (this.fileEnvelopes != null) {
            this.fileEnvelopes.forEach(i -> i.setOwner(null));
        }
        if (fileEnvelopes != null) {
            fileEnvelopes.forEach(i -> i.setOwner(this));
        }
        this.fileEnvelopes = fileEnvelopes;
    }

    public FileEnvelope fileEnvelopes(Set<FileEnvelope> fileEnvelopes) {
        this.setFileEnvelopes(fileEnvelopes);
        return this;
    }

    public FileEnvelope addFileEnvelope(FileEnvelope fileEnvelope) {
        this.fileEnvelopes.add(fileEnvelope);
        fileEnvelope.setOwner(this);
        return this;
    }

    public FileEnvelope removeFileEnvelope(FileEnvelope fileEnvelope) {
        this.fileEnvelopes.remove(fileEnvelope);
        fileEnvelope.setOwner(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public FileEnvelope discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public FileEnvelope getOwner() {
        return this.owner;
    }

    public void setOwner(FileEnvelope fileEnvelope) {
        this.owner = fileEnvelope;
    }

    public FileEnvelope owner(FileEnvelope fileEnvelope) {
        this.setOwner(fileEnvelope);
        return this;
    }

    public Email getEmail() {
        return this.email;
    }

    public void setEmail(Email email) {
        if (this.email != null) {
            this.email.setFiles(null);
        }
        if (email != null) {
            email.setFiles(this);
        }
        this.email = email;
    }

    public FileEnvelope email(Email email) {
        this.setEmail(email);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.setFiles(null);
        }
        if (customer != null) {
            customer.setFiles(this);
        }
        this.customer = customer;
    }

    public FileEnvelope customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Trip getTrip() {
        return this.trip;
    }

    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.setFiles(null);
        }
        if (trip != null) {
            trip.setFiles(this);
        }
        this.trip = trip;
    }

    public FileEnvelope trip(Trip trip) {
        this.setTrip(trip);
        return this;
    }

    public Invoice getInvoice() {
        return this.invoice;
    }

    public void setInvoice(Invoice invoice) {
        if (this.invoice != null) {
            this.invoice.setFiles(null);
        }
        if (invoice != null) {
            invoice.setFiles(this);
        }
        this.invoice = invoice;
    }

    public FileEnvelope invoice(Invoice invoice) {
        this.setInvoice(invoice);
        return this;
    }

    public Driver getDriver() {
        return this.driver;
    }

    public void setDriver(Driver driver) {
        if (this.driver != null) {
            this.driver.setFiles(null);
        }
        if (driver != null) {
            driver.setFiles(this);
        }
        this.driver = driver;
    }

    public FileEnvelope driver(Driver driver) {
        this.setDriver(driver);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FileEnvelope)) {
            return false;
        }
        return getId() != null && getId().equals(((FileEnvelope) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FileEnvelope{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", desc='" + getDesc() + "'" +
            "}";
    }
}
