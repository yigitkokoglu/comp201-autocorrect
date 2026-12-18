/** Runs all the tests. */
public class AllTests {
    public static void main(String[] args) {
        MinHeapTest.run();
        SorterTest.run();
        LookupTest.run();
        RankingTest.run();
        System.out.println();
        System.out.println(Check.passed + " passed, " + Check.failed + " failed");
    }
}
