package com.epam.campus;

import java.util.List;

public class ParallelStreamsProcessor {

    /**
     * Processes a list of integers using parallel streams to calculate the sum of all even numbers.
     *
     * @param numbers List of integers to process.
     * @return Sum of all even numbers.
     */
    public int calculateSumOfEvenNumbers(List<Integer> numbers) {
        // Method signature only, no implementation.
        return numbers.parallelStream().filter(n->n%2==0).mapToInt(n->n).sum();
    }
}
