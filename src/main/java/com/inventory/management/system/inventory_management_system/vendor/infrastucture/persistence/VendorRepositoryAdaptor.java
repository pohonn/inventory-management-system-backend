package com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.management.system.inventory_management_system.vendor.application.port.VendorRepository;
import com.inventory.management.system.inventory_management_system.vendor.domain.Vendor;
import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.entity.VendorJpaEntity;
import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.mapper.VendorMapper;
import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.repository.VendorJpaRepository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import org.springframework.data.jpa.domain.Specification;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class VendorRepositoryAdaptor implements VendorRepository {

    private final VendorMapper vendorMapper;
    private final VendorJpaRepository vendoorJpa;

    private final static Integer PAGE_NUMBER = 0;
    private final static Integer PAGE_SIZE = 5;

    @Override
    @Transactional
    public Optional<Vendor> insert(Vendor vendor) {

        VendorJpaEntity jpaEntity = vendorMapper.toJpaEntity(vendor);

        VendorJpaEntity save = vendoorJpa.save(jpaEntity);

        return Optional.of(vendorMapper.toDomain(save));
    }

    @Override
    @Transactional
    public void remove(String id) {
        VendorJpaEntity exist = vendoorJpa.findById(id).orElseThrow(
                () -> new RuntimeException("cant delete id : " + id + " because it dont found"));

        vendoorJpa.delete(exist);
    }

    @Override
    @Transactional
    public Optional<Vendor> update(Vendor vendor) {

        VendorJpaEntity exist = vendoorJpa.findById(vendor.getId())
                .orElse(null);

        if (exist != null) {

            VendorJpaEntity jpaEntity = vendorMapper.toJpaEntity(vendor);
            VendorJpaEntity save = vendoorJpa.save(jpaEntity);

            return Optional.of(vendorMapper.toDomain(save));

        } else {
            return Optional.empty();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Vendor> searchByIdOrName(String keyword) {

        Specification<VendorJpaEntity> searchByKeyword = searchByKeyword(keyword);
        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);

        Page<Vendor> vendor = vendoorJpa.findAll(searchByKeyword, page)
                .map(vendorMapper::toDomain);

        return vendor;
    }

    private static Specification<VendorJpaEntity> searchByKeyword(String keyword) {
        return new Specification<VendorJpaEntity>() {
            @Override
            public Predicate toPredicate(
                    Root<VendorJpaEntity> root,
                    CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {

                Predicate searchId = criteriaBuilder.equal(root.get("id"), keyword);
                Predicate searchName = criteriaBuilder.like(root.get("name"), "%" + keyword + "%");

                return criteriaBuilder.or(searchId, searchName);
            }
        };
    }

}
