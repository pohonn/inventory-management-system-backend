package com.inventory.management.system.inventory_management_system.transfer.infrastucture.persistence.entity;

import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.entity.ProductJpaEntity;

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
@Table(name = "transfer_detail")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferDetailJpaEntity {

    @Id
    private int id;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    private TransferJpaEntity transfer;

    @ManyToOne
    @JoinColumn(referencedColumnName = "code")
    private ProductJpaEntity product;

    private int quantity;

}
