package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.customer.application.port.CustomerRepository;
import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity.CustomerJpaEntity;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.mapper.CustomerMapper;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.repository.CustomerJpaRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CustomerRepositoryAdaptor implements CustomerRepository {

    private final CustomerMapper customerMapper;
    private final CustomerJpaRepository customerJpaRepository;

    private static final Integer PAGE_NUMBER = 0;
    private static final Integer PAGE_SIZE = 10;

    // TODO : delete Optional<> because insert never been null

    @Override
    public Optional<Customer> insert(Customer customer) {

        CustomerJpaEntity jpaEntity = customerMapper.toJpaEntity(customer);
        CustomerJpaEntity save = customerJpaRepository.save(jpaEntity);

        return Optional.of(customerMapper.toDomain(save));
    }

    @Override
    public void remove(String id) {

        CustomerJpaEntity customerId = customerJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("cant remove " + id + " because thats id not found"));

        customerJpaRepository.delete(customerId);

    }

    @Override
    public Optional<Customer> update(Customer customer) {

        CustomerJpaEntity exist = customerJpaRepository.findById(customer.getId())
                .orElse(null);

        if (exist != null) {

            CustomerJpaEntity jpaEntity = customerMapper.toJpaEntity(customer);
            CustomerJpaEntity save = customerJpaRepository.save(jpaEntity);

            return Optional.of(customerMapper.toDomain(save));

        } else {
            return Optional.empty();
        }
    }

    @Override
    public Page<Customer> findAllByName(String name) {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Customer> map = customerJpaRepository.findAllByNameLike("%" + name + "%", page)
                .map(customerMapper::toDomain);

        return map;
    }

    @Override
    public Customer findById(String id) {

        CustomerJpaEntity foundCustomer = customerJpaRepository.findById(id).orElse(null);
        return customerMapper.toDomain(foundCustomer);
    }

}
