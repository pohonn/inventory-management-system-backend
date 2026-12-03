package com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.entity.VendorJpaEntity;

public interface VendorJpaRepository extends JpaRepository<VendorJpaEntity, String>,
        JpaSpecificationExecutor<VendorJpaEntity> {

}
