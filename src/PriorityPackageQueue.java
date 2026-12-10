// PriorityPackageQueue.java — Week 2. BRING YOUR OWN: copy your method bodies in.
// Min-heap on priority (1 = most urgent). Done when: PriorityPackageQueueTest passes.
public class PriorityPackageQueue {
    private Package[] heap = new Package[16];
    private int size = 0;

    public void insert(Package p) {
        // TODO: grow array if needed, place at end, sift up
    }

    public Package extractMin() {
        // TODO: remove root (lowest priority number = highest priority), sift down, return it.
        // Return null when the queue is empty.
        return null;
    }

    public boolean isEmpty() { return size == 0; }

    // Provided in the final milestone — do not modify.
    public int size() { return size; }
}
