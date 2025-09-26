package com.university.assignment.algorithms;

import com.university.assignment.metrics.Metrics;

public class DeterministicSelect {
    public static int find(int[] array, int k) {
        return select(array, 0, array.length - 1, k, new Metrics());
    }

    private static int select(int[] array, int lo, int hi, int k, Metrics metrics) {
        while (lo < hi) {
            int pivotIndex = findPivotIndex(array, lo, hi, metrics);
            pivotIndex = partition(array, lo, hi, pivotIndex, metrics);

            if (k == pivotIndex) {
                return array[k];
            } else if (k < pivotIndex) {
                hi = pivotIndex - 1;
            } else {
                lo = pivotIndex + 1;
            }
        }
        return array[lo];
    }

    private static int findPivotIndex(int[] array, int lo, int hi, Metrics metrics) {
        if (hi - lo < 5) {
            return findMedianOfGroup(array, lo, hi, metrics);
        }

        for (int i = lo; i <= hi; i += 5) {
            int subRight = Math.min(i + 4, hi);
            int median5Index = findMedianOfGroup(array, i, subRight, metrics);
            swap(array, median5Index, lo + (i - lo) / 5);
        }

        int numMedians = (hi - lo) / 5 + 1;
        return select(array, lo, lo + numMedians - 1, lo + numMedians / 2, metrics);
    }

    private static int findMedianOfGroup(int[] array, int lo, int hi, Metrics metrics) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= lo && array[j] > key) {
                metrics.incrementComparisons();
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return lo + (hi - lo) / 2;
    }

    private static int partition(int[] array, int lo, int hi, int pivotIndex, Metrics metrics) {
        int pivotValue = array[pivotIndex];
        swap(array, pivotIndex, hi);
        int storeIndex = lo;
        for (int i = lo; i < hi; i++) {
            metrics.incrementComparisons();
            if (array[i] < pivotValue) {
                swap(array, i, storeIndex);
                storeIndex++;
            }
        }
        swap(array, storeIndex, hi);
        return storeIndex;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}