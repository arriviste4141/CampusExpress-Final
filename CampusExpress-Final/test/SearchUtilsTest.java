// SearchUtilsTest.java — PROVIDED, do not modify. Week 10.
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SearchUtilsTest {
    private final List<Package> sorted = BenchmarkHarness.sortedPackages(1024, 11);

    @Test
    void recursiveAndIterative_findEveryItem() {
        for (int i = 0; i < sorted.size(); i++) {
            String id = sorted.get(i).trackingId;
            assertEquals(i, SearchUtils.binarySearchIterative(sorted, id));
            assertEquals(i, SearchUtils.binarySearchRecursive(sorted, id, 0, sorted.size() - 1,
                    new RecursionDepthTracker()));
        }
    }

    @Test
    void missingItem_returnsMinusOne() {
        assertEquals(-1, SearchUtils.binarySearchIterative(sorted, "ZZZ"));
        assertEquals(-1, SearchUtils.binarySearchRecursive(sorted, "AAA", 0, sorted.size() - 1,
                new RecursionDepthTracker()));
    }

    @Test
    void emptyList_returnsMinusOne() {
        assertEquals(-1, SearchUtils.binarySearchIterative(List.of(), "PKG1"));
        assertEquals(-1, SearchUtils.binarySearchRecursive(List.of(), "PKG1", 0, -1, new RecursionDepthTracker()));
    }

    @Test
    void recursionDepth_isLogarithmic() {
        RecursionDepthTracker t = new RecursionDepthTracker();
        SearchUtils.binarySearchRecursive(sorted, "not-there", 0, sorted.size() - 1, t);
        // 1024 items: log2(1024) = 10, plus one call for the empty range
        assertTrue(t.getMaxDepth() <= 12, "depth was " + t.getMaxDepth() + ", expected about 11");
    }
}
