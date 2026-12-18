package ranking;

import app.Candidate;
import ds.MinHeap;
import ds.Sorter;
import java.util.Comparator;

/**
 * Picks the best k candidates.
 * Better = smaller distance, then higher frequency, then alphabetical.
 * topK: heap, O(m log k). topKBySorting: merge sort, O(m log m).
 */
public class Ranking {

    /** Best k with a heap, best first. */
    public static Candidate[] topK(Candidate[] candidates, int count, int k) {
        MinHeap<Candidate> heap = new MinHeap<Candidate>(k, new BetterComparator());
        for (int i = 0; i < count; i++) {
            if (candidates[i] != null && candidates[i].getFrequency() > 0) {
                heap.insertTopK(candidates[i]);
            }
        }
        // worst comes out first, so fill from the end
        Candidate[] result = new Candidate[heap.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = heap.removeMin();
        }
        return result;
    }

    /** Same result by sorting everything. */
    public static Candidate[] topKBySorting(Candidate[] candidates, int count, int k) {
        // copy valid candidates
        Candidate[] copy = new Candidate[count];
        int n = 0;
        for (int i = 0; i < count; i++) {
            if (candidates[i] != null && candidates[i].getFrequency() > 0) {
                copy[n] = candidates[i];
                n++;
            }
        }
        // best is at the end after sorting
        Sorter.mergeSort(copy, n, new BetterComparator());

        int resultSize = k;
        if (n < k) {
            resultSize = n;
        }
        Candidate[] result = new Candidate[resultSize];
        for (int i = 0; i < resultSize; i++) {
            result[i] = copy[n - 1 - i];
        }
        return result;
    }

    /** Positive means a is better. */
    private static class BetterComparator implements Comparator<Candidate> {
        public int compare(Candidate a, Candidate b) {
            if (a.getDistance() != b.getDistance()) {
                return b.getDistance() - a.getDistance();     // smaller distance is better
            }
            if (a.getFrequency() != b.getFrequency()) {
                return a.getFrequency() - b.getFrequency();   // higher frequency is better
            }
            return b.getWord().compareTo(a.getWord());        // first alphabetically is better
        }
    }
}
