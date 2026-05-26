package com.epam.campus;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ParallelStreamsProcessor processor = new ParallelStreamsProcessor();
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Example usage
        int sum = processor.calculateSumOfEvenNumbers(numbers);
        System.out.println("Sum of even numbers: " + sum);
    }
}
