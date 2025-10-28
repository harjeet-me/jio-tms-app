package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.PayMode;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Payment.
 */
@Entity
@Table(name = "payment")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Payment implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "invoice_no")
    private String invoiceNo;

    @Column(name = "pay_date")
    private LocalDate payDate;

    @Column(name = "pay_ref_no")
    private String payRefNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode")
    private PayMode mode;

    @Column(name = "ammount")
    private Double ammount;

    @Column(name = "unused_ammount")
    private Double unusedAmmount;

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
    private Customer customer;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Payment id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInvoiceNo() {
        return this.invoiceNo;
    }

    public Payment invoiceNo(String invoiceNo) {
        this.setInvoiceNo(invoiceNo);
        return this;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public LocalDate getPayDate() {
        return this.payDate;
    }

    public Payment payDate(LocalDate payDate) {
        this.setPayDate(payDate);
        return this;
    }

    public void setPayDate(LocalDate payDate) {
        this.payDate = payDate;
    }

    public String getPayRefNo() {
        return this.payRefNo;
    }

    public Payment payRefNo(String payRefNo) {
        this.setPayRefNo(payRefNo);
        return this;
    }

    public void setPayRefNo(String payRefNo) {
        this.payRefNo = payRefNo;
    }

    public PayMode getMode() {
        return this.mode;
    }

    public Payment mode(PayMode mode) {
        this.setMode(mode);
        return this;
    }

    public void setMode(PayMode mode) {
        this.mode = mode;
    }

    public Double getAmmount() {
        return this.ammount;
    }

    public Payment ammount(Double ammount) {
        this.setAmmount(ammount);
        return this;
    }

    public void setAmmount(Double ammount) {
        this.ammount = ammount;
    }

    public Double getUnusedAmmount() {
        return this.unusedAmmount;
    }

    public Payment unusedAmmount(Double unusedAmmount) {
        this.setUnusedAmmount(unusedAmmount);
        return this;
    }

    public void setUnusedAmmount(Double unusedAmmount) {
        this.unusedAmmount = unusedAmmount;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Payment dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Payment auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Payment discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Payment customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Payment)) {
            return false;
        }
        return getId() != null && getId().equals(((Payment) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Payment{" +
            "id=" + getId() +
            ", invoiceNo='" + getInvoiceNo() + "'" +
            ", payDate='" + getPayDate() + "'" +
            ", payRefNo='" + getPayRefNo() + "'" +
            ", mode='" + getMode() + "'" +
            ", ammount=" + getAmmount() +
            ", unusedAmmount=" + getUnusedAmmount() +
            "}";
    }
}
