package lookup;

/**
 * Linear search lookup, O(n) per search.
 */
public class LinearLookup implements Lookup {

    private String[] words;
    private int[] frequencies;
    private int size;

    public LinearLookup(String[] words, int[] frequencies, int size) {
        this.words = words;
        this.frequencies = frequencies;
        this.size = size;
    }

    public boolean contains(String word) {
        return indexOf(word) != -1;
    }

    public int getFrequency(String word) {
        int index = indexOf(word);
        if (index == -1) {
            return 0;
        }
        return frequencies[index];
    }

    public String getName() {
        return "Linear";
    }

    /** Index of word, or -1. */
    private int indexOf(String word) {
        for (int i = 0; i < size; i++) {
            if (words[i].equals(word)) {
                return i;
            }
        }
        return -1;
    }
}
