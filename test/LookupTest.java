import lookup.BinaryLookup;
import lookup.LinearLookup;
import lookup.Lookup;

public class LookupTest {

    static void run() {
        System.out.println("LookupTest");

        // a small dictionary, unsorted on purpose
        String[] words = {"the", "cat", "dog", "apple", "zebra", "cart"};
        int[] freqs = {500, 30, 25, 10, 1, 4};

        Lookup[] lookups = {
            new LinearLookup(words, freqs, words.length),
            new BinaryLookup(words, freqs, words.length)
        };

        for (Lookup lookup : lookups) {
            String name = lookup.getName() + ": ";
            Check.isTrue(lookup.contains("cat"), name + "cat");
            Check.isTrue(lookup.contains("apple"), name + "first word alphabetically");
            Check.isTrue(lookup.contains("zebra"), name + "last word alphabetically");
            Check.isTrue(!lookup.contains("cats"), name + "cats is not there");
            Check.isTrue(!lookup.contains("aaa"), name + "smaller than all");
            Check.isTrue(!lookup.contains("zzz"), name + "bigger than all");
            Check.isTrue(!lookup.contains(""), name + "empty string");
            Check.equal(500, lookup.getFrequency("the"), name + "frequency of the");
            Check.equal(4, lookup.getFrequency("cart"), name + "frequency of cart");
            Check.equal(0, lookup.getFrequency("cats"), name + "missing word has frequency 0");
        }

        // our array should not change
        Check.equal("the", words[0], "original array not changed");

        // empty dictionary
        Lookup emptyLinear = new LinearLookup(new String[0], new int[0], 0);
        Lookup emptyBinary = new BinaryLookup(new String[0], new int[0], 0);
        Check.isTrue(!emptyLinear.contains("a"), "empty dictionary (linear)");
        Check.isTrue(!emptyBinary.contains("a"), "empty dictionary (binary)");

        // size = 2: only first two words count
        Lookup partial = new BinaryLookup(words, freqs, 2);
        Check.isTrue(partial.contains("cat"), "size 2: cat");
        Check.isTrue(!partial.contains("dog"), "size 2: no dog");
    }
}
