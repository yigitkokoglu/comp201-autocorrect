package lookup;

import dictionary.Dictionary;
import ds.HashTable;

/**
 * Method 3: dictionary lookup with our own hash table.
 *
 * Complexity (V = vocabulary size, M = buckets, a = V / M):
 *   build:  V insertions -> O(V) on average
 *   lookup: O(1 + a) on average, so checking C candidates costs O(C).
 *   (Linear search needs O(C * V), binary search O(C * log V).)
 */
public class HashLookup implements Dictionary {

    private HashTable table;

    public HashLookup() {
        table = new HashTable();
    }

    /** @param capacity number of buckets M (to test the effect of M in the report) */
    public HashLookup(int capacity) {
        table = new HashTable(capacity);
    }

    @Override
    public void build(HashTable wordFrequencies) {
        table.clear();
        HashTable.Entry[] entries = wordFrequencies.getEntries();
        for (int i = 0; i < entries.length; i++) {
            table.put(entries[i].getKey(), entries[i].getValue());
        }
    }

    @Override
    public void insert(String word, int frequency) {
        table.put(word, frequency);
    }

    @Override
    public int getFrequency(String word) {
        return table.get(word);
    }

    @Override
    public boolean contains(String word) {
        return table.contains(word);
    }

    @Override
    public String getName() {
        return "Hash-Based Lookup";
    }

    public int size() {
        return table.size();
    }

    public int getCapacity() {
        return table.getCapacity();
    }

    public double getLoadFactor() {
        return table.getLoadFactor();
    }

    public int getLongestChainLength() {
        return table.getLongestChainLength();
    }
}
