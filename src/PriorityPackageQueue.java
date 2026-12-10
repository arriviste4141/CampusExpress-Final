import java.util.Arrays;

// PriorityPackageQueue.java — Week 2. BRING YOUR OWN: copy your method bodies in.
// Min-heap on priority (1 = most urgent). Done when: PriorityPackageQueueTest passes.
public class PriorityPackageQueue {
    private Package[] heap = new Package[16];
    private int size = 0;

    public void insert(Package p) {
        if (p == null) {
            return;
        }
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
        heap[size] = p;
        siftUp(size);
        size++;
    }

    public Package extractMin() {
        if (size == 0) {
            return null;
        }
        Package min = heap[0];
        size--;
        if (size > 0) {
            heap[0] = heap[size];
            heap[size] = null;
            siftDown(0);
        } else {
            heap[0] = null;
        }
        return min;
    }

    public boolean isEmpty() { return size == 0; }

    // Provided in the final milestone — do not modify.
    public int size() { return size; }

    private void siftUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (heap[idx].priority < heap[parent].priority) {
                swap(idx, parent);
                idx = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int idx) {
        while (true) {
            int left = 2 * idx + 1;
            int right = 2 * idx + 2;
            int smallest = idx;

            if (left < size && heap[left].priority < heap[smallest].priority) {
                smallest = left;
            }
            if (right < size && heap[right].priority < heap[smallest].priority) {
                smallest = right;
            }
            if (smallest != idx) {
                swap(idx, smallest);
                idx = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        Package temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}
