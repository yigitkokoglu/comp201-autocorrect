import app.Candidate;
import distance.CandidateGenerator;
import ds.Queue;
import lookup.HashLookup;

/* Queue ve CandidateGenerator için kendi kontrollerim. Her kontrol PASS veya FAIL yazdırıyor. */
public class GeneratorCheck{

    static int fails = 0;

    static void check(String name, boolean ok, String info){
        if(ok){
            System.out.println("PASS " + name + "  " + info);
        }
        else{
            System.out.println("FAIL " + name + "  " + info);
            fails = fails + 1;
        }
    }

    static boolean hasWord(Candidate[] list, String word, int distance){
        int i;

        for(i = 0; i < list.length; i++){
            if(list[i].getWord().equals(word) && list[i].getDistance() == distance){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args){
        Queue q = new Queue();
        HashLookup dict = new HashLookup();
        String[] words = {"something", "soothing", "somethings", "cat", "cart", "act", "at", "bat", "spelling", "a", "i"};
        CandidateGenerator g = new CandidateGenerator(dict);
        Candidate[] r;
        Candidate[] d1;
        Candidate[] d2;
        boolean threw = false;
        boolean sub = true;
        int i;
        long t;

        // Queue
        check("queue starts empty", q.isEmpty(), "");
        q.enqueue("a", 0);
        q.enqueue("b", 1);
        q.enqueue("c", 2);
        check("queue is FIFO", q.dequeue().getWord().equals("a") && q.size() == 2, "");
        q.dequeue();
        q.dequeue();
        check("queue empties", q.isEmpty(), "");
        q.enqueue("z", 5);
        check("queue works after being empty", q.dequeue().getDistance() == 5, "");
        try{
            q.dequeue();
        }
        catch(IllegalStateException e){
            threw = true;
        }
        check("dequeue on empty queue throws", threw, "");

        for(i = 0; i < words.length; i++){
            dict.insert(words[i], 10 + i);
        }

        r = g.generate("somthing", 1);
        check("somthing d1 distinct strings = 442", g.getLastGeneratedCount() == 442, "seen=" + g.getLastGeneratedCount());
        check("somthing d1 finds something and soothing", r.length == 2 && hasWord(r, "something", 1) && hasWord(r, "soothing", 1), r.length + " candidates");
        g.generate("somthing", 2);
        check("somthing d2 distinct strings = 90902", g.getLastGeneratedCount() == 90902, "seen=" + g.getLastGeneratedCount());

        g.generate("something", 2);
        check("something d2 distinct strings = 114324", g.getLastGeneratedCount() == 114324, "seen=" + g.getLastGeneratedCount());

        r = g.generate("cat", 1);
        check("cat d1 distinct strings = 182", g.getLastGeneratedCount() == 182, "seen=" + g.getLastGeneratedCount());
        check("cat d1 distances are right", hasWord(r, "cat", 0) && hasWord(r, "cart", 1) && hasWord(r, "act", 1) && hasWord(r, "at", 1) && hasWord(r, "bat", 1), r.length + " candidates");

        // büyük harfle girilen kelime küçüğe çevrilmeli
        r = g.generate("Cat", 1);
        check("upper-case input is lowered", hasWord(r, "cat", 0), "");

        // kenar durumlar
        r = g.generate("a", 2);
        check("1-letter word works", r.length > 0, r.length + " candidates");
        r = g.generate("", 1);
        check("empty word works", r.length == 2, r.length + " candidates");
        r = g.generate("zzzzqq", 1);
        check("no known word gives empty array", r.length == 0, "");

        // distance 2 sonucu, distance 1 sonucunu içermeli (aynı kelime, aynı distance)
        d1 = g.generate("spellng", 1);
        d2 = g.generate("spellng", 2);
        for(i = 0; i < d1.length; i++){
            if(!hasWord(d2, d1[i].getWord(), d1[i].getDistance())){
                sub = false;
            }
        }
        check("d2 result contains d1 result", sub, d1.length + " <= " + d2.length);

        // süre
        t = System.nanoTime();
        g.generate("something", 2);
        System.out.println("something d2: total ms=" + (System.nanoTime() - t) / 1e6 + ", lookup ms=" + g.getLastLookupNanos() / 1e6 + ", lookups=" + g.getLastLookupCount());

        if(fails == 0){
            System.out.println("ALL OK");
        }
        else{
            System.out.println(fails + " FAILED");
        }
    }
}
