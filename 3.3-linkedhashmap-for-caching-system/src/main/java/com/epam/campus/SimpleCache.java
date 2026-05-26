package com.epam.campus;

import java.util.LinkedHashMap;
import java.util.Map;

public class SimpleCache<K, V> {

    private LinkedHashMap<K, V> cache;

    public SimpleCache() {

        cache = new LinkedHashMap<>();
    }


    public void put(K key, V value) {
        cache.put(key, value);
    }


    public V get(K key) {
        return cache.get(key);
    }


    public void displayCache() {
        for (Map.Entry<K, V> entry : cache.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}