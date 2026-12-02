package com.inventory.management.system.inventory_management_system.warehouse.application.port;

import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;

public interface WarehouseRepository {

    Warehouse insert(Warehouse warehouse);

    void delete(String id);

    Warehouse update(Warehouse warehouse);

    Page<Warehouse> findAll();

}
