package com.inventory.management.system.inventory_management_system.transfer.domain;

import com.inventory.management.system.inventory_management_system.product.domain.Product;

public class TransferDetail {

    private int id;
    private Transfer transfer;
    private Product product;
    private int quantity;

    public TransferDetail(int id, Transfer transfer, Product product, int quantity) {

        this.setTransfer(transfer);
        this.setProduct(product);
        this.setQuantity(quantity);
    }

    public int getId() {
        return id;
    }

    public Transfer getTransfer() {
        return transfer;
    }

    public void setTransfer(Transfer transfer) {
        if (transfer == null) {
            throw new IllegalArgumentException("transfer attribute in transfer detail cant be null");
        }
        this.transfer = transfer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        if (transfer == null) {
            throw new IllegalArgumentException("product attribute in transfer detail cant be null");
        }
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity attribute in transfer detail cant be less or equal to 0");
        }
        this.quantity = quantity;
    }

}
