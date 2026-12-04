package com.inventory.management.system.inventory_management_system.product.application.port;

import java.util.Optional;

import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.product.domain.Category;
import com.inventory.management.system.inventory_management_system.product.domain.Product;

public interface ProductRepository {

    Optional<Product> insert(Product product);

    void remove(String id);

    Optional<Product> update(Product product);

    Page<Product> findAllByCategory(Category productCategory);

    Page<Product> searchByCodeOrName(String keyword);

    Page<Product> findAll();
}
