package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A InvoiceReport.
 */
@Entity
@Table(name = "invoice_report")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InvoiceReport implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "customer")
    private Long customer;

    @Column(name = "from_date")
    private LocalDate fromDate;

    @Column(name = "to_date")
    private LocalDate toDate;

    @Column(name = "remarks")
    private String remarks;

    @Lob
    @Column(name = "invoice_report")
    private byte[] invoiceReport;

    @Column(name = "invoice_report_content_type")
    private String invoiceReportContentType;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_invoice_report__invoice",
        joinColumns = @JoinColumn(name = "invoice_report_id"),
        inverseJoinColumns = @JoinColumn(name = "invoice_id")
    )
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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public InvoiceReport id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomer() {
        return this.customer;
    }

    public InvoiceReport customer(Long customer) {
        this.setCustomer(customer);
        return this;
    }

    public void setCustomer(Long customer) {
        this.customer = customer;
    }

    public LocalDate getFromDate() {
        return this.fromDate;
    }

    public InvoiceReport fromDate(LocalDate fromDate) {
        this.setFromDate(fromDate);
        return this;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return this.toDate;
    }

    public InvoiceReport toDate(LocalDate toDate) {
        this.setToDate(toDate);
        return this;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public InvoiceReport remarks(String remarks) {
        this.setRemarks(remarks);
        return this;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public byte[] getInvoiceReport() {
        return this.invoiceReport;
    }

    public InvoiceReport invoiceReport(byte[] invoiceReport) {
        this.setInvoiceReport(invoiceReport);
        return this;
    }

    public void setInvoiceReport(byte[] invoiceReport) {
        this.invoiceReport = invoiceReport;
    }

    public String getInvoiceReportContentType() {
        return this.invoiceReportContentType;
    }

    public InvoiceReport invoiceReportContentType(String invoiceReportContentType) {
        this.invoiceReportContentType = invoiceReportContentType;
        return this;
    }

    public void setInvoiceReportContentType(String invoiceReportContentType) {
        this.invoiceReportContentType = invoiceReportContentType;
    }

    public Set<Invoice> getInvoices() {
        return this.invoices;
    }

    public void setInvoices(Set<Invoice> invoices) {
        this.invoices = invoices;
    }

    public InvoiceReport invoices(Set<Invoice> invoices) {
        this.setInvoices(invoices);
        return this;
    }

    public InvoiceReport addInvoice(Invoice invoice) {
        this.invoices.add(invoice);
        return this;
    }

    public InvoiceReport removeInvoice(Invoice invoice) {
        this.invoices.remove(invoice);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InvoiceReport)) {
            return false;
        }
        return getId() != null && getId().equals(((InvoiceReport) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InvoiceReport{" +
            "id=" + getId() +
            ", customer=" + getCustomer() +
            ", fromDate='" + getFromDate() + "'" +
            ", toDate='" + getToDate() + "'" +
            ", remarks='" + getRemarks() + "'" +
            ", invoiceReport='" + getInvoiceReport() + "'" +
            ", invoiceReportContentType='" + getInvoiceReportContentType() + "'" +
            "}";
    }
}
