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

    private void updateHeight(Node<T> n) {
        if (n != null) {
            n.height = 1 + Math.max(height(n.left), height(n.right));
        }
    }

    private Node<T> rotateRight(Node<T> y) {
        Node<T> x = y.left;
        Node<T> t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private Node<T> rotateLeft(Node<T> x) {
        Node<T> y = x.right;
        Node<T> t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    @Override
    public void insert(T item) {
        if (item == null) return;
        root = insert(root, item);
    }

    private Node<T> insert(Node<T> node, T item) {
        if (node == null) {
            size++;
            return new Node<>(item);
        }

        int cmp = item.compareTo(node.data);
        if (cmp < 0) {
            node.left = insert(node.left, item);
        } else if (cmp > 0) {
            node.right = insert(node.right, item);
        } else {
            return node;
        }

        updateHeight(node);
        int bf = balanceFactor(node);

        // Left-heavy
        if (bf > 1) {
            if (item.compareTo(node.left.data) > 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }

        // Right-heavy
        if (bf < -1) {
            if (item.compareTo(node.right.data) < 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }

        return node;
    }

    // Provided — do not modify. The tests call this.
    public boolean isBalanced() { return isBalanced(root); }
    private boolean isBalanced(Node<T> n) {
        if (n == null) return true;
        int bf = balanceFactor(n);
        return Math.abs(bf) <= 1 && isBalanced(n.left) && isBalanced(n.right);
    }

    @Override
    public boolean contains(T item) {
        if (item == null) return false;
        Node<T> curr = root;
        while (curr != null) {
            int cmp = item.compareTo(curr.data);
            if (cmp < 0) {
                curr = curr.left;
            } else if (cmp > 0) {
                curr = curr.right;
            } else {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(Node<T> node, List<T> out) {
        if (node == null) return;
        inOrder(node.left, out);
        out.add(node.data);
        inOrder(node.right, out);
    }

    @Override
    public int size() { return size; }
}
