package com.inventory.management.system.inventory_management_system.product.domain;

import java.time.LocalDate;
import java.util.List;

import com.inventory.management.system.inventory_management_system.inventory.domain.Inventory;
import com.inventory.management.system.inventory_management_system.transfer.domain.TransferDetail;

public class Product {

    private String code;
    private String name;
    private LocalDate expiredDate;
    private double sellingPrice;
    private double purchasePrice;
    private Category category;
    private List<TransferDetail> transferDetails;
    private List<Inventory> inventories;

    public Product(String code, String name, LocalDate expiredDate, double sellingPrice, double purchasePrice,
            Category category, List<TransferDetail> transferDetails, List<Inventory> inventories) {
        this.setCode(code);
        this.setName(name);
        this.setExpiredDate(expiredDate);
        this.setSellingPrice(sellingPrice);
        this.setPurchasePrice(purchasePrice);
        this.setCategory(category);
        this.setInventories(inventories);
        this.setTransferDetails(transferDetails);
    }

    public String getCode() {
        return code;
    }

    private void setCode(String code) {

        if (code == null || code.trim().isBlank()) {
            throw new IllegalArgumentException("code in product cant be null or blank");
        }

        switch (this.category) {
            case GRAINS -> this.code = "GRNS-" + code;
            case CANNED -> this.code = "CND-" + code;
            case LIQUID -> this.code = "LQD-" + code;
            case SYRUPS -> this.code = "SYPS-" + code;
            case OILS -> this.code = "OLS-" + code;
            case SWASONINGS -> this.code = "SWNGS-" + code;

            default -> throw new IllegalArgumentException("cant generate code product");
        }
        ;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("name in product cant be null or blank");
        }
        this.name = name;
    }

    public LocalDate getExpiredDate() {
        return expiredDate;
    }

    public void setExpiredDate(LocalDate expiredDate) {

        if (expiredDate == null || !expiredDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("expired date must not be blank, or product already expired");
        }
        this.expiredDate = expiredDate;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        if (sellingPrice <= 0) {
            throw new IllegalArgumentException("selling price in product must not less or equal to 0");
        }
        this.sellingPrice = sellingPrice;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        if (sellingPrice <= 0) {
            throw new IllegalArgumentException("purchase price in product must not less or equal to 0");
        }
        this.purchasePrice = purchasePrice;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("category in product must not be null");
        }
        this.category = category;
    }

    public List<TransferDetail> getTransferDetails() {
        return transferDetails;
    }

    public void setTransferDetails(List<TransferDetail> transferDetails) {
        if (transferDetails == null) {
            throw new IllegalArgumentException("transfer detail in product cant be null");
        }
        this.transferDetails = transferDetails;
    }

    public List<Inventory> getInventories() {
        return inventories;
    }

    public void setInventories(List<Inventory> inventories) {
        if (inventories == null) {
            throw new IllegalArgumentException("inventories detail in product cant be null");
        }
        this.inventories = inventories;
    }

}
