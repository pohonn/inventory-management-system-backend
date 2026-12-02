package com.inventory.management.system.inventory_management_system.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.CustomerRepositoryAdaptor;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;

@SpringBootTest
public class CustomerRepositoryTest {

    @Autowired
    private CustomerRepositoryAdaptor customerAdaptor;

    @Test
    void insertTest() {

        Customer cust = customerAdaptor.insert(new Customer("A02", "taufiq",
                "044332211",
                new Address("jln xyz", "johor bahru", "johor")))
                .orElse(null);

        Assertions.assertNotNull(cust);
    }

    @Test
    void insertFailTest() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            customerAdaptor.insert(new Customer("A02", "aidil",
                    "044332?11", new Address("jln xyz", "johor bahru", "johor")))
                    .orElse(null);
        });
    }

    @Test
    void updateTestSuccess() {
        Customer customerUpdate = new Customer("A02", "taufiq", "topeklongoi@gmail.com",
                new Address("jln xyz", "johor bahru", "johor"));

        Customer result = customerAdaptor.update(customerUpdate).orElse(null);

        Assertions.assertEquals("topeklongoi@gmail.com", result.getContact());
        Assertions.assertEquals("taufiq", result.getName());
    }

    @Test
    void updateTestIdNotFound() {
        Customer customerUpdate = new Customer("A12", "taufiq", "topeklongoi@gmail.com",
                new Address("jln xyz", "johor bahru", "johor"));

        Customer result = customerAdaptor.update(customerUpdate).orElse(null);

        Assertions.assertNull(result);
    }

}
