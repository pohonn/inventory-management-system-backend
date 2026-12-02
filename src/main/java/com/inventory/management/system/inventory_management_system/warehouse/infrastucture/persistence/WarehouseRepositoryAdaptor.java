package com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.warehouse.application.port.WarehouseRepository;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.entity.WarehouseJpaEntity;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.mapper.WarehouseMapper;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.repository.WarehouseJpaRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WarehouseRepositoryAdaptor implements WarehouseRepository {

    private final WarehouseMapper warehouseMapper;
    private final WarehouseJpaRepository warehouseJpa;

    @Override
    public Warehouse insert(Warehouse warehouse) {

        WarehouseJpaEntity jpaEntity = warehouseMapper.toJpaEntity(warehouse);

        WarehouseJpaEntity save = warehouseJpa.save(jpaEntity);

        return warehouseMapper.toDomain(save);
    }

    @Override
    public void delete(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Warehouse update(Warehouse warehouse) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public Page<Warehouse> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

}
