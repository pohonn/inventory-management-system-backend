package com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.entity.EmployeeJpaEntity;

public interface EmployeeJpaRepository extends JpaRepository<EmployeeJpaEntity, String> {

    @Query("SELECT e FROM EmployeeJpaEntity e WHERE e.workingAt.id = :warehouseId")
    Page<EmployeeJpaEntity> findAllByWorkingAt(String warehouseId, Pageable pageable);

}
