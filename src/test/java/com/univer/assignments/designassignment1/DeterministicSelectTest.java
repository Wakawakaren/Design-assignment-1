package com.university.assignment.algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DeterministicSelectTest {
    @Test
    void testSelect() {
        for (int i = 0; i < 100; i++) {
            int[] array = generateRandomArray(100);
            int k = ThreadLocalRandom.current().nextInt(0, 100);

            int[] sortedArray = array.clone();
            Arrays.sort(sortedArray);
            int expected = sortedArray[k];

            int actual = DeterministicSelect.find(array, k);
            assertEquals(expected, actual);
        }
    }
    private int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = ThreadLocalRandom.current().nextInt(-1000, 1000);
        }
        return array;
    }
}