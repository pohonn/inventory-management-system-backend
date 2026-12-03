package com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.mapper;

import org.springframework.stereotype.Component;

import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity.AddressJpaEntity;
import com.inventory.management.system.inventory_management_system.vendor.domain.Vendor;
import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.entity.VendorJpaEntity;

@Component
public class VendorMapper {

    public Vendor toDomain(VendorJpaEntity vendorJpa) {

        AddressJpaEntity addressJpa = vendorJpa.getAddress();
        Vendor vendor = new Vendor(vendorJpa.getId(), vendorJpa.getName(), vendorJpa.getContact(),
                new Address(addressJpa.getStreet(), addressJpa.getCity(), addressJpa.getProvince()));

        return vendor;
    }

    public VendorJpaEntity toJpaEntity(Vendor vendor) {

        Address address = vendor.getAddress();
        VendorJpaEntity vendorJpa = new VendorJpaEntity(vendor.getId(), vendor.getName(), vendor.getContact(),
                new AddressJpaEntity(address.getStreet(), address.getCity(), address.getProvince()));

        return vendorJpa;
    }
}
