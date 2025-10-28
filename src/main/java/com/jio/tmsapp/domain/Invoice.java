package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jio.tmsapp.domain.enumeration.CURRENCY;
import com.jio.tmsapp.domain.enumeration.InvoiceStatus;
import com.jio.tmsapp.domain.enumeration.InvoiveRef;
import com.jio.tmsapp.domain.enumeration.TaxType;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Invoice.
 */
@Entity
@Table(name = "invoice")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "order_no")
    private String orderNo;

    @Column(name = "invoice_no")
    private String invoiceNo;

    @Column(name = "tax_rate")
    private Double taxRate;

    @Enumerated(EnumType.STRING)
    @Column(name = "tax_type")
    private TaxType taxType;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency")
    private CURRENCY currency;

    @Column(name = "invoice_tax_total")
    private Double invoiceTaxTotal;

    @Column(name = "invoice_sub_total")
    private Double invoiceSubTotal;

    @Column(name = "invoice_total")
    private Double invoiceTotal;

    @Column(name = "invoice_date")
    private LocalDate invoiceDate;

    @Column(name = "invoice_paid_date")
    private LocalDate invoicePaidDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "ref_option_1")
    private InvoiveRef refOption1;

    @Column(name = "ref_value_1")
    private String refValue1;

    @Enumerated(EnumType.STRING)
    @Column(name = "ref_option_2")
    private InvoiveRef refOption2;

    @Column(name = "ref_value_2")
    private String refValue2;

    @Enumerated(EnumType.STRING)
    @Column(name = "ref_option_3")
    private InvoiveRef refOption3;

    @Column(name = "ref_value_3")
    private String refValue3;

    @Column(name = "pay_ref_no")
    private String payRefNo;

    @Column(name = "invoice_due_date")
    private LocalDate invoiceDueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private InvoiceStatus status;

    @Lob
    @Column(name = "invoice_pdf")
    private byte[] invoicePdf;

    @Column(name = "invoice_pdf_content_type")
    private String invoicePdfContentType;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "customer_info")
    private String customerInfo;

    @Column(name = "payterm")
    private String payterm;

    @Column(name = "balance")
    private Double balance;

    @Column(name = "advance")
    private Double advance;

    @Column(name = "discount")
    private Double discount;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "invoice")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "discrim", "invoice" }, allowSetters = true)
    private Set<InvoiceItem> invoiceItems = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "invoice")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "invoice" }, allowSetters = true)
    private Set<InvoiceHistory> invoiceHistories = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Discrim discrim;

    @ManyToOne(fetch = FetchType.LAZY)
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
    private Trip trip;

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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "invoices")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "invoices" }, allowSetters = true)
    private Set<InvoiceReport> invoiceReports = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Invoice id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public Invoice orderNo(String orderNo) {
        this.setOrderNo(orderNo);
        return this;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getInvoiceNo() {
        return this.invoiceNo;
    }

    public Invoice invoiceNo(String invoiceNo) {
        this.setInvoiceNo(invoiceNo);
        return this;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Double getTaxRate() {
        return this.taxRate;
    }

    public Invoice taxRate(Double taxRate) {
        this.setTaxRate(taxRate);
        return this;
    }

    public void setTaxRate(Double taxRate) {
        this.taxRate = taxRate;
    }

    public TaxType getTaxType() {
        return this.taxType;
    }

    public Invoice taxType(TaxType taxType) {
        this.setTaxType(taxType);
        return this;
    }

    public void setTaxType(TaxType taxType) {
        this.taxType = taxType;
    }

    public CURRENCY getCurrency() {
        return this.currency;
    }

    public Invoice currency(CURRENCY currency) {
        this.setCurrency(currency);
        return this;
    }

    public void setCurrency(CURRENCY currency) {
        this.currency = currency;
    }

    public Double getInvoiceTaxTotal() {
        return this.invoiceTaxTotal;
    }

    public Invoice invoiceTaxTotal(Double invoiceTaxTotal) {
        this.setInvoiceTaxTotal(invoiceTaxTotal);
        return this;
    }

    public void setInvoiceTaxTotal(Double invoiceTaxTotal) {
        this.invoiceTaxTotal = invoiceTaxTotal;
    }

    public Double getInvoiceSubTotal() {
        return this.invoiceSubTotal;
    }

    public Invoice invoiceSubTotal(Double invoiceSubTotal) {
        this.setInvoiceSubTotal(invoiceSubTotal);
        return this;
    }

    public void setInvoiceSubTotal(Double invoiceSubTotal) {
        this.invoiceSubTotal = invoiceSubTotal;
    }

    public Double getInvoiceTotal() {
        return this.invoiceTotal;
    }

    public Invoice invoiceTotal(Double invoiceTotal) {
        this.setInvoiceTotal(invoiceTotal);
        return this;
    }

    public void setInvoiceTotal(Double invoiceTotal) {
        this.invoiceTotal = invoiceTotal;
    }

    public LocalDate getInvoiceDate() {
        return this.invoiceDate;
    }

    public Invoice invoiceDate(LocalDate invoiceDate) {
        this.setInvoiceDate(invoiceDate);
        return this;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public LocalDate getInvoicePaidDate() {
        return this.invoicePaidDate;
    }

    public Invoice invoicePaidDate(LocalDate invoicePaidDate) {
        this.setInvoicePaidDate(invoicePaidDate);
        return this;
    }

    public void setInvoicePaidDate(LocalDate invoicePaidDate) {
        this.invoicePaidDate = invoicePaidDate;
    }

    public InvoiveRef getRefOption1() {
        return this.refOption1;
    }

    public Invoice refOption1(InvoiveRef refOption1) {
        this.setRefOption1(refOption1);
        return this;
    }

    public void setRefOption1(InvoiveRef refOption1) {
        this.refOption1 = refOption1;
    }

    public String getRefValue1() {
        return this.refValue1;
    }

    public Invoice refValue1(String refValue1) {
        this.setRefValue1(refValue1);
        return this;
    }

    public void setRefValue1(String refValue1) {
        this.refValue1 = refValue1;
    }

    public InvoiveRef getRefOption2() {
        return this.refOption2;
    }

    public Invoice refOption2(InvoiveRef refOption2) {
        this.setRefOption2(refOption2);
        return this;
    }

    public void setRefOption2(InvoiveRef refOption2) {
        this.refOption2 = refOption2;
    }

    public String getRefValue2() {
        return this.refValue2;
    }

    public Invoice refValue2(String refValue2) {
        this.setRefValue2(refValue2);
        return this;
    }

    public void setRefValue2(String refValue2) {
        this.refValue2 = refValue2;
    }

    public InvoiveRef getRefOption3() {
        return this.refOption3;
    }

    public Invoice refOption3(InvoiveRef refOption3) {
        this.setRefOption3(refOption3);
        return this;
    }

    public void setRefOption3(InvoiveRef refOption3) {
        this.refOption3 = refOption3;
    }

    public String getRefValue3() {
        return this.refValue3;
    }

    public Invoice refValue3(String refValue3) {
        this.setRefValue3(refValue3);
        return this;
    }

    public void setRefValue3(String refValue3) {
        this.refValue3 = refValue3;
    }

    public String getPayRefNo() {
        return this.payRefNo;
    }

    public Invoice payRefNo(String payRefNo) {
        this.setPayRefNo(payRefNo);
        return this;
    }

    public void setPayRefNo(String payRefNo) {
        this.payRefNo = payRefNo;
    }

    public LocalDate getInvoiceDueDate() {
        return this.invoiceDueDate;
    }

    public Invoice invoiceDueDate(LocalDate invoiceDueDate) {
        this.setInvoiceDueDate(invoiceDueDate);
        return this;
    }

    public void setInvoiceDueDate(LocalDate invoiceDueDate) {
        this.invoiceDueDate = invoiceDueDate;
    }

    public InvoiceStatus getStatus() {
        return this.status;
    }

    public Invoice status(InvoiceStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    }

    public byte[] getInvoicePdf() {
        return this.invoicePdf;
    }

    public Invoice invoicePdf(byte[] invoicePdf) {
        this.setInvoicePdf(invoicePdf);
        return this;
    }

    public void setInvoicePdf(byte[] invoicePdf) {
        this.invoicePdf = invoicePdf;
    }

    public String getInvoicePdfContentType() {
        return this.invoicePdfContentType;
    }

    public Invoice invoicePdfContentType(String invoicePdfContentType) {
        this.invoicePdfContentType = invoicePdfContentType;
        return this;
    }

    public void setInvoicePdfContentType(String invoicePdfContentType) {
        this.invoicePdfContentType = invoicePdfContentType;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public Invoice remarks(String remarks) {
        this.setRemarks(remarks);
        return this;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getCustomerInfo() {
        return this.customerInfo;
    }

    public Invoice customerInfo(String customerInfo) {
        this.setCustomerInfo(customerInfo);
        return this;
    }

    public void setCustomerInfo(String customerInfo) {
        this.customerInfo = customerInfo;
    }

    public String getPayterm() {
        return this.payterm;
    }

    public Invoice payterm(String payterm) {
        this.setPayterm(payterm);
        return this;
    }

    public void setPayterm(String payterm) {
        this.payterm = payterm;
    }

    public Double getBalance() {
        return this.balance;
    }

    public Invoice balance(Double balance) {
        this.setBalance(balance);
        return this;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getAdvance() {
        return this.advance;
    }

    public Invoice advance(Double advance) {
        this.setAdvance(advance);
        return this;
    }

    public void setAdvance(Double advance) {
        this.advance = advance;
    }

    public Double getDiscount() {
        return this.discount;
    }

    public Invoice discount(Double discount) {
        this.setDiscount(discount);
        return this;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Invoice dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Invoice auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public Invoice conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    public FileEnvelope getFiles() {
        return this.files;
    }

    public void setFiles(FileEnvelope fileEnvelope) {
        this.files = fileEnvelope;
    }

    public Invoice files(FileEnvelope fileEnvelope) {
        this.setFiles(fileEnvelope);
        return this;
    }

    public Set<InvoiceItem> getInvoiceItems() {
        return this.invoiceItems;
    }

    public void setInvoiceItems(Set<InvoiceItem> invoiceItems) {
        if (this.invoiceItems != null) {
            this.invoiceItems.forEach(i -> i.setInvoice(null));
        }
        if (invoiceItems != null) {
            invoiceItems.forEach(i -> i.setInvoice(this));
        }
        this.invoiceItems = invoiceItems;
    }

    public Invoice invoiceItems(Set<InvoiceItem> invoiceItems) {
        this.setInvoiceItems(invoiceItems);
        return this;
    }

    public Invoice addInvoiceItem(InvoiceItem invoiceItem) {
        this.invoiceItems.add(invoiceItem);
        invoiceItem.setInvoice(this);
        return this;
    }

    public Invoice removeInvoiceItem(InvoiceItem invoiceItem) {
        this.invoiceItems.remove(invoiceItem);
        invoiceItem.setInvoice(null);
        return this;
    }

    public Set<InvoiceHistory> getInvoiceHistories() {
        return this.invoiceHistories;
    }

    public void setInvoiceHistories(Set<InvoiceHistory> invoiceHistories) {
        if (this.invoiceHistories != null) {
            this.invoiceHistories.forEach(i -> i.setInvoice(null));
        }
        if (invoiceHistories != null) {
            invoiceHistories.forEach(i -> i.setInvoice(this));
        }
        this.invoiceHistories = invoiceHistories;
    }

    public Invoice invoiceHistories(Set<InvoiceHistory> invoiceHistories) {
        this.setInvoiceHistories(invoiceHistories);
        return this;
    }

    public Invoice addInvoiceHistory(InvoiceHistory invoiceHistory) {
        this.invoiceHistories.add(invoiceHistory);
        invoiceHistory.setInvoice(this);
        return this;
    }

    public Invoice removeInvoiceHistory(InvoiceHistory invoiceHistory) {
        this.invoiceHistories.remove(invoiceHistory);
        invoiceHistory.setInvoice(null);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Invoice discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Trip getTrip() {
        return this.trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public Invoice trip(Trip trip) {
        this.setTrip(trip);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Invoice customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Set<InvoiceReport> getInvoiceReports() {
        return this.invoiceReports;
    }

    public void setInvoiceReports(Set<InvoiceReport> invoiceReports) {
        if (this.invoiceReports != null) {
            this.invoiceReports.forEach(i -> i.removeInvoice(this));
        }
        if (invoiceReports != null) {
            invoiceReports.forEach(i -> i.addInvoice(this));
        }
        this.invoiceReports = invoiceReports;
    }

    public Invoice invoiceReports(Set<InvoiceReport> invoiceReports) {
        this.setInvoiceReports(invoiceReports);
        return this;
    }

    public Invoice addInvoiceReport(InvoiceReport invoiceReport) {
        this.invoiceReports.add(invoiceReport);
        invoiceReport.getInvoices().add(this);
        return this;
    }

    public Invoice removeInvoiceReport(InvoiceReport invoiceReport) {
        this.invoiceReports.remove(invoiceReport);
        invoiceReport.getInvoices().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Invoice)) {
            return false;
        }
        return getId() != null && getId().equals(((Invoice) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Invoice{" +
            "id=" + getId() +
            ", orderNo='" + getOrderNo() + "'" +
            ", invoiceNo='" + getInvoiceNo() + "'" +
            ", taxRate=" + getTaxRate() +
            ", taxType='" + getTaxType() + "'" +
            ", currency='" + getCurrency() + "'" +
            ", invoiceTaxTotal=" + getInvoiceTaxTotal() +
            ", invoiceSubTotal=" + getInvoiceSubTotal() +
            ", invoiceTotal=" + getInvoiceTotal() +
            ", invoiceDate='" + getInvoiceDate() + "'" +
            ", invoicePaidDate='" + getInvoicePaidDate() + "'" +
            ", refOption1='" + getRefOption1() + "'" +
            ", refValue1='" + getRefValue1() + "'" +
            ", refOption2='" + getRefOption2() + "'" +
            ", refValue2='" + getRefValue2() + "'" +
            ", refOption3='" + getRefOption3() + "'" +
            ", refValue3='" + getRefValue3() + "'" +
            ", payRefNo='" + getPayRefNo() + "'" +
            ", invoiceDueDate='" + getInvoiceDueDate() + "'" +
            ", status='" + getStatus() + "'" +
            ", invoicePdf='" + getInvoicePdf() + "'" +
            ", invoicePdfContentType='" + getInvoicePdfContentType() + "'" +
            ", remarks='" + getRemarks() + "'" +
            ", customerInfo='" + getCustomerInfo() + "'" +
            ", payterm='" + getPayterm() + "'" +
            ", balance=" + getBalance() +
            ", advance=" + getAdvance() +
            ", discount=" + getDiscount() +
            "}";
    }
}
