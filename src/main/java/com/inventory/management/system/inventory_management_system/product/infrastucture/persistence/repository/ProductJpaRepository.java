package com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.inventory.management.system.inventory_management_system.product.domain.Category;
import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.entity.ProductJpaEntity;

public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, String>,
        JpaSpecificationExecutor<ProductJpaEntity> {

    Page<ProductJpaEntity> findAllByCategory(Category productCategory, Pageable paging);

}
