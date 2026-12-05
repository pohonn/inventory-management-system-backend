package com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.employee.domain.Employee;
import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.entity.EmployeeJpaEntity;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.mapper.WarehouseMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmployeeMapper {

    private final WarehouseMapper warehouseMapper;

    public Employee toDomain(EmployeeJpaEntity employeeJpa) {

        AddressJpaEntity addressJpa = employeeJpa.getAddress();
        Employee employee = new Employee(employeeJpa.getId(), employeeJpa.getName(), employeeJpa.getRole(),
                employeeJpa.getEmail(), employeeJpa.getPassword(),
                new Address(addressJpa.getStreet(), addressJpa.getCity(), addressJpa.getProvince()),
                employeeJpa.getContact(), warehouseMapper.toDomain(employeeJpa.getWorkingAt()));

        return employee;
    }

    public EmployeeJpaEntity toJpaEntity(Employee employee) {

        Address address = employee.getAddress();
        EmployeeJpaEntity employeeJpa = new EmployeeJpaEntity(employee.getId(), employee.getName(), employee.getRole(),
                employee.getEmail(), employee.getPassword(),
                new AddressJpaEntity(address.getStreet(), address.getCity(), address.getProvince()),
                employee.getContact(), warehouseMapper.toJpaEntity(employee.getWorkingAt()));

        return employeeJpa;
    }
}
