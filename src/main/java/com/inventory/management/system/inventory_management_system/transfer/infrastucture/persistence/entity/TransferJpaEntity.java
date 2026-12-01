package com.inventory.management.system.inventory_management_system.transfer.infrastucture.persistence.entity;

import java.time.LocalDate;
import java.util.List;

import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity.CustomerJpaEntity;
import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.entity.EmployeeJpaEntity;
import com.inventory.management.system.inventory_management_system.transfer.domain.TransferStatus;
import com.inventory.management.system.inventory_management_system.transfer.domain.TransferType;
import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.entity.VendorJpaEntity;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity.WarehouseJpaEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transfer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferJpaEntity {

    @Id
    private String id;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    private LocalDate updatedAT;

    private TransferType type;

    private TransferStatus status;

    private String destination;

    private String departure;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    private CustomerJpaEntity customer;

    @OneToMany(mappedBy = "transfer", fetch = FetchType.EAGER)
    private List<TransferDetailJpaEntity> details;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    private VendorJpaEntity vendor;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    private WarehouseJpaEntity warehouse;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    private EmployeeJpaEntity employee;

}
