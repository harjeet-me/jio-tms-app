package com.jio.tmsapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AccountHistory.
 */
@Entity
@Table(name = "account_history")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AccountHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "enity_name")
    private String enityName;

    @Column(name = "entity_link")
    private String entityLink;

    @Column(name = "action")
    private String action;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AccountHistory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEnityName() {
        return this.enityName;
    }

    public AccountHistory enityName(String enityName) {
        this.setEnityName(enityName);
        return this;
    }

    public void setEnityName(String enityName) {
        this.enityName = enityName;
    }

    public String getEntityLink() {
        return this.entityLink;
    }

    public AccountHistory entityLink(String entityLink) {
        this.setEntityLink(entityLink);
        return this;
    }

    public void setEntityLink(String entityLink) {
        this.entityLink = entityLink;
    }

    public String getAction() {
        return this.action;
    }

    public AccountHistory action(String action) {
        this.setAction(action);
        return this;
    }

    public void setAction(String action) {
        this.action = action;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AccountHistory)) {
            return false;
        }
        return getId() != null && getId().equals(((AccountHistory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccountHistory{" +
            "id=" + getId() +
            ", enityName='" + getEnityName() + "'" +
            ", entityLink='" + getEntityLink() + "'" +
            ", action='" + getAction() + "'" +
            "}";
    }
}
