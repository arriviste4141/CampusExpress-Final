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
        int cap = Math.max(1, initialCapacity);
        buckets = new Entry[cap];
    }

    private int bucketIndex(K key) {
        if (key == null) {
            return 0;
        }
        return (key.hashCode() & 0x7fffffff) % buckets.length;
    }

    @Override
    public void put(K key, V value) {
        if (key == null) {
            return;
        }
        if ((double) (size + 1) / buckets.length > MAX_LOAD_FACTOR) {
            resize();
        }
        int idx = bucketIndex(key);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (key.equals(curr.key)) {
                curr.value = value;
                return;
            }
            curr = curr.next;
        }
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = buckets[idx];
        buckets[idx] = newEntry;
        size++;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K, V>[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];
        size = 0;
        for (Entry<K, V> head : oldBuckets) {
            Entry<K, V> curr = head;
            while (curr != null) {
                put(curr.key, curr.value);
                curr = curr.next;
            }
        }
    }

    @Override
    public V get(K key) {
        if (key == null) {
            return null;
        }
        int idx = bucketIndex(key);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (key.equals(curr.key)) {
                return curr.value;
            }
            curr = curr.next;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    @Override
    public V remove(K key) {
        if (key == null) {
            return null;
        }
        int idx = bucketIndex(key);
        Entry<K, V> curr = buckets[idx];
        Entry<K, V> prev = null;
        while (curr != null) {
            if (key.equals(curr.key)) {
                if (prev == null) {
                    buckets[idx] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                size--;
                return curr.value;
            }
            prev = curr;
            curr = curr.next;
        }
        return null;
    }

    @Override
    public int size() {
        return size;
    }
}