package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.customer.application.port.CustomerRepository;
import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity.CustomerJpaEntity;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.mapper.CustomerMapper;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.repository.CustomerJpaRepository;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;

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
    public Optional<Customer> update(Customer customer) {

        CustomerJpaEntity exist = customerJpaRepository.findById(customer.getId())
                .orElse(null);

        if (exist != null) {

            Address custAddress = customer.getAddress();
            AddressJpaEntity existAddress = exist.getAddress();

            exist.setName(customer.getName());
            exist.setContact(customer.getContact());
            existAddress.setStreet(custAddress.getStreet());
            existAddress.setCity(custAddress.getCity());
            existAddress.setProvince(custAddress.getProvince());

            CustomerJpaEntity save = customerJpaRepository.save(exist);

            return Optional.of(customerMapper.toDomain(save));

        } else {
            return Optional.empty();
        }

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
