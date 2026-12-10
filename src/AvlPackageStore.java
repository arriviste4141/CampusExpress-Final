// AvlPackageStore.java — Week 2. BRING YOUR OWN: copy your method bodies in.
// Done when: AvlPackageStoreTest passes.
import java.util.ArrayList;
import java.util.List;

public class AvlPackageStore<T extends Comparable<T>> implements PackageStore<T> {
    private static class Node<T> {
        T data;
        Node<T> left, right;
        int height = 1;
        Node(T data) { this.data = data; }
    }
    private Node<T> root;
    private int size;

    private int height(Node<T> n) { return n == null ? 0 : n.height; }
    private int balanceFactor(Node<T> n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node<T> rotateRight(Node<T> y) {
        // TODO: standard right rotation; update heights
        return y;
    }
    private Node<T> rotateLeft(Node<T> x) {
        // TODO: standard left rotation; update heights
        return x;
    }

    @Override
    public void insert(T item) {
        root = insert(root, item);
    }
    private Node<T> insert(Node<T> node, T item) {
        // TODO: BST insert (ignore duplicates, count new items in size),
        // then rebalance using rotateLeft/rotateRight based on balanceFactor
        return node;
    }

    // Provided — do not modify. The tests call this.
    public boolean isBalanced() { return isBalanced(root); }
    private boolean isBalanced(Node<T> n) {
        if (n == null) return true;
        int bf = balanceFactor(n);
        return Math.abs(bf) <= 1 && isBalanced(n.left) && isBalanced(n.right);
    }

    @Override public boolean contains(T item) { /* TODO */ return false; }
    @Override public List<T> inOrder() { /* TODO */ return new ArrayList<>(); }
    @Override public int size() { return size; }
}
