package com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.management.system.inventory_management_system.employee.application.port.EmployeeRepository;
import com.inventory.management.system.inventory_management_system.employee.domain.Employee;
import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.entity.EmployeeJpaEntity;
import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.mapper.EmployeeMapper;
import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.repository.EmployeeJpaRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmployeeRepositoryAdaptor implements EmployeeRepository {

    private final EmployeeJpaRepository employeeJpa;
    private final EmployeeMapper employeeMapper;

    private final static Integer PAGE_NUMBER = 0;
    private final static Integer PAGE_SIZE = 10;

    @Override
    @Transactional
    public Optional<Employee> insert(Employee employee) {

        EmployeeJpaEntity jpaEntity = employeeMapper.toJpaEntity(employee);
        EmployeeJpaEntity save = employeeJpa.save(jpaEntity);

        return Optional.of(employeeMapper.toDomain(save));
    }

    @Override
    @Transactional
    public void remove(String id) {

        EmployeeJpaEntity exist = employeeJpa.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "cant delete id : " + id + " because it dont found"));

        employeeJpa.delete(exist);
    }

    @Override
    @Transactional
    public Optional<Employee> update(Employee employee) {

        EmployeeJpaEntity exist = employeeJpa.findById(employee.getId()).orElse(null);

        if (exist != null) {
            EmployeeJpaEntity jpaEntity = employeeMapper.toJpaEntity(employee);
            EmployeeJpaEntity save = employeeJpa.save(jpaEntity);

            return Optional.of(employeeMapper.toDomain(save));

        } else {
            return Optional.empty();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Employee> findById(String id) {

        EmployeeJpaEntity exist = employeeJpa.findById(id)
                .orElseThrow(() -> new RuntimeException("id :" + id + " doesnt found"));
        return Optional.of(employeeMapper.toDomain(exist));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Employee> findAllByWorkingAt(String warehouseId) {

        PageRequest paging = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Employee> employee = employeeJpa.findAllByWorkingAt(warehouseId, paging)
                .map(employeeMapper::toDomain);

        return employee;
    }

}
