package com.douglasva.entities;

public class OrderItem {

    private Product product;
    private Integer quantity;

    public OrderItem(Integer quantity, Product product) {
        this.quantity = quantity;
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Product getProduct() {
        return product;
    }

    public Double subTotal() {
        return product.getPrice() * quantity;
    }

}
