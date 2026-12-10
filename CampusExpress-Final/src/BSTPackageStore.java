// BSTPackageStore.java — Week 1. BRING YOUR OWN: copy your method bodies in.
// Done when: BSTPackageStoreTest passes.
import java.util.ArrayList;
import java.util.List;

public class BSTPackageStore<T extends Comparable<T>> implements PackageStore<T> {
    private static class Node<T> {
        T data;
        Node<T> left, right;
        Node(T data) { this.data = data; }
    }

    private Node<T> root;
    private int size;

    @Override
    public void insert(T item) {
        // TODO: standard BST insert; ignore (do not throw) duplicate keys
        // Tip: an iterative insert can't overflow the stack when items arrive in sorted order.
    }

    @Override
    public boolean contains(T item) {
        // TODO
        return false;
    }

    @Override
    public List<T> inOrder() {
        // TODO: return items in sorted order
        return new ArrayList<>();
    }

    @Override
    public int size() { return size; }
}
