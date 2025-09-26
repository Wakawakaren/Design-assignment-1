package com.university.assignment.metrics;

public class Metrics {
    private long time;
    private long comparisons;
    private int maxDepth;

    public void setTime(long time) { this.time = time; }
    public long getTime() { return time; }
    public long getComparisons() { return comparisons; }
    public int getMaxDepth() { return maxDepth; }

    public void incrementComparisons() { this.comparisons++; }
    public void updateDepth(int depth) {
        if (depth > this.maxDepth) {
            this.maxDepth = depth;
        }
    }

    @Override
    public String toString() {
        return String.format("Time: %.3f ms, Comparisons: %d, MaxDepth: %d", time / 1_000_000.0, comparisons, maxDepth);
    }
}