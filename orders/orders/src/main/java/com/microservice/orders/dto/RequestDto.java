package com.microservice.orders.dto;

import com.microservice.orders.model.OrderType;

public class RequestDto {
    private long id;
    private String product;
    private int quantity;
    private double price;
    private String orderType;
    private long customerId;
    public RequestDto(long id, String product, int quantity, double price, String orderType, long customerId) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.orderType = orderType;
        this.customerId = customerId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }
}
