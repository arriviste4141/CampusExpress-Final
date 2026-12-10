// SorterTest.java — PROVIDED, do not modify. Week 9.
// Every check runs against all three sorters.
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class SorterTest {
    private static final Sorter[] SORTERS = {new MergeSorter(), new QuickSorter(), new HeapSorter()};
    private static final Comparator<Package> BY_ID = Comparator.comparing(p -> p.trackingId);

    private static boolean sortedById(List<Package> list) {
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i - 1).trackingId.compareTo(list.get(i).trackingId) > 0) return false;
        }
        return true;
    }

    @Test
    void randomInput_endsSorted_withNothingLost() {
        for (Sorter s : SORTERS) {
            List<Package> data = BenchmarkHarness.randomPackages(2000, 7);
            Set<String> before = new HashSet<>(TestData.ids(data));
            s.sort(data, BY_ID);
            String name = s.getClass().getSimpleName();
            assertTrue(sortedById(data), name + " did not sort");
            assertEquals(before, new HashSet<>(TestData.ids(data)), name + " lost or duplicated items");
        }
    }

    @Test
    void alreadySortedLargeInput_doesNotOverflowTheStack() {
        for (Sorter s : SORTERS) {
            List<Package> data = BenchmarkHarness.sortedPackages(100_000, 7);
            s.sort(data, BY_ID);   // naive quicksort recursion fails here
            assertTrue(sortedById(data), s.getClass().getSimpleName() + " did not sort");
        }
    }

    @Test
    void reversedInput() {
        for (Sorter s : SORTERS) {
            List<Package> data = BenchmarkHarness.sortedPackages(3000, 3);
            Collections.reverse(data);
            s.sort(data, BY_ID);
            assertTrue(sortedById(data), s.getClass().getSimpleName() + " did not sort");
        }
    }

    @Test
    void emptyAndSingleElement() {
        for (Sorter s : SORTERS) {
            List<Package> empty = new ArrayList<>();
            s.sort(empty, BY_ID);
            assertTrue(empty.isEmpty());
            List<Package> one = new ArrayList<>(List.of(TestData.pkg("X", 1)));
            s.sort(one, BY_ID);
            assertEquals("X", one.get(0).trackingId);
        }
    }

    @Test
    void mergeSort_isStable() {
        // Sort by priority only; equal priorities must keep their original order.
        List<Package> data = new ArrayList<>(List.of(
                TestData.pkg("first", 2), TestData.pkg("x", 1),
                TestData.pkg("second", 2), TestData.pkg("y", 1), TestData.pkg("third", 2)));
        new MergeSorter().sort(data, Comparator.comparingInt(p -> p.priority));
        assertEquals(List.of("x", "y", "first", "second", "third"), TestData.ids(data));
    }
}
