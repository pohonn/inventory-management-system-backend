package com.inventory.management.system.inventory_management_system.product.infrastucture.persistence;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.management.system.inventory_management_system.product.application.port.ProductRepository;
import com.inventory.management.system.inventory_management_system.product.domain.Category;
import com.inventory.management.system.inventory_management_system.product.domain.Product;
import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.entity.ProductJpaEntity;
import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.mapper.ProductMapper;
import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.repository.ProductJpaRepository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductRepositoryAdaptor implements ProductRepository {

    private final ProductMapper productMapper;
    private final ProductJpaRepository productJpaRepository;

    private final static Integer PAGE_NUMBER = 0;
    private final static Integer PAGE_SIZE = 10;

    @Override
    @Transactional
    public Optional<Product> insert(Product product) {

        ProductJpaEntity jpaEntity = productMapper.toJpaEntity(product);
        ProductJpaEntity save = productJpaRepository.save(jpaEntity);

        return Optional.of(productMapper.toDomain(save));
    }

    @Override
    @Transactional
    public void remove(String id) {

        ProductJpaEntity jpaEntity = productJpaRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("cant  delete id : " + id + " because it doesnt found"));

        productJpaRepository.delete(jpaEntity);
    }

    @Override
    @Transactional
    public Optional<Product> update(Product product) {

        ProductJpaEntity exist = productJpaRepository.findById(product.getCode())
                .orElse(null);

        if (exist != null) {

            ProductJpaEntity jpaEntity = productMapper.toJpaEntity(product);
            ProductJpaEntity save = productJpaRepository.save(jpaEntity);

            return Optional.of(productMapper.toDomain(save));

        } else {
            return Optional.empty();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> findAllByCategory(Category productCategory) {

        PageRequest paging = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Product> product = productJpaRepository.findAllByCategory(productCategory, paging)
                .map(productMapper::toDomain);

        return product;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> searchByCodeOrName(String keyword) {

        Specification<ProductJpaEntity> searchKeyword = this.searchKeyword(keyword);
        PageRequest paging = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);

        Page<Product> products = productJpaRepository.findAll(searchKeyword, paging).map(productMapper::toDomain);

        return products;
    }

    private Specification<ProductJpaEntity> searchKeyword(String keyword) {

        return new Specification<ProductJpaEntity>() {
            @Override
            public Predicate toPredicate(
                    Root<ProductJpaEntity> root,
                    CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {

                Predicate searchCode = criteriaBuilder.equal(root.get("code"), keyword);
                Predicate searchName = criteriaBuilder.like(root.get("name"), "%" + keyword + "%");

                return criteriaBuilder.or(searchCode, searchName);
            }
        };
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> findAll() {

        PageRequest paging = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Product> products = productJpaRepository.findAll(paging).map(productMapper::toDomain);

        return products;
    }

}
