package com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.mapper;

import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity.WarehouseJpaEntity;

@Component
public class WarehouseMapper {

    public Warehouse toDomain(WarehouseJpaEntity warehouseJpa) {

        AddressJpaEntity addressJpa = warehouseJpa.getAddress();
        Warehouse warehouse = new Warehouse(warehouseJpa.getId(), warehouseJpa.getName(),
                warehouseJpa.getContact(), new Address(addressJpa.getStreet(), addressJpa.getCity(),
                        addressJpa.getProvince()));

        return warehouse;
    }

    public WarehouseJpaEntity toJpaEntity(Warehouse warehouse) {

        Address address = warehouse.getAddress();
        WarehouseJpaEntity warehouseJpa = new WarehouseJpaEntity(warehouse.getId(), warehouse.getName(),
                warehouse.getContact(),
                new AddressJpaEntity(address.getStreet(), address.getCity(), address.getProvince()));

        return warehouseJpa;
    }
}
