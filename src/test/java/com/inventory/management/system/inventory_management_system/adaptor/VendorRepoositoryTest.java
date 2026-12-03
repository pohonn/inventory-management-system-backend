package com.inventory.management.system.inventory_management_system.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.shared.domain.model.Address;
import com.inventory.management.system.inventory_management_system.vendor.domain.Vendor;
import com.inventory.management.system.inventory_management_system.vendor.infrastucture.persistence.VendorRepositoryAdaptor;

@SpringBootTest
public class VendorRepoositoryTest {

    @Autowired
    private VendorRepositoryAdaptor vendorRepositoryAdaptor;

    @Test
    void testInsertSuccess() {

        Vendor vendor = new Vendor("V03", "Hakim", "hakim@gmail.com",
                new Address("jln Semangka", "Johor Bahru", "Johor"));

        Vendor insert = vendorRepositoryAdaptor.insert(vendor).orElse(null);

        Assertions.assertNotNull(insert);
        Assertions.assertEquals("Hakim", insert.getName());

    }

    @Test
    void testInsertFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            Vendor vendor = new Vendor("V03", "Rasya", "rasya?@gmail.com",
                    new Address("jln Semangka", "Johor Bahru", "Johor"));

            vendorRepositoryAdaptor.insert(vendor);
        });
    }

    @Test
    void updateTestSuccess() {

        Vendor vendor = new Vendor("V02", "Hakim", "011335577",
                new Address("jln Semangka", "Johor Bahru", "Johor"));

        Vendor resultUpdate = vendorRepositoryAdaptor.update(vendor).orElse(null);

        Assertions.assertNotNull(resultUpdate);
        Assertions.assertEquals("011335577", resultUpdate.getContact());
    }

    @Test
    void updateTestFail() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Vendor vendor = new Vendor("V02", "Hakim", "011335&77",
                    new Address("jln Semangka", "Johor Bahru", "Johor"));

            vendorRepositoryAdaptor.update(vendor).orElse(null);
        });
    }

    @Test
    void findAllTestSuccess() {
        Page<Vendor> searchByIdOrName = vendorRepositoryAdaptor.searchByIdOrName("Hakim");
        searchByIdOrName.getContent().forEach(t -> System.out.println("name : " + t.getName()));
    }

    @Test
    void reomveTestSuccess() {
        vendorRepositoryAdaptor.remove("V03");
    }

    @Test
    void reomveTestFail() {
        Assertions.assertThrows(RuntimeException.class,
                () -> vendorRepositoryAdaptor.remove("V03"));
    }
}
