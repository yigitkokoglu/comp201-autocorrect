import dictionary.CorpusReader;
import dictionary.Dictionary;
import ds.HashTable;
import lookup.HashLookup;

/**
 * Small tests for HashTable, CorpusReader and HashLookup.
 * Run with the path of big.txt as argument to also test the real corpus,
 * e.g. program arguments: big.txt
 */
public class Main {

    public static void main(String[] args) throws Exception {
        testHash();
        testBasicOperations();
        testCollisions();
        testSeenSet();
        testHashLookup();
        if (args.length > 0) {
            testBigTxt(args[0]);
        }
        System.out.println("ALL TESTS PASSED");
    }

    static void testHash() {
        HashTable table = new HashTable();
        // handout example: (99*31^2 + 97*31 + 116) mod 100003 = 98262
        check(table.hash("cat") == 98262, "hash(cat) = 98262");
        check(table.hash("") == 0, "hash of empty string is 0");
        int h = table.hash("pneumonoultramicroscopicsilicovolcanoconiosis");
        check(h >= 0 && h < 100003, "long word hash is inside [0, M)");
        System.out.println("[OK] hash function, hash(cat) = " + table.hash("cat"));
    }

    static void testBasicOperations() {
        HashTable table = new HashTable();
        table.increment("the");
        table.increment("the");
        table.increment("cat");
        table.put("dog", 5);
        table.put("dog", 8); // update, size does not change
        check(table.size() == 3, "size is 3");
        check(table.get("the") == 2, "the = 2");
        check(table.get("cat") == 1, "cat = 1");
        check(table.get("dog") == 8, "dog = 8");
        check(table.get("unknown") == 0, "unknown word gives 0");
        check(table.contains("cat") && !table.contains("unknown"), "contains");
        System.out.println("[OK] put / get / contains / increment / size");
    }

    static void testCollisions() {
        // M = 5: 'a'=97, 'f'=102, 'k'=107 all give 2 -> one chain of length 3
        HashTable table = new HashTable(5);
        table.put("a", 10);
        table.put("f", 20);
        table.put("k", 30);
        table.put("b", 40); // 98 mod 5 = 3, another bucket
        check(table.hash("a") == 2 && table.hash("f") == 2 && table.hash("k") == 2, "same bucket");
        check(table.get("a") == 10 && table.get("f") == 20 && table.get("k") == 30, "values in a chain");
        table.increment("f");
        check(table.get("f") == 21, "increment inside a chain");
        check(table.getLongestChainLength() == 3, "longest chain = 3");
        check(table.getLoadFactor() == 4.0 / 5.0, "load factor = 0.8");
        System.out.println("[OK] collisions, load factor = " + table.getLoadFactor()
                + ", longest chain = " + table.getLongestChainLength());
    }

    static void testSeenSet() {
        HashTable seen = new HashTable(101);
        String[] candidates = {"thew", "the", "thew", "teh", "the"};
        int unique = 0;
        for (int i = 0; i < candidates.length; i++) {
            if (seen.add(candidates[i])) {
                unique++;
            }
        }
        check(unique == 3 && seen.size() == 3, "seen set skips duplicates");
        System.out.println("[OK] seen set");
    }

    static void testHashLookup() {
        HashTable freqs = new HashTable();
        freqs.put("apple", 120);
        freqs.put("banana", 45);
        Dictionary dict = new HashLookup(); // used through the common interface
        dict.build(freqs);
        dict.insert("date", 9);
        check(dict.getFrequency("apple") == 120, "apple = 120");
        check(dict.getFrequency("date") == 9, "date = 9");
        check(dict.getFrequency("missing") == 0, "missing = 0");
        check(dict.contains("banana") && !dict.contains("missing"), "contains");
        check(dict.getName().equals("Hash-Based Lookup"), "name");
        System.out.println("[OK] HashLookup");
    }

    static void testBigTxt(String path) throws Exception {
        long start = System.nanoTime();
        HashTable freqs = CorpusReader.readWordFrequencies(path);
        long readTime = System.nanoTime() - start;

        HashLookup lookup = new HashLookup();
        start = System.nanoTime();
        lookup.build(freqs);
        long buildTime = System.nanoTime() - start;

        check(lookup.contains("spelling") && !lookup.contains("speling"), "spelling known, speling unknown");
        System.out.println("[OK] big.txt");
        System.out.println("  distinct words : " + lookup.size());
        System.out.println("  freq(the)      : " + lookup.getFrequency("the"));
        System.out.println("  M              : " + lookup.getCapacity());
        System.out.println("  load factor    : " + lookup.getLoadFactor());
        System.out.println("  longest chain  : " + lookup.getLongestChainLength());
        System.out.println("  read big.txt   : " + readTime / 1000000 + " ms");
        System.out.println("  build lookup   : " + buildTime / 1000000 + " ms");
    }

    static void check(boolean ok, String message) {
        if (!ok) {
            throw new AssertionError("Test failed: " + message);
        }
    }
}
