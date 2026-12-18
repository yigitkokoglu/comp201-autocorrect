package ds;

import java.util.Comparator;

/**
 * Array-based min-heap (Chapter 9). Used for top-k: capacity is k,
 * the root is the worst of the best k.
 * left = 2j+1, right = 2j+2, parent = (j-1)/2
 */
public class MinHeap<E> {

    private E[] heap;            // elements are in heap[0] .. heap[size-1]
    private int size = 0;        // number of elements in the heap
    private Comparator<E> comp;

    @SuppressWarnings("unchecked")
    public MinHeap(int capacity, Comparator<E> comp) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        heap = (E[]) new Object[capacity];
        this.comp = comp;
    }

    // utility methods
    private int parent(int j) { return (j - 1) / 2; }
    private int left(int j) { return 2 * j + 1; }
    private int right(int j) { return 2 * j + 2; }
    private boolean hasLeft(int j) { return left(j) < size; }
    private boolean hasRight(int j) { return right(j) < size; }

    private void swap(int i, int j) {
        E temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    public boolean isFull() { return size == heap.length; }

    /** Smallest element, or null if empty. */
    public E min() {
        if (isEmpty()) {
            return null;
        }
        return heap[0];
    }

    /** Add at the end, then upheap. */
    public void insert(E e) {
        if (isFull()) {
            throw new IllegalStateException("Heap is full");
        }
        heap[size] = e;
        size++;
        upheap(size - 1);
    }

    /** Remove and return the root, or null if empty. */
    public E removeMin() {
        if (isEmpty()) {
            return null;
        }
        E answer = heap[0];
        swap(0, size - 1);       // move the smallest to the end
        heap[size - 1] = null;   // and remove it
        size--;
        downheap(0);             // fix the new root
        return answer;
    }

    /** Top-k insert: if full, replace the root only if e is bigger. */
    public void insertTopK(E e) {
        if (!isFull()) {
            insert(e);
        } else if (comp.compare(e, heap[0]) > 0) {
            heap[0] = e;
            downheap(0);
        }
    }

    private void upheap(int j) {
        while (j > 0) {
            int p = parent(j);
            if (comp.compare(heap[j], heap[p]) >= 0) {
                break;           // heap property is restored
            }
            swap(j, p);
            j = p;
        }
    }

    private void downheap(int j) {
        while (hasLeft(j)) {
            int leftIndex = left(j);
            int smallChildIndex = leftIndex;
            if (hasRight(j)) {
                int rightIndex = right(j);
                if (comp.compare(heap[leftIndex], heap[rightIndex]) > 0) {
                    smallChildIndex = rightIndex;   // right child is smaller
                }
            }
            if (comp.compare(heap[smallChildIndex], heap[j]) >= 0) {
                break;           // heap property is restored
            }
            swap(j, smallChildIndex);
            j = smallChildIndex;
        }
    }
}
