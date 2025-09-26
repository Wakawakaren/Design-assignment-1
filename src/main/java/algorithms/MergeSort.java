package com.university.assignment.algorithms;

import com.university.assignment.metrics.Metrics;

public class MergeSort {
    private static final int INSERTION_SORT_CUTOFF = 7;

    public static Metrics sort(int[] array) {
        Metrics metrics = new Metrics();
        int[] aux = array.clone();
        long startTime = System.nanoTime();
        mergeSort(aux, array, 0, array.length - 1, 0, metrics);
        metrics.setTime(System.nanoTime() - startTime);
        return metrics;
    }

    private static void mergeSort(int[] src, int[] dest, int lo, int hi, int depth, Metrics metrics) {
        metrics.updateDepth(depth);
        if (hi <= lo + INSERTION_SORT_CUTOFF) {
            insertionSort(dest, lo, hi, metrics);
            return;
        }
        int mid = lo + (hi - lo) / 2;
        mergeSort(dest, src, lo, mid, depth + 1, metrics);
        mergeSort(dest, src, mid + 1, hi, depth + 1, metrics);
        if (src[mid] <= src[mid + 1]) {
            System.arraycopy(src, lo, dest, lo, hi - lo + 1);
            return;
        }
        merge(src, dest, lo, mid, hi, metrics);
    }

    private static void merge(int[] src, int[] dest, int lo, int mid, int hi, Metrics metrics) {
        int i = lo;
        int j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            metrics.incrementComparisons();
            if (i > mid)               dest[k] = src[j++];
            else if (j > hi)           dest[k] = src[i++];
            else if (src[j] < src[i])  dest[k] = src[j++];
            else                       dest[k] = src[i++];
        }
    }

    private static void insertionSort(int[] a, int lo, int hi, Metrics metrics) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo && a[j] > key) {
                metrics.incrementComparisons();
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }
}