package dictionary;

import ds.HashTable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Step 1 of autocorrect: read big.txt and count every word in our HashTable.
 *
 * As the handout says, the text is lower-cased and split into words made of
 * letters only (a-z). Everything else (spaces, digits, punctuation, ') ends a word.
 */
public class CorpusReader {

    /** Reads the file and returns a table of (word, frequency). */
    public static HashTable readWordFrequencies(String path) throws IOException {
        HashTable table = new HashTable();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line;
        while ((line = reader.readLine()) != null) {
            addWords(line, table);
        }
        reader.close();
        return table;
    }

    /** Splits one line into words and counts them. */
    private static void addWords(String line, HashTable table) {
        line = line.toLowerCase();
        int start = -1; // start index of the current word, -1 = not inside a word
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            boolean isLetter = c >= 'a' && c <= 'z';
            if (isLetter && start == -1) {
                start = i;                                  // a word begins
            } else if (!isLetter && start != -1) {
                table.increment(line.substring(start, i)); // a word ends
                start = -1;
            }
        }
        if (start != -1) {
            table.increment(line.substring(start));         // word at the end of the line
        }
    }
}
