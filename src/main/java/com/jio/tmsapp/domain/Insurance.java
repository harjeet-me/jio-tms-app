package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Insurance.
 */
@Entity
@Table(name = "insurance")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Insurance implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "provider_name")
    private String providerName;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Lob
    @Column(name = "policy_document")
    private byte[] policyDocument;

    @Column(name = "policy_document_content_type")
    private String policyDocumentContentType;

    @Column(name = "coverage_statement")
    private String coverageStatement;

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

    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "insurance", "trips", "discrim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "insurance")
    private Equipment equipment;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "addressList", "contactList", "operInsurance", "loadOrders", "discrim" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "operInsurance")
    private Carrier carrier;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Insurance id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProviderName() {
        return this.providerName;
    }

    public Insurance providerName(String providerName) {
        this.setProviderName(providerName);
        return this;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public LocalDate getIssueDate() {
        return this.issueDate;
    }

    public Insurance issueDate(LocalDate issueDate) {
        this.setIssueDate(issueDate);
        return this;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getExpiryDate() {
        return this.expiryDate;
    }

    public Insurance expiryDate(LocalDate expiryDate) {
        this.setExpiryDate(expiryDate);
        return this;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public byte[] getPolicyDocument() {
        return this.policyDocument;
    }

    public Insurance policyDocument(byte[] policyDocument) {
        this.setPolicyDocument(policyDocument);
        return this;
    }

    public void setPolicyDocument(byte[] policyDocument) {
        this.policyDocument = policyDocument;
    }

    public String getPolicyDocumentContentType() {
        return this.policyDocumentContentType;
    }

    public Insurance policyDocumentContentType(String policyDocumentContentType) {
        this.policyDocumentContentType = policyDocumentContentType;
        return this;
    }

    public void setPolicyDocumentContentType(String policyDocumentContentType) {
        this.policyDocumentContentType = policyDocumentContentType;
    }

    public String getCoverageStatement() {
        return this.coverageStatement;
    }

    public Insurance coverageStatement(String coverageStatement) {
        this.setCoverageStatement(coverageStatement);
        return this;
    }

    public void setCoverageStatement(String coverageStatement) {
        this.coverageStatement = coverageStatement;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Insurance dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Insurance auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Insurance discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        if (this.equipment != null) {
            this.equipment.setInsurance(null);
        }
        if (equipment != null) {
            equipment.setInsurance(this);
        }
        this.equipment = equipment;
    }

    public Insurance equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public Carrier getCarrier() {
        return this.carrier;
    }

    public void setCarrier(Carrier carrier) {
        if (this.carrier != null) {
            this.carrier.setOperInsurance(null);
        }
        if (carrier != null) {
            carrier.setOperInsurance(this);
        }
        this.carrier = carrier;
    }

    public Insurance carrier(Carrier carrier) {
        this.setCarrier(carrier);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Insurance)) {
            return false;
        }
        return getId() != null && getId().equals(((Insurance) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Insurance{" +
            "id=" + getId() +
            ", providerName='" + getProviderName() + "'" +
            ", issueDate='" + getIssueDate() + "'" +
            ", expiryDate='" + getExpiryDate() + "'" +
            ", policyDocument='" + getPolicyDocument() + "'" +
            ", policyDocumentContentType='" + getPolicyDocumentContentType() + "'" +
            ", coverageStatement='" + getCoverageStatement() + "'" +
            "}";
    }
}
