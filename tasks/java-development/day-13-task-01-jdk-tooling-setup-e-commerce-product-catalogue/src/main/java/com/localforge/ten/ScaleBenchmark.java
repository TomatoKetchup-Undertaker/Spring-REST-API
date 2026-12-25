package com.localforge.ten;

import java.util.*;

/** Measures a deterministic local workload at the configured row count. */
public final class ScaleBenchmark {
    private ScaleBenchmark() {}
    public static double run(int rows) {
        if (rows < 1 || rows > 1_000_000) throw new IllegalArgumentException("rows must be from 1 to 1000000");
        long started = System.nanoTime();
        List<String> names = new ArrayList<>(rows);
        Map<Integer, Integer> counts = new HashMap<>();
        Set<Integer> groups = new HashSet<>();
        for (int index = 0; index < rows; index++) {
            names.add("record-" + (rows - index));
            int group = index % 32;
            counts.merge(group, 1, Integer::sum);
            groups.add(group);
        }
        names.sort(String.CASE_INSENSITIVE_ORDER);
        if (names.size() != rows || counts.values().stream().mapToInt(Integer::intValue).sum() != rows || groups.isEmpty())
            throw new IllegalStateException("Benchmark integrity check failed");
        return (System.nanoTime() - started) / 1_000_000_000.0;
    }
    public static void main(String[] args) {
        int rows = args.length > 0 ? Integer.parseInt(args[0]) : TaskSettings.targetRecords();
        double elapsed = run(rows);
        System.out.println("{\"rows\":" + rows + ",\"elapsed_seconds\":" + String.format(Locale.ROOT, "%.3f", elapsed) + "}");
    }
}
