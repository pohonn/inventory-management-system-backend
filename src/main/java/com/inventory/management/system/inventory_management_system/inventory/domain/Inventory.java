package com.inventory.management.system.inventory_management_system.inventory.domain;

import com.inventory.management.system.inventory_management_system.product.domain.Product;
import com.inventory.management.system.inventory_management_system.warehouse.domain.Warehouse;

public class Inventory {

    private int id;
    private Product product;
    private Warehouse warehouse;
    private int stock;

    public int getId() {
        return id;
    }

    public Product getProducts() {
        return product;
    }

    public void setProducts(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("products in inventory cant be null");
        }
        this.product = product;
    }

    public Warehouse getWarehouses() {
        return warehouse;
    }

    public void setWarehouses(Warehouse warehouse) {
        if (warehouse == null) {
            throw new IllegalArgumentException("warehouse in inventory cant be null");
        }
        this.warehouse = warehouse;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock <= 0) {
            throw new IllegalArgumentException("stock in inventory cant be 0");
        }
        this.stock = stock;
    }
}
