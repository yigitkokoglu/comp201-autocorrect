package dictionary;

import ds.HashTable;

/**
 * Common interface of the three lookup methods (linear, binary, hash).
 * The autocorrect engine only uses this interface, so we can switch
 * the lookup method without changing the engine.
 */
public interface Dictionary {

    /** Fills the dictionary from the word-frequency table built from big.txt. */
    void build(HashTable wordFrequencies);

    /** Adds one word with its frequency (or updates it). */
    void insert(String word, int frequency);

    /** Returns the frequency of the word, or 0 if it is not a known word. */
    int getFrequency(String word);

    /** Returns true if the word is a known word. */
    boolean contains(String word);

    /** Name of the method, for the UI and the experiment logs. */
    String getName();
}
