package com.epam.campus;

import com.epam.campus.model.Order;
import com.epam.campus.service.OrderProcessor;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Entry point for the application
        List<Order> orders = new ArrayList<>();

        orders.add(new Order("ORD-1001", false));
        orders.add(new Order("ORD-1002", true));
        orders.add(new Order("ORD-1003", false));
        orders.add(new Order("ORD-1004", true));
        orders.add(new Order("ORD-1005", false));

        OrderProcessor orderProcessor = new OrderProcessor();
        System.out.println(orderProcessor.processOrders(orders));


    }
}
