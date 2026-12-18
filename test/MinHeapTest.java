import ds.MinHeap;
import java.util.Comparator;
import java.util.Random;

public class MinHeapTest {

    /** Compares Integers from smallest to largest. */
    static class IntComparator implements Comparator<Integer> {
        public int compare(Integer a, Integer b) {
            return a - b;
        }
    }

    static void run() {
        System.out.println("MinHeapTest");

        // inserted numbers should come out from smallest to largest
        MinHeap<Integer> heap = new MinHeap<Integer>(10, new IntComparator());
        int[] values = {7, 3, 9, 1, 5, 8, 2, 6, 4, 0};
        for (int v : values) {
            heap.insert(v);
        }
        Check.equal(10, heap.size(), "size");
        Check.isTrue(heap.isFull(), "heap should be full");
        Check.equal(0, heap.min(), "min");
        for (int i = 0; i < 10; i++) {
            Check.equal(i, heap.removeMin(), "removeMin order");
        }
        Check.isTrue(heap.isEmpty(), "heap should be empty");
        Check.isTrue(heap.min() == null, "min of empty heap is null");
        Check.isTrue(heap.removeMin() == null, "removeMin of empty heap is null");

        // duplicate numbers
        MinHeap<Integer> dup = new MinHeap<Integer>(5, new IntComparator());
        dup.insert(2);
        dup.insert(2);
        dup.insert(1);
        dup.insert(2);
        dup.insert(1);
        int[] expected = {1, 1, 2, 2, 2};
        for (int e : expected) {
            Check.equal(e, dup.removeMin(), "duplicates");
        }

        // insertTopK: the 3 biggest numbers of 1..100 should stay
        MinHeap<Integer> top = new MinHeap<Integer>(3, new IntComparator());
        for (int i = 1; i <= 100; i++) {
            top.insertTopK(i);
        }
        Check.equal(3, top.size(), "top-k size");
        Check.equal(98, top.removeMin(), "top-k 1");
        Check.equal(99, top.removeMin(), "top-k 2");
        Check.equal(100, top.removeMin(), "top-k 3");

        // full heap: smaller than root stays out
        MinHeap<Integer> small = new MinHeap<Integer>(2, new IntComparator());
        small.insertTopK(10);
        small.insertTopK(20);
        small.insertTopK(5);
        Check.equal(10, small.min(), "smaller than root is ignored");
        small.insertTopK(15);
        Check.equal(15, small.min(), "bigger than root replaces it");

        // 1000 random numbers should come out sorted
        Random random = new Random(42);
        MinHeap<Integer> rand = new MinHeap<Integer>(1000, new IntComparator());
        for (int i = 0; i < 1000; i++) {
            rand.insert(random.nextInt(500));
        }
        int previous = -1;
        boolean sorted = true;
        while (!rand.isEmpty()) {
            int x = rand.removeMin();
            if (x < previous) {
                sorted = false;
            }
            previous = x;
        }
        Check.isTrue(sorted, "1000 random numbers come out sorted");

        // insert into full heap throws
        MinHeap<Integer> one = new MinHeap<Integer>(1, new IntComparator());
        one.insert(1);
        try {
            one.insert(2);
            Check.isTrue(false, "insert into full heap should throw");
        } catch (IllegalStateException e) {
            Check.isTrue(true, "insert into full heap throws");
        }
    }
}
