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

        Warehouse warehouse = new Warehouse("W02", "warehouse surabaya", "warehousesby@gmail.com",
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
}
