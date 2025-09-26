package com.university.assignment.algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QuickSortTest {
    @Test
    void testSort() {
        int[] array = {5, 1, 4, 2, 8};
        int[] expected = {1, 2, 4, 5, 8};
        QuickSort.sort(array);
        assertArrayEquals(expected, array);
    }
    @Test
    void testDepthIsBounded() {
        int n = 10000;
        int[] array = generateRandomArray(n);
        var metrics = QuickSort.sort(array);
        int expectedMaxDepth = (int) (2 * Math.floor(Math.log(n) / Math.log(2))) + 5; // Theoretical max + buffer
        assertTrue(metrics.getMaxDepth() < expectedMaxDepth);
    }
    private int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = ThreadLocalRandom.current().nextInt();
        }
        return array;
    }
}