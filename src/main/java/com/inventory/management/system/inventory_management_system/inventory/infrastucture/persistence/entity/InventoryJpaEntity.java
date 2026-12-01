package com.inventory.management.system.inventory_management_system.inventory.infrastucture.persistence.entity;

import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.entity.ProductJpaEntity;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity.WarehouseJpaEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inventory")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryJpaEntity {

    @Id
    private int id;

    @ManyToOne
    @JoinColumn(referencedColumnName = "code")
    private ProductJpaEntity product;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    private WarehouseJpaEntity warehouse;

    private int stock;

}
