package com.jio.tmsapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AddressList.
 */
@Entity
@Table(name = "address_list")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressList implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "addressList")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "dynamicData", "auditInfo", "trippicks", "tripdrops", "discrim", "addressList" }, allowSetters = true)
    private Set<Location> addresses = new HashSet<>();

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "addressList")
    private Customer customer;

    @JsonIgnoreProperties(
        value = { "dynamicData", "auditInfo", "addressList", "contactList", "operInsurance", "loadOrders", "discrim" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "addressList")
    private Carrier carrier;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AddressList id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Location> getAddresses() {
        return this.addresses;
    }

    public void setAddresses(Set<Location> locations) {
        if (this.addresses != null) {
            this.addresses.forEach(i -> i.setAddressList(null));
        }
        if (locations != null) {
            locations.forEach(i -> i.setAddressList(this));
        }
        this.addresses = locations;
    }

    public AddressList addresses(Set<Location> locations) {
        this.setAddresses(locations);
        return this;
    }

    public AddressList addAddress(Location location) {
        this.addresses.add(location);
        location.setAddressList(this);
        return this;
    }

    public AddressList removeAddress(Location location) {
        this.addresses.remove(location);
        location.setAddressList(null);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.setAddressList(null);
        }
        if (customer != null) {
            customer.setAddressList(this);
        }
        this.customer = customer;
    }

    public AddressList customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Carrier getCarrier() {
        return this.carrier;
    }

    public void setCarrier(Carrier carrier) {
        if (this.carrier != null) {
            this.carrier.setAddressList(null);
        }
        if (carrier != null) {
            carrier.setAddressList(this);
        }
        this.carrier = carrier;
    }

    public AddressList carrier(Carrier carrier) {
        this.setCarrier(carrier);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AddressList)) {
            return false;
        }
        return getId() != null && getId().equals(((AddressList) o).getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressList{" +
            "id=" + getId() +
            "}";
    }
}
