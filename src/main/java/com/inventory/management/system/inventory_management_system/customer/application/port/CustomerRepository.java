package com.inventory.management.system.inventory_management_system.customer.application.port;

import java.util.Optional;

import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.customer.domain.Customer;

public interface CustomerRepository {

    Optional<Customer> insert(Customer customer);

    void remove(String id);

    Optional<Customer> update(String id, Customer customer);

    Page<Customer> findAll();

    Customer findById(String id);
}
