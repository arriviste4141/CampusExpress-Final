// SearchUtils.java — Week 10. BRING YOUR OWN: copy your method bodies in.
// `sorted` is ordered by trackingId. Done when: SearchUtilsTest passes.
public class SearchUtils {
    public static int binarySearchRecursive(
            java.util.List<Package> sorted, String targetId, int lo, int hi, RecursionDepthTracker tracker) {
        if (tracker != null) {
            tracker.enter();
        }
        try {
            if (sorted == null || targetId == null || lo > hi || lo < 0 || hi >= sorted.size()) {
                return -1;
            }
            int mid = lo + (hi - lo) / 2;
            String midId = sorted.get(mid).trackingId;
            int cmp = midId.compareTo(targetId);

            if (cmp == 0) {
                return mid;
            } else if (cmp > 0) {
                return binarySearchRecursive(sorted, targetId, lo, mid - 1, tracker);
            } else {
                return binarySearchRecursive(sorted, targetId, mid + 1, hi, tracker);
            }
        } finally {
            if (tracker != null) {
                tracker.exit();
            }
        }
    }

    public static int binarySearchIterative(java.util.List<Package> sorted, String targetId) {
        if (sorted == null || targetId == null || sorted.isEmpty()) {
            return -1;
        }
        int lo = 0;
        int hi = sorted.size() - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            String midId = sorted.get(mid).trackingId;
            int cmp = midId.compareTo(targetId);

            if (cmp == 0) {
                return mid;
            } else if (cmp > 0) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return -1;
    }
}
