package com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.entity;

import java.util.List;

import com.inventory.management.system.inventory_management_system.employee.domain.EmployeeRole;
import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;
import com.inventory.management.system.inventory_management_system.transfer.infrastucture.persistence.entity.TransferJpaEntity;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity.WarehouseJpaEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeJpaEntity {

    @Id
    private String id;

    private String name;

    @Enumerated(value = EnumType.STRING)
    private EmployeeRole role;

    private String email;

    private String password;

    private AddressJpaEntity address;

    private String contact;

    @ManyToOne
    @JoinColumn(name = "working_at", referencedColumnName = "id")
    private WarehouseJpaEntity workingAt;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "employee")
    private List<TransferJpaEntity> transfers;
}
