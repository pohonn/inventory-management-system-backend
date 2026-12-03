package com.inventory.management.system.inventory_management_system.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.WarehouseRepositoryAdaptor;

@SpringBootTest
public class WarehouseRepositoryTest {

    @Autowired
    private WarehouseRepositoryAdaptor warehouseRepositoryAdaptor;

    @Test
    void insertTestSuccess() {

        Warehouse warehouse = new Warehouse("W03", "warehouse surabaya", "warehousesby@gmail.com",
                new Address("jln Rambutan", "Surabaya", "East Java"));

        Warehouse insert = warehouseRepositoryAdaptor.insert(warehouse);

        Assertions.assertNotNull(insert);
        Assertions.assertEquals("warehouse surabaya", insert.getName());
    }

    @Test
    void insertTestFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            Warehouse warehouse = new Warehouse("W03", "warehouse pku", "099>8766",
                    new Address("jln Rambutan", "Pekanbaru", "Riau"));

            warehouseRepositoryAdaptor.insert(warehouse);
        });

    }

    @Test
    void findAllTest() {
        warehouseRepositoryAdaptor.findAll().getContent()
                .forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void testUpdateSuccess() {

        Warehouse warehoouse = new Warehouse("W02", "warehouse surabaya", "077665544",
                new Address("jln Rambutan", "Surabaya", "East Java"));

        Warehouse update = warehouseRepositoryAdaptor.update(warehoouse);

        Assertions.assertNotNull(update);
        Assertions.assertEquals("077665544", update.getContact());
    }

    @Test
    void testUpdateFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            Warehouse warehoouse = new Warehouse("W02", "", "077665544",
                    new Address("jln Rambutan", "Surabaya", "East Java"));

            warehouseRepositoryAdaptor.update(warehoouse);
        });
    }

    @Test
    void testUpdateIdNotFound() {

        Warehouse warehoouse = new Warehouse("W08", "warehouse surabaya", "077665544",
                new Address("jln Rambutan", "Surabaya", "East Java"));

        Warehouse update = warehouseRepositoryAdaptor.update(warehoouse);

        Assertions.assertNull(update);
    }

    @Test
    void deleteTestSuccess() {
        warehouseRepositoryAdaptor.delete("W03");
    }

    @Test
    void deleteTestFail() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            warehouseRepositoryAdaptor.delete("W03");
        });

    }
}
