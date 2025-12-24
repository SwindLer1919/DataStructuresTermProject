package structures;

// My custom Hash Table implementation using Chaining (Array of Linked Lists).
// I use this for instant lookups of Patients and Doctors by ID (O(1) average time).
public class MyHashMap<K, V> {

    // A simple container for Key-Value pairs
    private class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Entry<K, V>[] table;
    private int capacity;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.capacity = 100; // Default size (can be resized but keeping it simple)
        this.table = new Entry[capacity];
        this.size = 0;
    }

    // Inserts or updates a value for the given key
    public void put(K key, V value) {
        int index = getBucketIndex(key);
        Entry<K, V> head = table[index];

        // Check if key already exists, if so update it
        while (head != null) {
            if (head.key.equals(key)) {
                head.value = value;
                return;
            }
            head = head.next;
        }

        // If not found, insert at the beginning of the chain (Collision handling)
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
        size++;
    }

    // Retrieves the value for the given key
    public V get(K key) {
        int index = getBucketIndex(key);
        Entry<K, V> head = table[index];

        while (head != null) {
            if (head.key.equals(key)) {
                return head.value;
            }
            head = head.next;
        }
        return null; // Not found
    }

    // Checks if the key exists
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    // Simple hash function to find the index
    private int getBucketIndex(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public int size() {
        return size;
    }
}