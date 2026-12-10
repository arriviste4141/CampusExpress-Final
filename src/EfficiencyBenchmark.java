// EfficiencyBenchmark.java — Week 14. YOURS to complete.
// For each operation, time every structure that supports it and print
// (operation, structure, n, measured median, theoretical Big-O).
// Use BenchmarkHarness.medianNanos / medianSortNanos for every measurement — never a single run.
// Done when: main() prints all four sections for all three sizes (see MILESTONE3.md for the full row list).
import java.util.*;

public class EfficiencyBenchmark {
    static final int[] SIZES = {1_000, 10_000, 100_000};
    static final int WARMUPS = 2, RUNS = 5;

    /** Provided: prints one table row. */
    static void row(String operation, String structure, int n, long nanos, String bigO) {
        System.out.printf("%-20s %-28s %8d %14s   %s%n",
                operation, structure, n, BenchmarkHarness.ms(nanos), bigO);
    }

    public static void main(String[] args) {
        System.out.printf("%-20s %-28s %8s %14s   %s%n", "Operation", "Structure", "n", "median", "Big-O (whole operation)");
        for (int n : SIZES) {
            List<Package> data = BenchmarkHarness.randomPackages(n, BenchmarkHarness.SEED);
            insertRows(data);
            lookupRows(data);
            orderedRows(data);
            priorityRows(data);
            System.out.println();
        }
    }

    // ---- Insert all n packages into an empty structure ----
    static void insertRows(List<Package> data) {
        int n = data.size();
        // WORKED EXAMPLE — copy this pattern for every other row.
        // The structure is built INSIDE the lambda, so every timed run starts empty.
        long avl = BenchmarkHarness.medianNanos(() -> {
            AvlPackageStore<Package> s = new AvlPackageStore<>();
            for (Package p : data) s.insert(p);
        }, WARMUPS, RUNS);
        row("insert all", "AvlPackageStore", n, avl, "O(n log n)");

        // TODO: BSTPackageStore, HashPackageLookup (key = trackingId), PriorityPackageQueue
    }

    // ---- Look up every package by trackingId ----
    static void lookupRows(List<Package> data) {
        // TODO: build an AvlPackageStore, a HashPackageLookup and a sorted list ONCE (not timed),
        // then time looking up every package in each:
        //   AvlPackageStore.contains, HashPackageLookup.get, SearchUtils.binarySearchIterative
    }

    // ---- Produce all packages in trackingId order ----
    static void orderedRows(List<Package> data) {
        // TODO: AvlPackageStore.inOrder()  vs.  "hash values + MergeSorter"
        // (a hash table keeps no order, so time sorting a copy with medianSortNanos)
    }

    // ---- Take every package out in priority order ----
    static void priorityRows(List<Package> data) {
        // TODO: PriorityPackageQueue (insert all, then extractMin until empty)
        //   vs.  MergeSorter with a comparator on priority, then trackingId
    }
}
