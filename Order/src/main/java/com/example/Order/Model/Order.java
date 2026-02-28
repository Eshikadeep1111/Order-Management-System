package com.example.Order.Model;

public class Order {
    private String orderId;
    private String customer;
    private double amount;
    private OrderType type;
    private OrderStatus status;

    public Order() {}
    public Order(String orderId, String customer,double amount,OrderType type){
        this.orderId = orderId;
        this.customer = customer;
        this.amount= amount;
        this.type =type;
        this.status =OrderStatus.NEW;

    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderType getType() {
        return type;
    }

    public void setType(OrderType type) {
        this.type = type;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
