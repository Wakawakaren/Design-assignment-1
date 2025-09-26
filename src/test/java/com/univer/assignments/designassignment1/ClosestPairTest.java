package com.university.assignment.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClosestPairTest {
    @Test
    void testSimpleCase() {
        int[][] points = {{2, 3}, {12, 30}, {40, 50}, {5, 1}, {12, 10}, {3, 4}};
        // Closest pair is (2,3) and (3,4), distance is sqrt(1^2 + 1^2) = sqrt(2)
        double expected = Math.sqrt(2);
        double actual = ClosestPair.find(points);
        assertEquals(expected, actual, 0.001);
    }
}