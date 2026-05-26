package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        List<Double> productPrices = new ArrayList<>();

        productPrices.add(199.99);
        productPrices.add(49.50);
        productPrices.add(999.00);
        productPrices.add(15.75);
        productPrices.add(250.40);
        productPrices.add(49.50);
        productPrices.add(5.99);
        productPrices.add(1200.00);
        System.out.println("Product Prices before being sorted : " + productPrices);
        TreeSet<Double> sortedProductPrices = new TreeSet<>(productPrices);
        System.out.println("Product Prices after being sorted : " + sortedProductPrices);

    }
}
