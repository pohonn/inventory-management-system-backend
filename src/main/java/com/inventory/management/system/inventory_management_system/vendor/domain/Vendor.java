package com.inventory.management.system.inventory_management_system.vendor.domain;

import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.transfer.domain.Transfer;

public class Vendor {

    private String id;
    private String name;
    private String contact;
    private Address address;
    private List<Transfer> transfers;

    private static final Pattern CONTACT_PATTERN = Pattern.compile("^[a-zA-Z0-9@.+\\-\\s]+$");

    public Vendor(String name, String contact, Address address, Transfer transfer) {

        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.setName(name);
        this.setContact(contact);
        this.setAddress(address);
        this.setTransfers(transfers);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.trim().isBlank() || name == null) {
            throw new IllegalArgumentException("name attribute from vendor can't be null or blank");
        }
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact.trim().isBlank() || contact == null || CONTACT_PATTERN.matcher(contact).matches()) {
            throw new IllegalArgumentException(
                    "contact attribute from vendor are invalid. contact can't be null or blank. Format must be valid such email or phone number  ");
        }
        this.contact = contact;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("address attribute from Vendor can't be null");
        }
        this.address = address;
    }

    public List<Transfer> getTransfers() {
        return transfers;
    }

    public void setTransfers(List<Transfer> transfers) {
        if (transfers == null) {
            throw new IllegalArgumentException("transfer in vendor cant be null");
        }
        this.transfers = transfers;
    }

}
