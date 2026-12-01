package com.inventory.management.system.inventory_management_system.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.CustomerRepositoryAdaptor;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;

@SpringBootTest
public class CustomerRepository {

    @Autowired
    private CustomerRepositoryAdaptor customerAdaptor;

    @Test
    void insertTest() {

        Customer cust = customerAdaptor.insert(new Customer("A01", "khairy",
                "011223344",
                new Address("jln abc", "johor bahru", "johor")))
                .orElse(null);

        Assertions.assertNotNull(cust);
    }
}
