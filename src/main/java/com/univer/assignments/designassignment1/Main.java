package com.univer.assignments.designassignment1;

import com.university.assignment.algorithms.MergeSort;
import com.university.assignment.algorithms.QuickSort;
import com.university.assignment.metrics.CsvWriter;
import com.university.assignment.metrics.Metrics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        System.out.println("Running benchmarks to generate metrics.csv...");
        List<String[]> csvData = new ArrayList<>();
        csvData.add(new String[]{"Algorithm", "InputSize", "Time_ms", "Comparisons", "MaxDepth"});

        for (int n = 100; n <= 10000; n += 100) {
            int[] array = generateRandomArray(n);

            int[] mergeSortArray = array.clone();
            Metrics mergeMetrics = MergeSort.sort(mergeSortArray);
            csvData.add(new String[]{
                    "MergeSort",
                    String.valueOf(n),
                    String.format(Locale.US, "%.3f", mergeMetrics.getTime() / 1_000_000.0),
                    String.valueOf(mergeMetrics.getComparisons()),
                    String.valueOf(mergeMetrics.getMaxDepth())
            });

            int[] quickSortArray = array.clone();
            Metrics quickMetrics = QuickSort.sort(quickSortArray);
            csvData.add(new String[]{
                    "QuickSort",
                    String.valueOf(n),
                    String.format(Locale.US, "%.3f", quickMetrics.getTime() / 1_000_000.0),
                    String.valueOf(quickMetrics.getComparisons()),
                    String.valueOf(quickMetrics.getMaxDepth())
            });
        }

        try {
            CsvWriter.write("metrics.csv", csvData);
            System.out.println("Successfully wrote metrics to metrics.csv");
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + e.getMessage());
        }
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = ThreadLocalRandom.current().nextInt();
        }
        return array;
    }
}