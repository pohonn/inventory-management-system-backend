package com.inventory.management.system.inventory_management_system.shared.infrastucture.persistence.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddressJpaEntity {

    private String street;
    private String city;
    private String province;
}
