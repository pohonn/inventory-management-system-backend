package com.inventory.management.system.inventory_management_system.employee.application.port;

import java.util.Optional;

import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.employee.domain.Employee;

public interface EmployeeRepository {

    Optional<Employee> insert(Employee employee);

    void remove(String id);

    Optional<Employee> update(Employee employee);

    Optional<Employee> findById(String id);

    Page<Employee> findAllByWorkingAt(String warehouseId);

}
