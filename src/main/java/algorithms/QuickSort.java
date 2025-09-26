package com.university.assignment.algorithms;

import com.university.assignment.metrics.Metrics;
import java.util.concurrent.ThreadLocalRandom;

public class QuickSort {
    public static Metrics sort(int[] array) {
        Metrics metrics = new Metrics();
        long startTime = System.nanoTime();
        quickSort(array, 0, array.length - 1, 0, metrics);
        metrics.setTime(System.nanoTime() - startTime);
        return metrics;
    }

    private static void quickSort(int[] array, int lo, int hi, int depth, Metrics metrics) {
        metrics.updateDepth(depth);
        while (lo < hi) {
            int p = partition(array, lo, hi, metrics);
            if (p - lo < hi - p) {
                quickSort(array, lo, p - 1, depth + 1, metrics);
                lo = p + 1;
            } else {
                quickSort(array, p + 1, hi, depth + 1, metrics);
                hi = p - 1;
            }
        }
    }

    private static int partition(int[] array, int lo, int hi, Metrics metrics) {
        int pivotIndex = ThreadLocalRandom.current().nextInt(lo, hi + 1);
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