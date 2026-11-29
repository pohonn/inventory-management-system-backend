package com.inventory.management.system.inventory_management_system.transfer.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.inventory.management.system.inventory_management_system.customer.domain.Customer;
import com.inventory.management.system.inventory_management_system.employee.domain.Employee;
import com.inventory.management.system.inventory_management_system.vendor.domain.Vendor;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;

public class Transfer {

    private String id;
    private LocalDate createdAt;
    private LocalDate updatedAT;
    private TransferType type;
    private TransferStatus status;
    private String destination;
    private String departure;
    private Customer customer;
    private List<TransferDetail> details;
    private Vendor vendor;
    private Warehouse warehouse;
    private Employee employee;

    public Transfer(LocalDate createdAt, LocalDate updatedAT, TransferType type, TransferStatus status,
            String destination, String departure, Customer customer, List<TransferDetail> details,
            Vendor vendor, Warehouse warehouse, Employee employee) {

        this.id = "TFR-" + UUID.randomUUID().toString().substring(0, 6);
        this.createdAt = createdAt;
        this.updatedAT = updatedAT;
        this.setType(type);
        this.setStatus(status);
        this.setDestination(destination);
        this.setDeparture(departure);
        this.setDetails(details);
        this.setCustomer(customer);
        this.setVendor(vendor);
        this.setWarehouse(warehouse);
        this.setEmployee(employee);
    }

    public String getId() {
        return id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public LocalDate getUpdatedAT() {
        return updatedAT;
    }

    public TransferType getType() {
        return type;
    }

    public void setType(TransferType type) {
        if (type == null) {
            throw new IllegalArgumentException("type in Transfer cant be null");
        }
        this.type = type;
    }

    public TransferStatus getStatus() {
        return status;
    }

    public void setStatus(TransferStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("type in Transfer cant be null");
        }
        this.status = status;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {

        if (destination == null || destination.trim().isBlank()) {
            throw new IllegalArgumentException("destination attribute from Transfer cant be null or blank");
        }

        this.destination = destination;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        if (departure == null || departure.trim().isBlank()) {
            throw new IllegalArgumentException("destination attribute from Transfer cant be null or blank");
        }
        this.departure = departure;
    }

    public List<TransferDetail> getDetails() {
        return details;
    }

    public void setDetails(List<TransferDetail> details) {
        if (details == null) {
            throw new IllegalArgumentException("details attribute in transfer cant be null");
        }
        this.details = details;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("customer in transfer cant be null");
        }
        this.customer = customer;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        if (vendor == null) {
            throw new IllegalArgumentException("vendor in transfer cant be null");
        }
        this.vendor = vendor;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        if (warehouse == null) {
            throw new IllegalArgumentException("warehouse in transfer cant be null");
        }
        this.warehouse = warehouse;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("employee in transfer cant be null");
        }
        this.employee = employee;
    }
}
