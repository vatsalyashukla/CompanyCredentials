package com.epam.campus;

import java.util.function.Supplier;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        Supplier<Integer> supplier= ()->(int)(Math.random()*10);
        for (int i = 0; i < 10; i++) {
            System.out.println(supplier.get());
        }
    }
}
