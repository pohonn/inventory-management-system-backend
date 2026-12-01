package com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.entity;

import java.util.List;

import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;
import com.inventory.management.system.inventory_management_system.transfer.infrastucture.persistence.entity.TransferJpaEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vendor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendorJpaEntity {

    @Id
    private String id;

    private String name;

    private String contact;

    private AddressJpaEntity address;

    @OneToMany(mappedBy = "vendor", fetch = FetchType.LAZY)
    private List<TransferJpaEntity> transfers;

}