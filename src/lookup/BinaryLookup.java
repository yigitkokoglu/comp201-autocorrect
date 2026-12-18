package lookup;

import ds.Sorter;
import java.util.Comparator;

/**
 * Binary search lookup (Chapter 5). Words are sorted once,
 * then each search is O(log n).
 */
public class BinaryLookup implements Lookup {

    private WordEntry[] entries;
    private int size;

    public BinaryLookup(String[] words, int[] frequencies, int size) {
        this.size = size;
        entries = new WordEntry[size];
        for (int i = 0; i < size; i++) {
            entries[i] = new WordEntry(words[i], frequencies[i]);
        }
        Sorter.mergeSort(entries, size, new WordComparator());
    }

    public boolean contains(String word) {
        return binarySearch(word, 0, size - 1) != -1;
    }

    public int getFrequency(String word) {
        int index = binarySearch(word, 0, size - 1);
        if (index == -1) {
            return 0;
        }
        return entries[index].frequency;
    }

    public String getName() {
        return "Binary";
    }

    /** Index of target, or -1. */
    private int binarySearch(String target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = (low + high) / 2;
        int cmp = target.compareTo(entries[mid].word);
        if (cmp == 0) {
            return mid;
        } else if (cmp < 0) {
            return binarySearch(target, low, mid - 1);
        } else {
            return binarySearch(target, mid + 1, high);
        }
    }

    private static class WordEntry {
        String word;
        int frequency;

        WordEntry(String word, int frequency) {
            this.word = word;
            this.frequency = frequency;
        }
    }

    private static class WordComparator implements Comparator<WordEntry> {
        public int compare(WordEntry a, WordEntry b) {
            return a.word.compareTo(b.word);
        }
    }
}
