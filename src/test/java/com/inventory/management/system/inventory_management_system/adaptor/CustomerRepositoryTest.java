package com.inventory.management.system.inventory_management_system.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.customer.infrastucture.persistence.CustomerRepositoryAdaptor;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;

@SpringBootTest
public class CustomerRepositoryTest {

    @Autowired
    private CustomerRepositoryAdaptor customerAdaptor;

    @Test
    void insertTest() {

        Customer cust = customerAdaptor.insert(new Customer("A03", "taufiq hebat",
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
        Customer customerUpdate = new Customer("A01", "Khairy", "011223344",
                new Address("jln xyz", "Johor Bahru", "Johor"));

        Customer result = customerAdaptor.update(customerUpdate).orElse(null);

        Assertions.assertEquals("011223344", result.getContact());
        Assertions.assertEquals("jln xyz", result.getAddress().getStreet());
    }

    @Test
    void updateTestIdNotFound() {
        Customer customerUpdate = new Customer("A12", "taufiq", "topeklongoi@gmail.com",
                new Address("jln xyz", "johor bahru", "johor"));

        Customer result = customerAdaptor.update(customerUpdate).orElse(null);

        Assertions.assertNull(result);
    }

    @Test
    void findByNameSuccess() {
        Page<Customer> allByName = customerAdaptor.findAllByName("taufiq");

        allByName.getContent().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void findByIdTestSuccess() {
        Customer byId = customerAdaptor.findById("A01");

        Assertions.assertNotNull(byId);
    }

    @Test
    void findByIdTestNotFound() {
        Customer byId = customerAdaptor.findById("AAA");

        Assertions.assertNull(byId);
    }

    @Test
    void removeTestSuccess() {
        customerAdaptor.remove("A03");
    }

    @Test
    void removeTestFail() {
        Assertions.assertThrows(RuntimeException.class, () -> customerAdaptor.remove("A03"));
    }
}
