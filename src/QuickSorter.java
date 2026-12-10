import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class QuickSorter implements Sorter {
    @Override
    public void sort(List<Package> items, Comparator<Package> comparator) {
        if (items == null || items.size() <= 1 || comparator == null) {
            return;
        }
        quickSort(items, 0, items.size() - 1, comparator);
    }

    private void quickSort(List<Package> items, int low, int high, Comparator<Package> comparator) {
        while (low < high) {
            int[] bounds = partition3Way(items, low, high, comparator);
            int lt = bounds[0];
            int gt = bounds[1];

            // Recurse on smaller side first to keep stack O(log n)
            if (lt - low < high - gt) {
                quickSort(items, low, lt - 1, comparator);
                low = gt + 1;
            } else {
                quickSort(items, gt + 1, high, comparator);
                high = lt - 1;
            }
        }
    }

    // Dutch National Flag / 3-way partition:
    // [low .. lt-1] < pivot, [lt .. gt] == pivot, [gt+1 .. high] > pivot
    private int[] partition3Way(List<Package> items, int low, int high, Comparator<Package> comparator) {
        int mid = low + (high - low) / 2;
        Collections.swap(items, low, mid);
        Package pivot = items.get(low);

        int lt = low;
        int i = low + 1;
        int gt = high;

        while (i <= gt) {
            int cmp = comparator.compare(items.get(i), pivot);
            if (cmp < 0) {
                Collections.swap(items, lt++, i++);
            } else if (cmp > 0) {
                Collections.swap(items, i, gt--);
            } else {
                i++;
            }
        }
        return new int[]{lt, gt};
    }
}