// KnapsackSolverTest.java — PROVIDED, do not modify. Week 12.
// Weight = kg rounded up; value = 6 - priority (see KnapsackSolver.weightOf / valueOf).
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class KnapsackSolverTest {
    // weight/value: A 1/5, B 3/4, C 4/5, D 5/5
    private final List<Package> items = List.of(
            TestData.pkg("A", 1.0, 1),
            TestData.pkg("B", 2.5, 2),
            TestData.pkg("C", 4.0, 1),
            TestData.pkg("D", 5.0, 1));

    @Test
    void knownAnswer_capacity8() {
        // Best is A + B + C = 1 + 3 + 4 = 8 kg, value 5 + 4 + 5 = 14
        assertEquals(14, KnapsackSolver.solveNaive(items, 8));
        assertEquals(14, KnapsackSolver.solveMemo(items, 8));
        KnapsackSolver.TabulationResult r = KnapsackSolver.solveTabulation(items, 8);
        assertEquals(14, r.optimalValue);
        assertEquals(List.of("A", "B", "C"), TestData.ids(r.chosen));
    }

    @Test
    void zeroCapacity_takesNothing() {
        assertEquals(0, KnapsackSolver.solveMemo(items, 0));
        assertTrue(KnapsackSolver.solveTabulation(items, 0).chosen.isEmpty());
    }

    @Test
    void allThreeMethods_agree_onManyCapacities() {
        List<Package> more = BenchmarkHarness.randomPackages(14, 5);
        for (int cap = 0; cap <= 40; cap += 3) {
            int naive = KnapsackSolver.solveNaive(more, cap);
            assertEquals(naive, KnapsackSolver.solveMemo(more, cap), "memo disagrees at capacity " + cap);
            assertEquals(naive, KnapsackSolver.solveTabulation(more, cap).optimalValue,
                    "tabulation disagrees at capacity " + cap);
        }
    }

    @Test
    void chosenItems_fitAndAddUp() {
        List<Package> more = BenchmarkHarness.randomPackages(30, 9);
        KnapsackSolver.TabulationResult r = KnapsackSolver.solveTabulation(more, 50);
        int w = 0, v = 0;
        for (Package p : r.chosen) { w += KnapsackSolver.weightOf(p); v += KnapsackSolver.valueOf(p); }
        assertTrue(w <= 50, "chosen items weigh " + w + " kg");
        assertEquals(r.optimalValue, v);
    }
}
