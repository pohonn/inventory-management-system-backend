package com.inventory.management.system.inventory_management_system.vendor.application.port;

import java.util.Optional;

import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.vendor.domain.Vendor;

public interface VendorRepository {

    public Optional<Vendor> insert(Vendor vendor);

    public void remove(String id);

    public Optional<Vendor> update(Vendor vendor);

    public Page<Vendor> searchByIdOrName(String keyword);

}
