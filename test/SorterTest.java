import ds.Sorter;
import java.util.Comparator;
import java.util.Random;

public class SorterTest {

    static class IntComparator implements Comparator<Integer> {
        public int compare(Integer a, Integer b) {
            return a - b;
        }
    }

    static class StringComparator implements Comparator<String> {
        public int compare(String a, String b) {
            return a.compareTo(b);
        }
    }

    /** By length, to test stability. */
    static class LengthComparator implements Comparator<String> {
        public int compare(String a, String b) {
            return a.length() - b.length();
        }
    }

    static void run() {
        System.out.println("SorterTest");

        String[] words = {"pear", "apple", "fig", "banana", "cherry", "apple"};
        Sorter.mergeSort(words, words.length, new StringComparator());
        String[] expected = {"apple", "apple", "banana", "cherry", "fig", "pear"};
        for (int i = 0; i < words.length; i++) {
            Check.equal(expected[i], words[i], "strings");
        }

        // empty and one-element arrays should not cause an error
        String[] empty = {};
        Sorter.mergeSort(empty, 0, new StringComparator());
        String[] one = {"x"};
        Sorter.mergeSort(one, 1, new StringComparator());
        Check.equal("x", one[0], "one element");

        // array in reverse order
        Integer[] desc = new Integer[100];
        for (int i = 0; i < 100; i++) {
            desc[i] = 99 - i;
        }
        Sorter.mergeSort(desc, 100, new IntComparator());
        Check.isTrue(isSorted(desc, 100), "reversed array");

        // 5000 random numbers
        Random random = new Random(7);
        Integer[] big = new Integer[5000];
        for (int i = 0; i < big.length; i++) {
            big[i] = random.nextInt(1000);
        }
        Sorter.mergeSort(big, big.length, new IntComparator());
        Check.isTrue(isSorted(big, big.length), "5000 random numbers");

        // only the first 3 elements should be sorted
        Integer[] part = {5, 4, 3, 2, 1, 0};
        Sorter.mergeSort(part, 3, new IntComparator());
        int[] expectedPart = {3, 4, 5, 2, 1, 0};
        for (int i = 0; i < part.length; i++) {
            Check.equal(expectedPart[i], part[i], "only first n sorted");
        }

        // same length keeps original order
        String[] byLength = {"bb", "a", "cc", "d", "ee", "f"};
        Sorter.mergeSort(byLength, byLength.length, new LengthComparator());
        String[] expectedStable = {"a", "d", "f", "bb", "cc", "ee"};
        for (int i = 0; i < byLength.length; i++) {
            Check.equal(expectedStable[i], byLength[i], "stable");
        }
    }

    static boolean isSorted(Integer[] a, int n) {
        for (int i = 1; i < n; i++) {
            if (a[i - 1] > a[i]) {
                return false;
            }
        }
        return true;
    }
}
