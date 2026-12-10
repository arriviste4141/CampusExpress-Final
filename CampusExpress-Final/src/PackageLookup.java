// PackageLookup.java — provided interface, do not modify
public interface PackageLookup<K, V> {
    void put(K key, V value);
    V get(K key);
    boolean containsKey(K key);
    V remove(K key);
    int size();
}
