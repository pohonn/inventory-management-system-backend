package com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity.WarehouseJpaEntity;

public interface WarehouseJpaRepository extends JpaRepository<WarehouseJpaEntity, String> {

}
