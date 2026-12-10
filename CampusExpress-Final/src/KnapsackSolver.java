// KnapsackSolver.java — Week 12. BRING YOUR OWN: copy your method bodies in.
// 0/1 knapsack: choose packages for one cart without exceeding capacity (kg),
// maximizing total value. Done when: KnapsackSolverTest passes.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnapsackSolver {

    // ---- Provided in the final milestone — do not modify. ----
    // How a Package becomes a knapsack item. If your Week 12 code computed weight or
    // value differently, switch it to call these two methods so the provided tests agree.
    /** Whole kilograms, rounded up: a 2.1 kg package uses 3 kg of capacity. */
    public static int weightOf(Package p) { return (int) Math.ceil(p.weightKg); }
    /** Priority 1 (most urgent) is worth 5; priority 5 or higher is worth 1. */
    public static int valueOf(Package p) { return Math.max(1, 6 - p.priority); }
    // -----------------------------------------------------------

    public static int solveNaive(List<Package> items, int capacity) {
        if (items == null || items.isEmpty() || capacity <= 0) {
            return 0;
        }
        return naiveHelper(items, items.size(), capacity);
    }

    private static int naiveHelper(List<Package> items, int n, int cap) {
        if (n == 0 || cap <= 0) {
            return 0;
        }
        Package item = items.get(n - 1);
        int w = weightOf(item);
        if (w > cap) {
            return naiveHelper(items, n - 1, cap);
        }
        int exclude = naiveHelper(items, n - 1, cap);
        int include = valueOf(item) + naiveHelper(items, n - 1, cap - w);
        return Math.max(exclude, include);
    }

    public static int solveMemo(List<Package> items, int capacity) {
        if (items == null || items.isEmpty() || capacity <= 0) {
            return 0;
        }
        Integer[][] memo = new Integer[items.size() + 1][capacity + 1];
        return memoHelper(items, items.size(), capacity, memo);
    }

    private static int memoHelper(List<Package> items, int n, int cap, Integer[][] memo) {
        if (n == 0 || cap <= 0) {
            return 0;
        }
        if (memo[n][cap] != null) {
            return memo[n][cap];
        }
        Package item = items.get(n - 1);
        int w = weightOf(item);
        int result;
        if (w > cap) {
            result = memoHelper(items, n - 1, cap, memo);
        } else {
            int exclude = memoHelper(items, n - 1, cap, memo);
            int include = valueOf(item) + memoHelper(items, n - 1, cap - w, memo);
            result = Math.max(exclude, include);
        }
        memo[n][cap] = result;
        return result;
    }

    public static class TabulationResult {
        public final int optimalValue;
        public final List<Package> chosen;
        public TabulationResult(int optimalValue, List<Package> chosen) {
            this.optimalValue = optimalValue;
            this.chosen = chosen;
        }
    }

    public static TabulationResult solveTabulation(List<Package> items, int capacity) {
        if (items == null || items.isEmpty() || capacity <= 0) {
            return new TabulationResult(0, new ArrayList<>());
        }

        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            Package item = items.get(i - 1);
            int w = weightOf(item);
            int v = valueOf(item);
            for (int c = 0; c <= capacity; c++) {
                dp[i][c] = dp[i - 1][c];
                if (w <= c) {
                    int candidate = dp[i - 1][c - w] + v;
                    if (candidate > dp[i][c]) {
                        dp[i][c] = candidate;
                    }
                }
            }
        }

        List<Package> chosen = new ArrayList<>();
        int c = capacity;
        for (int i = n; i >= 1; i--) {
            if (dp[i][c] != dp[i - 1][c]) {
                Package item = items.get(i - 1);
                chosen.add(item);
                c -= weightOf(item);
            }
        }
        Collections.reverse(chosen);

        return new TabulationResult(dp[n][capacity], chosen);
    }
}
