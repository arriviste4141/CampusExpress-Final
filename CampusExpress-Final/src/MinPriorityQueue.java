// MinPriorityQueue.java — PROVIDED in the final milestone, do not modify.
// A generic array-backed binary min-heap — the same algorithm as your Week 2
// PriorityPackageQueue, generalized with the Week 5 generics pattern.
// Use it as the frontier for Dijkstra's algorithm in CampusGraph.fastestRoute().
import java.util.Arrays;

public class MinPriorityQueue<T extends Comparable<T>> {
    private Object[] heap = new Object[16];
    private int size = 0;

    public void insert(T item) {
        if (size == heap.length) heap = Arrays.copyOf(heap, heap.length * 2);
        heap[size] = item;
        int i = size++;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (at(i).compareTo(at(parent)) >= 0) break;
            swap(i, parent);
            i = parent;
        }
    }

    /** Removes and returns the smallest item, or null if empty. */
    public T extractMin() {
        if (size == 0) return null;
        T min = at(0);
        heap[0] = heap[--size];
        heap[size] = null;
        int i = 0;
        while (true) {
            int l = 2 * i + 1, r = l + 1, best = i;
            if (l < size && at(l).compareTo(at(best)) < 0) best = l;
            if (r < size && at(r).compareTo(at(best)) < 0) best = r;
            if (best == i) break;
            swap(i, best);
            i = best;
        }
        return min;
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    @SuppressWarnings("unchecked")
    private T at(int i) { return (T) heap[i]; }
    private void swap(int i, int j) { Object t = heap[i]; heap[i] = heap[j]; heap[j] = t; }
}
