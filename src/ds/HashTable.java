package ds;

/**
 * Our own hash table (no HashMap, Hashtable, HashSet or ArrayList).
 * Collisions are resolved with separate chaining: every bucket is a linked list.
 *
 * The same class is used for three jobs:
 *   1. counting word frequencies in big.txt  -> increment(word)
 *   2. checking if a candidate is a real word -> get(word) / contains(word)
 *   3. the "Seen" set of candidate generation -> add(word)
 *
 * Hash function (from the handout):
 *   h(w) = (w0*31^(n-1) + w1*31^(n-2) + ... + w(n-1)) mod M
 * computed with Horner's rule: h = (31*h + w_i) mod M.
 * Example: hash("cat") = 98262 when M = 100003.
 *
 * Time complexity (n keys, M buckets, load factor a = n / M):
 *   put / get / contains / increment / add: O(1 + a) on average,
 *   O(n) in the worst case (every key in the same bucket).
 */
public class HashTable {

    /** Default number of buckets: a large prime, as suggested in the handout. */
    public static final int DEFAULT_CAPACITY = 100003;

    /** One element of a chain. */
    private static class Node {
        String key;
        int value;
        Node next;

        Node(String key, int value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    /** A (key, value) pair, used to copy the table into other structures. */
    public static class Entry {
        private final String key;
        private final int value;

        public Entry(String key, int value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() {
            return key;
        }

        public int getValue() {
            return value;
        }
    }

    private Node[] buckets; // bucket i = head of the chain of keys with hash i
    private int capacity;   // M
    private int size;       // number of different keys

    public HashTable() {
        this(DEFAULT_CAPACITY);
    }

    /** @param capacity number of buckets M (a prime number is best) */
    public HashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    /**
     * Horner's rule. We take "mod M" at every step, so h is always smaller
     * than M and 31 * h + char fits in a long without overflow.
     */
    public int hash(String key) {
        long h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = (31 * h + key.charAt(i)) % capacity;
        }
        return (int) h;
    }

    /** Walks the chain of the key's bucket. Returns the node, or null if not found. */
    private Node findNode(String key) {
        Node current = buckets[hash(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    /** Adds a new node at the front of its chain (the key must not be in the table). */
    private void insertNew(String key, int value) {
        int index = hash(key);
        buckets[index] = new Node(key, value, buckets[index]);
        size++;
    }

    /** Inserts the pair, or changes the value if the key already exists. */
    public void put(String key, int value) {
        Node node = findNode(key);
        if (node != null) {
            node.value = value;
        } else {
            insertNew(key, value);
        }
    }

    /** Returns the value of the key, or 0 if the key is not in the table. */
    public int get(String key) {
        Node node = findNode(key);
        if (node == null) {
            return 0;
        }
        return node.value;
    }

    /** Returns true if the key is in the table. */
    public boolean contains(String key) {
        return findNode(key) != null;
    }

    /** Word counting: adds 1 to the key's value, or inserts it with value 1. */
    public void increment(String key) {
        Node node = findNode(key);
        if (node != null) {
            node.value++;
        } else {
            insertNew(key, 1);
        }
    }

    /**
     * Hash-set use ("Seen" set). Adds the key if it is new.
     * Returns true if it was added, false if it was already there (a duplicate).
     * This needs only one search, instead of contains() + put().
     */
    public boolean add(String key) {
        if (findNode(key) != null) {
            return false;
        }
        insertNew(key, 1);
        return true;
    }

    /** Number of different keys. */
    public int size() {
        return size;
    }

    /** Number of buckets M. */
    public int getCapacity() {
        return capacity;
    }

    /** Load factor = n / M (asked in the report). */
    public double getLoadFactor() {
        return (double) size / capacity;
    }

    /** Length of the longest chain (asked in the report). */
    public int getLongestChainLength() {
        int longest = 0;
        for (int i = 0; i < capacity; i++) {
            int length = 0;
            Node current = buckets[i];
            while (current != null) {
                length++;
                current = current.next;
            }
            if (length > longest) {
                longest = length;
            }
        }
        return longest;
    }

    /** Copies all pairs into an array (to build the linear / binary search arrays). */
    public Entry[] getEntries() {
        Entry[] entries = new Entry[size];
        int k = 0;
        for (int i = 0; i < capacity; i++) {
            Node current = buckets[i];
            while (current != null) {
                entries[k] = new Entry(current.key, current.value);
                k++;
                current = current.next;
            }
        }
        return entries;
    }

    /** Removes every key. */
    public void clear() {
        for (int i = 0; i < capacity; i++) {
            buckets[i] = null;
        }
        size = 0;
    }
}
