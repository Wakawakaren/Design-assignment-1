package com.university.assignment.algorithms;

import com.university.assignment.metrics.Metrics;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ClosestPair {
    private record Point(int x, int y) {
        double distanceTo(Point other) {
            return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
        }
    }

    public static double find(int[][] rawPoints) {
        Point[] points = Arrays.stream(rawPoints)
                .map(p -> new Point(p[0], p[1]))
                .toArray(Point[]::new);

        Arrays.sort(points, Comparator.comparingInt(p -> p.x));
        return findClosest(points, 0, points.length - 1, new Metrics());
    }

    private static double findClosest(Point[] points, int left, int right, Metrics metrics) {
        metrics.updateDepth(metrics.getMaxDepth() + 1);
        if (right - left <= 3) {
            return bruteForce(points, left, right, metrics);
        }

        int mid = left + (right - left) / 2;
        Point midPoint = points[mid];

        double d1 = findClosest(points, left, mid, metrics);
        // ...
        double d2 = findClosest(points, mid + 1, right, metrics);
        double minDistance = Math.min(d1, d2);

        final double capturedMinDistance = minDistance; // Создаем финальную копию
        List<Point> strip = Arrays.stream(points, left, right + 1)
                .filter(p -> Math.abs(p.x - midPoint.x) < capturedMinDistance) // Используем копию здесь
                .sorted(Comparator.comparingInt(p -> p.y))
                .collect(Collectors.toList());

        for (int i = 0; i < strip.size(); i++) {
// ...
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < minDistance; j++) {
                metrics.incrementComparisons();
                minDistance = Math.min(minDistance, strip.get(i).distanceTo(strip.get(j)));
            }
        }
        return minDistance;
    }

    private static double bruteForce(Point[] points, int left, int right, Metrics metrics) {
        double min_dist = Double.POSITIVE_INFINITY;
        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                metrics.incrementComparisons();
                min_dist = Math.min(min_dist, points[i].distanceTo(points[j]));
            }
        }
        return min_dist;
    }
}