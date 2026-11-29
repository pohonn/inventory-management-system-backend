package com.inventory.management.system.inventory_management_system.shared.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Address {

    private String street;
    private String city;
    private String province;

    public Address(String street, String city, String province) {
        if (street == null || street.trim().length() < 3) {
            throw new IllegalArgumentException(
                    "street attribute from Address can't be null/blank or less than 3 characters");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("city attribute from Address can't be null or blank");
        }
        if (province == null || province.isBlank()) {
            throw new IllegalArgumentException("province attribute from Address can't be null or blank");
        }

        this.street = street.trim();
        this.city = city.trim();
        this.province = province.trim();
    }
}
