package com.inventory.management.system.inventory_management_system.warehouse.domain;

import java.util.List;

import com.inventory.management.system.inventory_management_system.employee.domain.Employee;
import com.inventory.management.system.inventory_management_system.inventory.domain.Inventory;
import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;

public class Warehouse {

    private String id;
    private String name;
    private String contact;
    private Address address;
    private List<Inventory> inventories;
    private List<Employee> employees;

    public Warehouse(String id, String name, String contact, Address address) {
        this.setId(id);
        this.setName(name);
        this.setContact(contact);
        this.setAddress(address);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isBlank()) {
            throw new IllegalArgumentException("id attribute in warehouse cant be null or blank");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("name attribute in warehouse cant be null or blank");
        }
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact == null || contact.trim().isBlank()) {
            throw new IllegalArgumentException("contact attribute in warehouse cant be null or blank");
        }
        this.contact = contact;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("address attribute in warehouse cant be null");
        }
        this.address = address;
    }

    public List<Inventory> getInventories() {
        return inventories;
    }

    public void setInventories(List<Inventory> inventories) {
        if (inventories == null) {
            throw new IllegalArgumentException("inventories in warehouse cant be null");
        }
        this.inventories = inventories;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        if (employees == null) {
            throw new IllegalArgumentException("employee in warehouse cant be null");
        }
        this.employees = employees;
    }

}
