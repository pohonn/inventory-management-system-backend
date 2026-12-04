package com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.mapper;

import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.product.domain.Product;
import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.entity.ProductJpaEntity;

@Component
public class ProductMapper {

    public Product toDomain(ProductJpaEntity productJpa) {
        Product product = new Product(productJpa.getCode(), productJpa.getName(), productJpa.getExpiredDate(),
                productJpa.getSellingPrice(), productJpa.getPurchasePrice(), productJpa.getCategory());

        return product;
    }

    public ProductJpaEntity toJpaEntity(Product product) {

        ProductJpaEntity productJpa = new ProductJpaEntity(product.getCode(), product.getName(),
                product.getExpiredDate(), product.getSellingPrice(),
                product.getPurchasePrice(), product.getCategory());

        return productJpa;
    }

}
