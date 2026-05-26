package com.epam.campus.model;

public class Order {
    private String orderId;
    private boolean isCancelled;

    public Order(String orderId, boolean isCancelled) {
        setOrderId(orderId);
        this.isCancelled = isCancelled;
    }

    public String getOrderId() {
        return orderId;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                '}';
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    public void setOrderId(String orderId) {
        if (orderId==null||orderId.trim().isEmpty())
            throw new IllegalArgumentException("The order id cannot be null or empty");
        this.orderId = orderId;
    }
}