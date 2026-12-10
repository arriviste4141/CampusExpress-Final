import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HeapSorter implements Sorter {
    @Override
    public void sort(List<Package> items, Comparator<Package> comparator) {
        if (items == null || items.size() <= 1 || comparator == null) {
            return;
        }
        int n = items.size();

        // Build max-heap (largest element per comparator at index 0)
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(items, i, n, comparator);
        }

        // Extract max one by one to the back so result is ascending
        for (int end = n - 1; end > 0; end--) {
            Collections.swap(items, 0, end);
            siftDown(items, 0, end, comparator);
        }
    }

    private void siftDown(List<Package> items, int root, int heapSize, Comparator<Package> comparator) {
        while (true) {
            int left = 2 * root + 1;
            int right = left + 1;
            int largest = root;

            if (left < heapSize && comparator.compare(items.get(left), items.get(largest)) > 0) {
                largest = left;
            }
            if (right < heapSize && comparator.compare(items.get(right), items.get(largest)) > 0) {
                largest = right;
            }
            if (largest == root) {
                break;
            }
            Collections.swap(items, root, largest);
            root = largest;
        }
    }
}
