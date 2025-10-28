package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.ToggleStatus;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Driver.
 */
@Entity
@Table(name = "driver")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Driver implements Serializable {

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

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private Long phoneNumber;

    @Column(name = "licence_number")
    private String licenceNumber;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "company_joined_on")
    private LocalDate companyJoinedOn;

    @Column(name = "company_left_on")
    private LocalDate companyLeftOn;

    @Lob
    @Column(name = "image")
    private byte[] image;

    @Column(name = "image_content_type")
    private String imageContentType;

    @Lob
    @Column(name = "licence_image")
    private byte[] licenceImage;

    @Column(name = "licence_image_content_type")
    private String licenceImageContentType;

    @Column(name = "remarks")
    private String remarks;

    @Lob
    @Column(name = "contract_doc")
    private byte[] contractDoc;

    @Column(name = "contract_doc_content_type")
    private String contractDocContentType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ToggleStatus status;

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

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "message", "emails", "discrim", "customer", "trip", "invoice", "driver" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private Conversation conversation;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "driver")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "discrim", "trip", "driver", "pickupLocation", "dropLocation" },
        allowSetters = true
    )
    private Set<TripStop> tripStops = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Driver id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompany() {
        return this.company;
    }

    public Driver company(String company) {
        this.setCompany(company);
        return this;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public Driver firstName(String firstName) {
        this.setFirstName(firstName);
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Driver lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public Driver email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhoneNumber() {
        return this.phoneNumber;
    }

    public Driver phoneNumber(Long phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLicenceNumber() {
        return this.licenceNumber;
    }

    public Driver licenceNumber(String licenceNumber) {
        this.setLicenceNumber(licenceNumber);
        return this;
    }

    public void setLicenceNumber(String licenceNumber) {
        this.licenceNumber = licenceNumber;
    }

    public LocalDate getDob() {
        return this.dob;
    }

    public Driver dob(LocalDate dob) {
        this.setDob(dob);
        return this;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public LocalDate getCompanyJoinedOn() {
        return this.companyJoinedOn;
    }

    public Driver companyJoinedOn(LocalDate companyJoinedOn) {
        this.setCompanyJoinedOn(companyJoinedOn);
        return this;
    }

    public void setCompanyJoinedOn(LocalDate companyJoinedOn) {
        this.companyJoinedOn = companyJoinedOn;
    }

    public LocalDate getCompanyLeftOn() {
        return this.companyLeftOn;
    }

    public Driver companyLeftOn(LocalDate companyLeftOn) {
        this.setCompanyLeftOn(companyLeftOn);
        return this;
    }

    public void setCompanyLeftOn(LocalDate companyLeftOn) {
        this.companyLeftOn = companyLeftOn;
    }

    public byte[] getImage() {
        return this.image;
    }

    public Driver image(byte[] image) {
        this.setImage(image);
        return this;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getImageContentType() {
        return this.imageContentType;
    }

    public Driver imageContentType(String imageContentType) {
        this.imageContentType = imageContentType;
        return this;
    }

    public void setImageContentType(String imageContentType) {
        this.imageContentType = imageContentType;
    }

    public byte[] getLicenceImage() {
        return this.licenceImage;
    }

    public Driver licenceImage(byte[] licenceImage) {
        this.setLicenceImage(licenceImage);
        return this;
    }

    public void setLicenceImage(byte[] licenceImage) {
        this.licenceImage = licenceImage;
    }

    public String getLicenceImageContentType() {
        return this.licenceImageContentType;
    }

    public Driver licenceImageContentType(String licenceImageContentType) {
        this.licenceImageContentType = licenceImageContentType;
        return this;
    }

    public void setLicenceImageContentType(String licenceImageContentType) {
        this.licenceImageContentType = licenceImageContentType;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public Driver remarks(String remarks) {
        this.setRemarks(remarks);
        return this;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public byte[] getContractDoc() {
        return this.contractDoc;
    }

    public Driver contractDoc(byte[] contractDoc) {
        this.setContractDoc(contractDoc);
        return this;
    }

    public void setContractDoc(byte[] contractDoc) {
        this.contractDoc = contractDoc;
    }

    public String getContractDocContentType() {
        return this.contractDocContentType;
    }

    public Driver contractDocContentType(String contractDocContentType) {
        this.contractDocContentType = contractDocContentType;
        return this;
    }

    public void setContractDocContentType(String contractDocContentType) {
        this.contractDocContentType = contractDocContentType;
    }

    public ToggleStatus getStatus() {
        return this.status;
    }

    public Driver status(ToggleStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ToggleStatus status) {
        this.status = status;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Driver dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Driver auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public FileEnvelope getFiles() {
        return this.files;
    }

    public void setFiles(FileEnvelope fileEnvelope) {
        this.files = fileEnvelope;
    }

    public Driver files(FileEnvelope fileEnvelope) {
        this.setFiles(fileEnvelope);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public Driver conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    public Set<TripStop> getTripStops() {
        return this.tripStops;
    }

    public void setTripStops(Set<TripStop> tripStops) {
        if (this.tripStops != null) {
            this.tripStops.forEach(i -> i.setDriver(null));
        }
        if (tripStops != null) {
            tripStops.forEach(i -> i.setDriver(this));
        }
        this.tripStops = tripStops;
    }

    public Driver tripStops(Set<TripStop> tripStops) {
        this.setTripStops(tripStops);
        return this;
    }

    public Driver addTripStop(TripStop tripStop) {
        this.tripStops.add(tripStop);
        tripStop.setDriver(this);
        return this;
    }

    public Driver removeTripStop(TripStop tripStop) {
        this.tripStops.remove(tripStop);
        tripStop.setDriver(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Driver discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Driver)) {
            return false;
        }
        return getId() != null && getId().equals(((Driver) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Driver{" +
            "id=" + getId() +
            ", company='" + getCompany() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", email='" + getEmail() + "'" +
            ", phoneNumber=" + getPhoneNumber() +
            ", licenceNumber='" + getLicenceNumber() + "'" +
            ", dob='" + getDob() + "'" +
            ", companyJoinedOn='" + getCompanyJoinedOn() + "'" +
            ", companyLeftOn='" + getCompanyLeftOn() + "'" +
            ", image='" + getImage() + "'" +
            ", imageContentType='" + getImageContentType() + "'" +
            ", licenceImage='" + getLicenceImage() + "'" +
            ", licenceImageContentType='" + getLicenceImageContentType() + "'" +
            ", remarks='" + getRemarks() + "'" +
            ", contractDoc='" + getContractDoc() + "'" +
            ", contractDocContentType='" + getContractDocContentType() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
