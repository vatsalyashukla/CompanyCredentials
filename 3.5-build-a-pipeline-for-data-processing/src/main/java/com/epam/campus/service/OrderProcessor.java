package com.epam.campus.service;

import com.epam.campus.model.Order;
import java.util.List;

public class OrderProcessor {
    public List<String> processOrders(List<Order> orders) {
        // Method to process orders using Streams
        return orders.stream().filter(o->!o.isCancelled()).map(Order::getOrderId).sorted().toList();
    }
}