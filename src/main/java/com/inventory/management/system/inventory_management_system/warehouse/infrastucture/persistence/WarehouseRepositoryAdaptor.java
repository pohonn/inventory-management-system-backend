package com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

    private final static Integer PAGE_NUMBER = 0;
    private final static Integer PAGE_SIZE = 5;

    @Override
    public Warehouse insert(Warehouse warehouse) {

        WarehouseJpaEntity jpaEntity = warehouseMapper.toJpaEntity(warehouse);

        WarehouseJpaEntity save = warehouseJpa.save(jpaEntity);

        return warehouseMapper.toDomain(save);
    }

    @Override
    public void delete(String id) {

        WarehouseJpaEntity exist = warehouseJpa.findById(id)
                .orElseThrow(() -> new RuntimeException("cant delete id : " + id + " because that id not found"));

        warehouseJpa.delete(exist);
    }

    @Override
    public Warehouse update(Warehouse warehouse) {

        WarehouseJpaEntity exist = warehouseJpa.findById(warehouse.getId())
                .orElse(null);

        if (exist != null) {

            WarehouseJpaEntity jpaEntity = warehouseMapper.toJpaEntity(warehouse);
            WarehouseJpaEntity save = warehouseJpa.save(jpaEntity);
            return warehouseMapper.toDomain(save);

        } else {
            return null;
        }
    }

    @Override
    public Page<Warehouse> findAll() {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);

        Page<Warehouse> allWarehouse = warehouseJpa.findAll(page).map(warehouseMapper::toDomain);

        return allWarehouse;
    }

}
