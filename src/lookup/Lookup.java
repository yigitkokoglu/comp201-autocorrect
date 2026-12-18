package lookup;

/**
 * Common interface for Linear, Binary and Hash lookup.
 * PROPOSAL: the team needs to agree on it.
 */
public interface Lookup {

    /** Is the word in the dictionary? */
    boolean contains(String word);

    /** Frequency in big.txt, or 0. */
    int getFrequency(String word);

    /** e.g. "Linear" */
    String getName();
}
