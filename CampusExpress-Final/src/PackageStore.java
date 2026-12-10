// PackageStore.java — provided interface, do not modify
public interface PackageStore<T extends Comparable<T>> {
    void insert(T item);
    boolean contains(T item);
    java.util.List<T> inOrder();
    int size();
}
