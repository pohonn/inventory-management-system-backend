package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence;

import java.util.Optional;

import org.springframework.data.domain.Page;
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

    @Override
    public Optional<Customer> insert(Customer customer) {

        CustomerJpaEntity jpaEntity = customerMapper.toJpaEntity(customer);

        CustomerJpaEntity save = customerJpaRepository.save(jpaEntity);

        return Optional.of(customerMapper.toDomain(save));
    }

    @Override
    public void remove(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'remove'");
    }

    @Override
    public Optional<Customer> update(String id, Customer customer) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public Page<Customer> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Customer findById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}
