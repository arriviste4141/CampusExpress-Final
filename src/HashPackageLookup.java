// HashPackageLookup.java — Week 4. BRING YOUR OWN: copy your method bodies in.
// Separate chaining shown; open addressing is fine too. Done when: HashPackageLookupTest passes.
public class HashPackageLookup<K, V> implements PackageLookup<K, V> {
    private static class Entry<K, V> {
        K key; V value; Entry<K, V> next;
        Entry(K key, V value) { this.key = key; this.value = value; }
    }

    private Entry<K, V>[] buckets;
    private int size = 0;
    private static final double MAX_LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public HashPackageLookup(int initialCapacity) {
        buckets = new Entry[initialCapacity];
    }

    private int bucketIndex(K key) {
        // TODO: derive a bucket index from key.hashCode(); handle negative hash codes
        // (the test includes a key whose hashCode is Integer.MIN_VALUE — Math.abs won't save you)
        return 0;
    }

    @Override
    public void put(K key, V value) {
        // TODO: insert or update; call resize() if load factor exceeded
    }

    private void resize() {
        // TODO: double the bucket array, rehash every existing entry into it
    }

    @Override public V get(K key) { /* TODO */ return null; }
    @Override public boolean containsKey(K key) { /* TODO */ return false; }
    @Override public V remove(K key) { /* TODO */ return null; }
    @Override public int size() { return size; }
}
