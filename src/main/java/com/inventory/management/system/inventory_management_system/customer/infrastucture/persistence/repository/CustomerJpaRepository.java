package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity.CustomerJpaEntity;

public interface CustomerJpaRepository extends JpaRepository<CustomerJpaEntity, String> {

}
