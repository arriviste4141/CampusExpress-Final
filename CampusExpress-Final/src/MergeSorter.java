// MergeSorter.java — Week 9. BRING YOUR OWN: copy your method body in.
// Must be stable. Done when: SorterTest passes.
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MergeSorter implements Sorter {
    @Override
    public void sort(List<Package> items, Comparator<Package> comparator) {
        if (items == null || items.size() <= 1 || comparator == null) {
            return;
        }
        List<Package> sorted = mergeSort(items, comparator);
        items.clear();
        items.addAll(sorted);
    }

    private List<Package> mergeSort(List<Package> list, Comparator<Package> comparator) {
        if (list.size() <= 1) {
            return list;
        }
        int mid = list.size() / 2;
        List<Package> left = mergeSort(list.subList(0, mid), comparator);
        List<Package> right = mergeSort(list.subList(mid, list.size()), comparator);
        return merge(left, right, comparator);
    }

    private List<Package> merge(List<Package> left, List<Package> right, Comparator<Package> comparator) {
        List<Package> merged = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            // '<=' preserves relative order of equal items (stability)
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }

        while (i < left.size()) {
            merged.add(left.get(i++));
        }
        while (j < right.size()) {
            merged.add(right.get(j++));
        }

        return merged;
    }
}