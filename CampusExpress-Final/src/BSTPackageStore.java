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
        if (item == null) {
            return;
        }
        if (root == null) {
            root = new Node<>(item);
            size++;
            return;
        }
        Node<T> current = root;
        while (true) {
            int cmp = item.compareTo(current.data);
            if (cmp == 0) {
                return;
            } else if (cmp < 0) {
                if (current.left == null) {
                    current.left = new Node<>(item);
                    size++;
                    return;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node<>(item);
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    @Override
    public boolean contains(T item) {
        if (item == null) {
            return false;
        }
        Node<T> current = root;
        while (current != null) {
            int cmp = item.compareTo(current.data);
            if (cmp == 0) {
                return true;
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    @Override
    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrderHelper(root, result);
        return result;
    }

    private void inOrderHelper(Node<T> node, List<T> result) {
        if (node == null) {
            return;
        }
        inOrderHelper(node.left, result);
        result.add(node.data);
        inOrderHelper(node.right, result);
    }

    @Override
    public int size() {
        return size;
    }
}