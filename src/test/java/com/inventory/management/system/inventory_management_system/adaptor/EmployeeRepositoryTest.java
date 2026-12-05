package com.inventory.management.system.inventory_management_system.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.employee.domain.Employee;
import com.inventory.management.system.inventory_management_system.employee.domain.EmployeeRole;
import com.inventory.management.system.inventory_management_system.employee.infrastructure.persistence.EmployeeRepositoryAdaptor;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;
import com.inventory.management.system.inventory_management_system.warehouse.infrastucture.persistence.WarehouseRepositoryAdaptor;

@SpringBootTest
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepositoryAdaptor employeeAdaptor;

    @Autowired
    private WarehouseRepositoryAdaptor warehouseAdaptor;

    @Test
    void insertTestSuccess() {

        Warehouse warehouseId = warehouseAdaptor.findById("W01").orElse(null);
        Employee employee = new Employee("E01", "Irfan", EmployeeRole.STAFF, "ipan@gmainl.com",
                "ipan321", new Address("jln FGH", "Johor Bahru", "Johor"),
                "ipan@gmail.com", warehouseId);
        Employee insert = employeeAdaptor.insert(employee).orElse(null);

        Assertions.assertNotNull(insert);
    }

    @Test
    void insertTestFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Warehouse warehouseId = warehouseAdaptor.findById("W01").orElse(null);
            Employee employee = new Employee("E21", "Test", EmployeeRole.STAFF, "011&24455",
                    "rasya321", new Address("jln FGH", "Johor Bahru", "Johor"),
                    "taufiq@gmail.com", warehouseId);

            employeeAdaptor.insert(employee).orElse(null);
        });
    }

    @Test
    void findAllByWworkingAtSuccess() {
        Page<Employee> result = employeeAdaptor.findAllByWorkingAt("W01");
        result.getContent().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void findAllByWworkingAtEmpty() {
        Page<Employee> result = employeeAdaptor.findAllByWorkingAt("W11");
        Assertions.assertEquals(0, result.getTotalElements());
    }

    @Test
    void updateSuccess() {
        Warehouse warehouseId = warehouseAdaptor.findById("W01").orElse(null);
        Employee employee = new Employee("E01", "Rasya", EmployeeRole.SUPERVISOR,
                "rasyalongoi@gmainl.com", "rasya321",
                new Address("jln FGH", "Johor Bahru", "Johor"),
                "011224433", warehouseId);

        Employee orElse = employeeAdaptor.update(employee).orElse(null);
        Assertions.assertNotNull(orElse);
        Assertions.assertEquals(employee.getEmail(), orElse.getEmail());
    }

    @Test
    void updateFail() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Warehouse warehouseId = warehouseAdaptor.findById("W01").orElse(null);
            Employee employee = new Employee("E01", "Rasya", EmployeeRole.SUPERVISOR,
                    "rasyalongo@gmail.com", "rasya321",
                    new Address("jln FGH", "Johor Bahru", "Johor"),
                    "01122(433", warehouseId);

            employeeAdaptor.update(employee).orElse(null);
        });
    }

    @Test
    void removeTestSuccess() {
        employeeAdaptor.remove("E01");
    }

    @Test
    void removeTestFail() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            employeeAdaptor.remove("E01");
        });
    }

    @Test
    void findAllByIdSuccess() {
        Employee orElse = employeeAdaptor.findById("E02").orElse(null);
        Assertions.assertNotNull(orElse);
    }

    @Test
    void findByIdFail() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            employeeAdaptor.findById("E12");
        });
    }
}
