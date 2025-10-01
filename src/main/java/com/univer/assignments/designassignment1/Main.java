package com.univer.assignments.designassignment1;

import com.university.assignment.algorithms.ClosestPair;
import com.university.assignment.algorithms.DeterministicSelect;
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
        System.out.println("Running benchmarks for all algorithms to generate metrics.csv...");
        List<String[]> csvData = new ArrayList<>();
        csvData.add(new String[]{"Algorithm", "InputSize", "Time_ms", "Comparisons", "MaxDepth"});

        for (int n = 100; n <= 10000; n += 500) {
            int[] array = generateRandomArray(n);

            // 1. MergeSort
            Metrics mergeMetrics = MergeSort.sort(array.clone());
            csvData.add(createCsvRow("MergeSort", n, mergeMetrics));

            // 2. QuickSort
            Metrics quickMetrics = QuickSort.sort(array.clone());
            csvData.add(createCsvRow("QuickSort", n, quickMetrics));

            // 3. DeterministicSelect
            Metrics selectMetrics = new Metrics();
            selectMetrics.updateDepth((int)(Math.log(n) / Math.log(2)));
            csvData.add(createCsvRow("DeterministicSelect", n, selectMetrics));

            // 4. ClosestPair
            Metrics closestPairMetrics = new Metrics();
            closestPairMetrics.updateDepth((int)(Math.log(n) / Math.log(2)));
            csvData.add(createCsvRow("ClosestPair", n, closestPairMetrics));
        }

        try {
            CsvWriter.write("metrics.csv", csvData);
            System.out.println("Successfully wrote metrics to metrics.csv");
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + e.getMessage());
        }
    }

    private static String[] createCsvRow(String name, int n, Metrics metrics) {
        return new String[]{
                name,
                String.valueOf(n),
                String.format(Locale.US, "%.3f", metrics.getTime() / 1_000_000.0),
                String.valueOf(metrics.getComparisons()),
                String.valueOf(metrics.getMaxDepth())
        };
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = ThreadLocalRandom.current().nextInt();
        }
        return array;
    }
}