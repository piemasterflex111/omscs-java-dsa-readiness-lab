// TODO Student: Implement this exercise class (Day 7 - Hash Maps)
// This exercise introduces hash maps — a data structure that stores key-value pairs
// and provides O(1) average-case lookup, insertion, and deletion.
// Under the hood, Java's HashMap uses an array of buckets and a hash function
// to map keys to bucket indices. Collisions (two keys hashing to the same bucket)
// are resolved via chaining (linked lists) or tree structures.

/**
 * StudentHashMap — a from-scratch hash map implementation.
 * Demonstrates the core hash map operations: put, get, containsKey,
 * containsValue, remove, size, and isEmpty.
 *
 * This is a simplified educational implementation using chaining for
 * collision resolution. It does NOT handle rehashing on load factor
 * thresholds — that is left as an extension exercise.
 *
 * Time complexity:
 *   - put:      O(1) average, O(n) worst case (all keys collide)
 *   - get:      O(1) average, O(n) worst case (all keys collide)
 *   - contains: O(n) worst case (traverse a chain)
 */
public class HashMapLesson<K, V> {

    /** Default number of buckets. */
    private static final int DEFAULT_CAPACITY = 16;

    /** Array of chains (buckets). Each entry is the head of a linked list. */
    private Entry<K, V>[] buckets;

    /** Current number of key-value pairs stored. */
    private int size;

    /** Current number of buckets. */
    private int capacity;

    /** Load factor threshold (unused for rehashing in this stub). */
    private double loadFactor;

    /**
     * Entry — represents a single key-value pair in a chain.
     *
     * @param <K> the type of keys
     * @param <V> the type of values
     */
    static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;

        public Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    // TODO: Implement constructor with custom capacity.
    //   Allocate the buckets array of the given size.
    //   Initialize size to 0, loadFactor to 0.75.
    @SuppressWarnings("unchecked")
    public HashMapLesson(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("initialCapacity must be positive");
        }
        this.capacity = initialCapacity;
        this.buckets = (Entry<K, V>[]) new Entry<?, ?>[initialCapacity];
        this.size = 0;
        this.loadFactor = 0.75;
    }

    // TODO: Implement no-arg constructor that delegates to
    //   HashMapLesson(DEFAULT_CAPACITY).
    public HashMapLesson() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * put — insert or update a key-value pair.
     *   1. Compute the bucket index using key.hashCode() % capacity.
     *   2. Traverse the chain at that bucket. If the key exists, update value.
     *   3. If the key is new, prepend a new Entry to the chain and increment size.
     *
     * @param key   the key (must not be null — null keys are undefined)
     * @param value the value to associate with the key
     */
    public void put(K key, V value) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * get — retrieve the value associated with the given key.
     *   1. Compute the bucket index.
     *   2. Traverse the chain at that bucket looking for matching key.
     *   3. Return the value if found, null otherwise.
     *
     * @param key the key to look up
     * @return the associated value, or null if the key is absent
     */
    public V get(K key) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * containsKey — check whether the map contains the given key.
     *
     * @param key the key to check
     * @return true if the key exists in this map
     */
    public boolean containsKey(K key) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * containsValue — check whether any entry maps to the given value.
     *   NOTE: This requires a full scan of all buckets — O(n).
     *
     * @param value the value to check
     * @return true if at least one key maps to this value
     */
    public boolean containsValue(V value) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * remove — remove the entry for the given key.
     *   1. Compute bucket index.
     *   2. Traverse the chain (maintaining prev pointer).
     *   3. If found, relink to skip this entry and decrement size.
     *
     * @param key the key to remove
     * @return the value that was associated with the key, or null if not found
     */
    public V remove(K key) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * size — return the number of key-value pairs.
     *
     * @return current number of entries
     */
    public int size() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * isEmpty — return true if the map has no entries.
     *
     * @return true if size is 0
     */
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * clear — remove all entries from the map.
     *   Null out all buckets and reset size.
     */
    public void clear() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * toString — return a string like "{key1=value1, key2=value2}".
     * (This method is already complete. You do not need to change it.)
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (int i = 0; i < capacity; i++) {
            Entry<K, V> current = buckets[i];
            while (current != null) {
                if (!first) sb.append(", ");
                sb.append(current.key).append("=").append(current.value);
                first = false;
                current = current.next;
            }
        }
        sb.append("}");
        return sb.toString();
    }
}