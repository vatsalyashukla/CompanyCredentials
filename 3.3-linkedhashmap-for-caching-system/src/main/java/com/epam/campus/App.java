package com.epam.campus;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        SimpleCache<String, Integer> productCache = new SimpleCache<>();

        productCache.put("Laptop", 75000);
        productCache.put("Mobile", 25000);
        productCache.put("Tablet", 30000);
        productCache.put("Monitor", 15000);

        System.out.println("Initial Cache:");
        productCache.displayCache();

        System.out.println("\nAccessing Mobile price:");
        System.out.println("Mobile -> " + productCache.get("Mobile"));

        System.out.println("\nCache After Access (Order remains same):");
        productCache.displayCache();
    }
}
