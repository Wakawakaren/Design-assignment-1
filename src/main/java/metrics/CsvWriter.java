package com.university.assignment.metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class CsvWriter {
    public static void write(String fileName, List<String[]> data) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            data.stream()
                    .map(CsvWriter::convertToCSV)
                    .forEach(pw::println);
        }
    }
    private static String convertToCSV(String[] data) {
        return String.join(",", data);
    }
}