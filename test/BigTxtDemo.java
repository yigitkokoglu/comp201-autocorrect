import ds.Sorter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import lookup.BinaryLookup;
import lookup.LinearLookup;

/**
 * Test with big.txt. Run: java -cp out BigTxtDemo data
 * Builds its own word list because Dictionary is not ready yet.
 */
public class BigTxtDemo {

    static class StringComparator implements Comparator<String> {
        public int compare(String a, String b) {
            return a.compareTo(b);
        }
    }

    static String[] tokens = new String[1024];
    static int tokenCount = 0;

    public static void main(String[] args) throws IOException {
        String dir = "data";
        if (args.length > 0) {
            dir = args[0];
        }

        // 1) read the words in big.txt and sort them
        readWords(dir + "/big.txt");
        Sorter.mergeSort(tokens, tokenCount, new StringComparator());

        // 2) count the same words
        String[] words = new String[tokenCount];
        int[] freqs = new int[tokenCount];
        int unique = 0;
        for (int i = 0; i < tokenCount; i++) {
            if (unique > 0 && words[unique - 1].equals(tokens[i])) {
                freqs[unique - 1]++;
            } else {
                words[unique] = tokens[i];
                freqs[unique] = 1;
                unique++;
            }
        }
        System.out.println("big.txt: " + tokenCount + " words, " + unique + " different words");

        LinearLookup linear = new LinearLookup(words, freqs, unique);
        BinaryLookup binary = new BinaryLookup(words, freqs, unique);

        // 3) search the test set words with both methods
        tokenCount = 0;
        readWords(dir + "/spell-testset1.txt");
        readWords(dir + "/spell-testset2.txt");

        int different = 0;
        int found = 0;
        long linearTime = 0;
        long binaryTime = 0;
        for (int i = 0; i < tokenCount; i++) {
            long t0 = System.nanoTime();
            int f1 = linear.getFrequency(tokens[i]);
            long t1 = System.nanoTime();
            int f2 = binary.getFrequency(tokens[i]);
            long t2 = System.nanoTime();
            linearTime = linearTime + (t1 - t0);
            binaryTime = binaryTime + (t2 - t1);
            if (f1 != f2) {
                different++;
            }
            if (f1 > 0) {
                found++;
            }
        }
        System.out.println("Searched " + tokenCount + " words, " + found + " are in the dictionary");
        System.out.println("Linear and Binary gave different results: " + different);
        System.out.println("Linear: " + (linearTime / 1000000) + " ms");
        System.out.println("Binary: " + (binaryTime / 1000000) + " ms");
        System.out.println("the = " + binary.getFrequency("the") + ", spelling = " + binary.getFrequency("spelling"));
    }

    /** Lowercase, split on non a-z, add to tokens. */
    static void readWords(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line = reader.readLine();
        while (line != null) {
            line = line.toLowerCase();
            String word = "";
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (c >= 'a' && c <= 'z') {
                    word = word + c;
                } else if (word.length() > 0) {
                    add(word);
                    word = "";
                }
            }
            if (word.length() > 0) {
                add(word);
            }
            line = reader.readLine();
        }
        reader.close();
    }

    /** Doubles the array when full (Chapter 7). */
    static void add(String word) {
        if (tokenCount == tokens.length) {
            String[] bigger = new String[tokens.length * 2];
            for (int i = 0; i < tokens.length; i++) {
                bigger[i] = tokens[i];
            }
            tokens = bigger;
        }
        tokens[tokenCount] = word;
        tokenCount++;
    }
}
