package com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.entity;

import java.time.LocalDate;
import java.util.List;

import com.inventory.management.system.inventory_management_system.inventory.infrastucture.persistence.entity.InventoryJpaEntity;
import com.inventory.management.system.inventory_management_system.product.domain.Category;
import com.inventory.management.system.inventory_management_system.transfer.infrastucture.persistence.entity.TransferDetailJpaEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
public class ProductJpaEntity {

    @Id
    private String code;

    private String name;

    @Column(name = "expired_date")
    private LocalDate expiredDate;

    @Column(name = "selling_price")
    private double sellingPrice;

    @Column(name = "purchase_price")
    private double purchasePrice;

    @Enumerated(value = EnumType.STRING)
    private Category category;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<TransferDetailJpaEntity> transferDetails;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<InventoryJpaEntity> inventories;

    public ProductJpaEntity(String code, String name, LocalDate expiredDate, double sellingPrice, double purchasePrice,
            Category category) {
        this.code = code;
        this.name = name;
        this.expiredDate = expiredDate;
        this.sellingPrice = sellingPrice;
        this.purchasePrice = purchasePrice;
        this.category = category;
    }

    public ProductJpaEntity() {
    }

}
