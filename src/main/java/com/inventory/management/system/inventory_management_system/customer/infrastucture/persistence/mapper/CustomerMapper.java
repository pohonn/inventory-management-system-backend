package com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.mapper;

import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.entity.CustomerJpaEntity;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;

@Component
public class CustomerMapper {

    public Customer toDomain(CustomerJpaEntity customerJpaEntity) {

        if (customerJpaEntity != null) {
            AddressJpaEntity addressJpa = customerJpaEntity.getAddress();
            return new Customer(customerJpaEntity.getId(), customerJpaEntity.getName(),
                    customerJpaEntity.getContact(),
                    new Address(addressJpa.getStreet(), addressJpa.getCity(), addressJpa.getProvince()));

        } else {
            return null;
        }
    }

    public CustomerJpaEntity toJpaEntity(Customer customer) {

        if (customer != null) {
            Address address = customer.getAddress();
            return new CustomerJpaEntity(customer.getId(), customer.getName(), customer.getContact(),
                    new AddressJpaEntity(address.getStreet(), address.getCity(), address.getProvince()));

        } else {
            return null;
        }
    }

}
