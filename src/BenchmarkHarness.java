// BenchmarkHarness.java — PROVIDED in the final milestone, do not modify.
// Fair-timing tools: fixed-seed data, warm-up runs, and median timing.
// Run main() to print the Week 9 sorting table; EfficiencyBenchmark reuses these tools.
import java.util.*;

public class BenchmarkHarness {
    /** Same seed every run, so everyone's data (and results) can be compared. */
    public static final long SEED = 230L;

    private static final String[] BUILDINGS = {
        "Library", "Science Hall", "Student Center", "Dorm A", "Dorm B", "Gym", "Admin", "Arts Center"
    };

    /** n packages with unique random IDs like "PKG0042137", in random order. */
    public static List<Package> randomPackages(int n, long seed) {
        Random rnd = new Random(seed);
        Set<Integer> used = new HashSet<>();
        List<Package> out = new ArrayList<>(n);
        while (out.size() < n) {
            int id = rnd.nextInt(10_000_000);
            if (!used.add(id)) continue;
            out.add(new Package(String.format("PKG%07d", id),
                    BUILDINGS[rnd.nextInt(BUILDINGS.length)],
                    0.5 + rnd.nextInt(195) / 10.0,
                    1 + rnd.nextInt(5)));
        }
        return out;
    }

    /** Sorted by trackingId. */
    public static List<Package> sortedPackages(int n, long seed) {
        List<Package> list = randomPackages(n, seed);
        list.sort(Comparator.comparing(p -> p.trackingId));
        return list;
    }

    public static final Comparator<Package> BY_ID = Comparator.comparing(p -> p.trackingId);

    /** Original Week 9 helper: one timing of one sort. */
    public static long timeSort(Sorter sorter, List<Package> items, Comparator<Package> cmp) {
        long start = System.nanoTime();
        sorter.sort(items, cmp);
        return System.nanoTime() - start;
    }

    /**
     * Median time of `task` in nanoseconds. Warm-up runs let the JIT compiler
     * settle first; the median ignores one-off spikes (garbage collection, etc.).
     */
    public static long medianNanos(Runnable task, int warmups, int runs) {
        for (int i = 0; i < warmups; i++) task.run();
        long[] t = new long[runs];
        for (int i = 0; i < runs; i++) {
            long start = System.nanoTime();
            task.run();
            t[i] = System.nanoTime() - start;
        }
        Arrays.sort(t);
        return t[runs / 2];
    }

    /** Median time to sort a fresh copy of `data` (copying is not timed). */
    public static long medianSortNanos(Sorter sorter, List<Package> data, Comparator<Package> cmp,
                                       int warmups, int runs) {
        for (int i = 0; i < warmups; i++) sorter.sort(new ArrayList<>(data), cmp);
        long[] t = new long[runs];
        for (int i = 0; i < runs; i++) t[i] = timeSort(sorter, new ArrayList<>(data), cmp);
        Arrays.sort(t);
        return t[runs / 2];
    }

    /** Nanoseconds as milliseconds, e.g. "12.345 ms". */
    public static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    public static void main(String[] args) {
        int[] sizes = {1_000, 10_000, 100_000};
        Sorter[] sorters = {new MergeSorter(), new QuickSorter(), new HeapSorter()};
        System.out.printf("%-12s %-10s %8s %14s%n", "Sorter", "Input", "n", "median");
        for (int n : sizes) {
            List<Package> random = randomPackages(n, SEED);
            List<Package> sorted = new ArrayList<>(random);
            sorted.sort(BY_ID);
            List<Package> reversed = new ArrayList<>(sorted);
            Collections.reverse(reversed);
            Map<String, List<Package>> inputs = new LinkedHashMap<>();
            inputs.put("random", random);
            inputs.put("sorted", sorted);
            inputs.put("reversed", reversed);
            for (Sorter s : sorters) {
                for (Map.Entry<String, List<Package>> in : inputs.entrySet()) {
                    long t = medianSortNanos(s, in.getValue(), BY_ID, 2, 5);
                    System.out.printf("%-12s %-10s %8d %14s%n",
                            s.getClass().getSimpleName(), in.getKey(), n, ms(t));
                }
            }
        }
    }
}
