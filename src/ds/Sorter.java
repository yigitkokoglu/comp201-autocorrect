package ds;

import java.util.Comparator;

/**
 * Merge sort, O(n log n): split in two, sort each half, merge.
 * Stable (equal elements keep their order).
 */
public class Sorter {

    /** Sorts the first n elements. */
    public static <E> void mergeSort(E[] data, int n, Comparator<E> comp) {
        if (n > 1) {
            mergeSort(data, 0, n - 1, comp);
        }
    }

    /** Sorts data[low] .. data[high]. */
    private static <E> void mergeSort(E[] data, int low, int high, Comparator<E> comp) {
        if (low >= high) {
            return;              // 0 or 1 element
        }
        int mid = (low + high) / 2;
        mergeSort(data, low, mid, comp);
        mergeSort(data, mid + 1, high, comp);
        merge(data, low, mid, high, comp);
    }

    /** Merges low..mid and mid+1..high. */
    @SuppressWarnings("unchecked")
    private static <E> void merge(E[] data, int low, int mid, int high, Comparator<E> comp) {
        E[] temp = (E[]) new Object[high - low + 1];
        int i = low;
        int j = mid + 1;
        int k = 0;

        // take the smaller one
        while (i <= mid && j <= high) {
            if (comp.compare(data[i], data[j]) <= 0) {
                temp[k] = data[i];
                i++;
            } else {
                temp[k] = data[j];
                j++;
            }
            k++;
        }
        // copy what is left
        while (i <= mid) {
            temp[k] = data[i];
            i++;
            k++;
        }
        while (j <= high) {
            temp[k] = data[j];
            j++;
            k++;
        }
        // copy back
        for (k = 0; k < temp.length; k++) {
            data[low + k] = temp[k];
        }
    }
}
