import app.Candidate;
import java.util.Random;
import ranking.Ranking;

public class RankingTest {

    static void run() {
        System.out.println("RankingTest");

        Candidate[] candidates = {
            new Candidate("cart", 1, 40),
            new Candidate("cat", 1, 900),
            new Candidate("car", 1, 900),    // same as cat, first alphabetically
            new Candidate("the", 2, 80000),  // very common but distance 2
            new Candidate("cast", 1, 120),
            new Candidate("xyz", 1, 0),      // not in the dictionary
            null
        };
        int n = candidates.length;

        Candidate[] best = Ranking.topK(candidates, n, 3);
        Check.equal(3, best.length, "3 suggestions");
        Check.equal("car", best[0].getWord(), "1st");
        Check.equal("cat", best[1].getWord(), "2nd");
        Check.equal("cast", best[2].getWord(), "3rd");
        Check.isTrue(sameWords(best, Ranking.topKBySorting(candidates, n, 3)), "heap = sorting");

        // if k is big, all valid candidates are returned (5 of them)
        Candidate[] all = Ranking.topK(candidates, n, 10);
        Check.equal(5, all.length, "all valid candidates");
        Check.equal("the", all[4].getWord(), "distance 2 is last");
        Check.isTrue(sameWords(all, Ranking.topKBySorting(candidates, n, 10)), "heap = sorting, k=10");

        // no candidates gives an empty array
        Check.equal(0, Ranking.topK(new Candidate[0], 0, 3).length, "no candidates");

        // both methods should agree on random data
        Random random = new Random(3);
        Candidate[] many = new Candidate[2000];
        for (int i = 0; i < many.length; i++) {
            many[i] = new Candidate("w" + i, 1 + random.nextInt(2), random.nextInt(50));
        }
        int[] ks = {1, 3, 5, 10, 50};
        for (int k : ks) {
            Check.isTrue(sameWords(Ranking.topK(many, 2000, k), Ranking.topKBySorting(many, 2000, k)),
                    "random candidates, k=" + k);
        }
    }

    static boolean sameWords(Candidate[] a, Candidate[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (!a[i].getWord().equals(b[i].getWord())) {
                return false;
            }
        }
        return true;
    }
}
