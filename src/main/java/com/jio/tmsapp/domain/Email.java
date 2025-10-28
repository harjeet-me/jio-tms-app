package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Email.
 */
@Entity
@Table(name = "email")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Email implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "userto")
    private String userto;

    @Column(name = "usercc")
    private String usercc;

    @Column(name = "userbcc")
    private String userbcc;

    @Column(name = "subject")
    private String subject;

    @Column(name = "message")
    private String message;

    @Column(name = "multipart")
    private Boolean multipart;

    @Column(name = "html_body")
    private Boolean htmlBody;

    @Lob
    @Column(name = "attachment")
    private byte[] attachment;

    @Column(name = "attachment_content_type")
    private String attachmentContentType;

    @Column(name = "status")
    private String status;

    @Column(name = "created")
    private Instant created;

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
        value = { "dynamicData", "auditInfo", "message", "emails", "discrim", "customer", "trip", "invoice", "driver" },
        allowSetters = true
    )
    private Conversation conversation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Email id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserto() {
        return this.userto;
    }

    public Email userto(String userto) {
        this.setUserto(userto);
        return this;
    }

    public void setUserto(String userto) {
        this.userto = userto;
    }

    public String getUsercc() {
        return this.usercc;
    }

    public Email usercc(String usercc) {
        this.setUsercc(usercc);
        return this;
    }

    public void setUsercc(String usercc) {
        this.usercc = usercc;
    }

    public String getUserbcc() {
        return this.userbcc;
    }

    public Email userbcc(String userbcc) {
        this.setUserbcc(userbcc);
        return this;
    }

    public void setUserbcc(String userbcc) {
        this.userbcc = userbcc;
    }

    public String getSubject() {
        return this.subject;
    }

    public Email subject(String subject) {
        this.setSubject(subject);
        return this;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return this.message;
    }

    public Email message(String message) {
        this.setMessage(message);
        return this;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getMultipart() {
        return this.multipart;
    }

    public Email multipart(Boolean multipart) {
        this.setMultipart(multipart);
        return this;
    }

    public void setMultipart(Boolean multipart) {
        this.multipart = multipart;
    }

    public Boolean getHtmlBody() {
        return this.htmlBody;
    }

    public Email htmlBody(Boolean htmlBody) {
        this.setHtmlBody(htmlBody);
        return this;
    }

    public void setHtmlBody(Boolean htmlBody) {
        this.htmlBody = htmlBody;
    }

    public byte[] getAttachment() {
        return this.attachment;
    }

    public Email attachment(byte[] attachment) {
        this.setAttachment(attachment);
        return this;
    }

    public void setAttachment(byte[] attachment) {
        this.attachment = attachment;
    }

    public String getAttachmentContentType() {
        return this.attachmentContentType;
    }

    public Email attachmentContentType(String attachmentContentType) {
        this.attachmentContentType = attachmentContentType;
        return this;
    }

    public void setAttachmentContentType(String attachmentContentType) {
        this.attachmentContentType = attachmentContentType;
    }

    public String getStatus() {
        return this.status;
    }

    public Email status(String status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreated() {
        return this.created;
    }

    public Email created(Instant created) {
        this.setCreated(created);
        return this;
    }

    public void setCreated(Instant created) {
        this.created = created;
    }

    public DynamicData getDynamicData() {
        return this.dynamicData;
    }

    public void setDynamicData(DynamicData dynamicData) {
        this.dynamicData = dynamicData;
    }

    public Email dynamicData(DynamicData dynamicData) {
        this.setDynamicData(dynamicData);
        return this;
    }

    public FileEnvelope getFiles() {
        return this.files;
    }

    public void setFiles(FileEnvelope fileEnvelope) {
        this.files = fileEnvelope;
    }

    public Email files(FileEnvelope fileEnvelope) {
        this.setFiles(fileEnvelope);
        return this;
    }

    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public void setAuditInfo(AuditInfo auditInfo) {
        this.auditInfo = auditInfo;
    }

    public Email auditInfo(AuditInfo auditInfo) {
        this.setAuditInfo(auditInfo);
        return this;
    }

    public Discrim getDiscrim() {
        return this.discrim;
    }

    public void setDiscrim(Discrim discrim) {
        this.discrim = discrim;
    }

    public Email discrim(Discrim discrim) {
        this.setDiscrim(discrim);
        return this;
    }

    public Conversation getConversation() {
        return this.conversation;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public Email conversation(Conversation conversation) {
        this.setConversation(conversation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Email)) {
            return false;
        }
        return getId() != null && getId().equals(((Email) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Email{" +
            "id=" + getId() +
            ", userto='" + getUserto() + "'" +
            ", usercc='" + getUsercc() + "'" +
            ", userbcc='" + getUserbcc() + "'" +
            ", subject='" + getSubject() + "'" +
            ", message='" + getMessage() + "'" +
            ", multipart='" + getMultipart() + "'" +
            ", htmlBody='" + getHtmlBody() + "'" +
            ", attachment='" + getAttachment() + "'" +
            ", attachmentContentType='" + getAttachmentContentType() + "'" +
            ", status='" + getStatus() + "'" +
            ", created='" + getCreated() + "'" +
            "}";
    }
}
