package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity.CustomerJpaEntity;

public interface CustomerJpaRepository extends JpaRepository<CustomerJpaEntity, String> {

    Page<CustomerJpaEntity> findAllByNameLike(String name, Pageable pageable);

}
