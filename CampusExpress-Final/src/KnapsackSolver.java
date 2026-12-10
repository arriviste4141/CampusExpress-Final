// KnapsackSolver.java — Week 12. BRING YOUR OWN: copy your method bodies in.
// 0/1 knapsack: choose packages for one cart without exceeding capacity (kg),
// maximizing total value. Done when: KnapsackSolverTest passes.
import java.util.ArrayList;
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
        // TODO: pure recursive 0/1 knapsack, no memoization — for small-input comparison only
        return 0;
    }

    public static int solveMemo(List<Package> items, int capacity) {
        Integer[][] memo = new Integer[items.size() + 1][capacity + 1];
        // TODO: top-down recursion using memo to avoid recomputation
        return 0;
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
        int[][] dp = new int[items.size() + 1][capacity + 1];
        // TODO: bottom-up fill of dp[][], then walk it backward to reconstruct the chosen items.
        // Return `chosen` in the same order the items appear in `items`.
        return new TabulationResult(0, new ArrayList<>());
    }
}
