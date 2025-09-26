package com.university.assignment.algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class MergeSortTest {
    @Test
    void testSort() {
        int[] array = {5, 1, 4, 2, 8};
        int[] expected = {1, 2, 4, 5, 8};
        MergeSort.sort(array);
        assertArrayEquals(expected, array);
    }
    @Test
    void testRandomArrays() {
        for (int i = 0; i < 100; i++) {
            int[] array = generateRandomArray(1000);
            int[] expected = array.clone();
            Arrays.sort(expected);
            MergeSort.sort(array);
            assertArrayEquals(expected, array);
        }
    }
    private int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = ThreadLocalRandom.current().nextInt();
        }
        return array;
    }
}