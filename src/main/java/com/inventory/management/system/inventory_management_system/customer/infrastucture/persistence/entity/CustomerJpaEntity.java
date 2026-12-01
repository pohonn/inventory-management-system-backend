package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity;

import java.util.List;

import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;
import com.inventory.management.system.inventory_management_system.transfer.infrastucture.persistence.entity.TransferJpaEntity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer")
@Getter
@Setter
public class CustomerJpaEntity {

    @Id
    private String id;

    private String name;

    private String contact;

    @Embedded
    private AddressJpaEntity address;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<TransferJpaEntity> transfers;

    public CustomerJpaEntity() {
    }

    public CustomerJpaEntity(String id, String name, String contact, AddressJpaEntity address) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.address = address;
    }
}
