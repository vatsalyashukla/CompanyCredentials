package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args)throws EmptyListException {

        List<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(25);
        numbers.add(7);
        numbers.add(42);
        numbers.add(17);
        numbers.add(25);
        numbers.add(3);
        numbers.add(99);
        numbers.add(56);
        numbers.add(8);

        Predicate<Integer> greaterThanTenOrNot = n -> n > 10;
        Predicate<Integer> divisibleByThreeOrNot = n -> n % 3 == 0;


        if (numbers == null || numbers.isEmpty()) {
            throw new EmptyListException("The list of numbers is empty");
        } else {
            List<Integer> filteredNumbers = numbers.stream().filter(n -> greaterThanTenOrNot.and(divisibleByThreeOrNot).test(n)).toList();
            System.out.println(filteredNumbers);
        }
    }
}
