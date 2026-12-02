package com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity;

import java.util.List;

import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.entity.EmployeeJpaEntity;
import com.inventory.management.system.inventory_management_system.inventory.infrastucture.persistence.entity.InventoryJpaEntity;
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
@Table(name = "warehouse")
@Getter
@Setter
// @NoArgsConstructor
// @AllArgsConstructor
public class WarehouseJpaEntity {

    @Id
    private String id;

    private String name;

    private String contact;

    @Embedded
    private AddressJpaEntity address;

    @OneToMany(mappedBy = "warehouse", fetch = FetchType.LAZY)
    private List<InventoryJpaEntity> inventories;

    @OneToMany(mappedBy = "workingAt", fetch = FetchType.LAZY)
    private List<EmployeeJpaEntity> employees;

    @OneToMany(mappedBy = "warehouse", fetch = FetchType.LAZY)
    private List<TransferJpaEntity> transfers;

    public WarehouseJpaEntity() {
    }

    public WarehouseJpaEntity(String id, String name, String contact, AddressJpaEntity address) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.address = address;
    }
}
