// SearchUtils.java — Week 10. BRING YOUR OWN: copy your method bodies in.
// `sorted` is ordered by trackingId. Done when: SearchUtilsTest passes.
public class SearchUtils {
    public static int binarySearchRecursive(
            java.util.List<Package> sorted, String targetId, int lo, int hi, RecursionDepthTracker tracker) {
        tracker.enter();
        try {
            // TODO: recursive binary search over [lo, hi]; return index or -1
            return -1;
        } finally {
            tracker.exit();
        }
    }

    public static int binarySearchIterative(java.util.List<Package> sorted, String targetId) {
        // TODO: same result as the recursive version, no recursion
        return -1;
    }
}
