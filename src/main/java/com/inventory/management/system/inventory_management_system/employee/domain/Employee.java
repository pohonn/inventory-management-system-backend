package com.inventory.management.system.inventory_management_system.employee.domain;

import java.util.List;
import java.util.regex.Pattern;

import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.transfer.domain.Transfer;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;

public class Employee {

    private String id;
    private String name;
    private EmployeeRole role;
    private String email;
    private String password;
    private Address address;
    private String contact;
    private Warehouse workingAt;
    private List<Transfer> transfers;

    private static final Pattern CONTACT_PATTERN = Pattern.compile("^[a-zA-Z0-9@.+\\-\\s]+$");

    public Employee(String id, String name, EmployeeRole role, String email, String password, Address address,
            String contact, Warehouse workingAt) {
        this.setId(id);
        this.setName(name);
        this.setRole(role);
        this.setEmail(email);
        this.setPassword(password);
        this.setAddress(address);
        this.setContact(contact);
        this.setWorkingAt(workingAt);
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("address in employee cant be null");
        }
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact == null || contact.trim().isBlank() || !CONTACT_PATTERN.matcher(contact).matches()) {
            throw new IllegalArgumentException("contact in employee cant be null or blank");
        }
        this.contact = contact;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isBlank()) {
            throw new IllegalArgumentException("id in employee must not be null or blank");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("name in employee must not be null or blank");
        }
        this.name = name;
    }

    public EmployeeRole getRole() {
        return role;
    }

    public void setRole(EmployeeRole role) {
        if (role == null) {
            throw new IllegalArgumentException("role in employee must not be null or blank");
        }
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email == null || email.trim().isBlank() ||
                !email.contains("@")) {
            throw new IllegalArgumentException("role in employee must not be null or blank");
        }

        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Warehouse getWorkingAt() {
        return workingAt;
    }

    public void setWorkingAt(Warehouse workingAt) {
        if (workingAt == null) {
            throw new IllegalArgumentException("warehouse in employee cant be null");
        }
        this.workingAt = workingAt;
    }

    public List<Transfer> getTransfers() {
        return transfers;
    }

    public void setTransfers(List<Transfer> transfers) {
        if (transfers == null) {
            throw new IllegalArgumentException("transfer in employee cant be null");
        }
        this.transfers = transfers;
    }

}
