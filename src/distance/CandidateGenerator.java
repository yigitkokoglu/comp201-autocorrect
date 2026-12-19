package distance;

import app.Candidate;
import dictionary.Dictionary;
import ds.HashTable;
import ds.Queue;

/* Girilen kelimeye maxDist edit içindeki tüm stringleri kuyrukla seviye seviye üretiyorum
ve sözlükte olanları (bilinen kelimeleri) Candidate olarak döndürüyorum.
Edit'ler: silme, komşu harf yer değiştirme, a-z ile değiştirme, a-z ile ekleme.
Lookup yöntemi (linear, binary, hash) Dictionary interface'inin arkasında, bu sınıf hepsinde aynı.

Karmaşıklık (n = kelime uzunluğu, C = üretilen string sayısı):
bir seviye yaklaşık 54n + 25 string üretir, distance 1'de C ~ 54n, distance 2'de C ~ (54n)^2.
Queue ve Seen işlemleri ortalama O(1), bir string oluşturmak O(n), toplam O(C * n) + C lookup.
*/
public class CandidateGenerator{

    private static final int SEEN_SMALL = 5003;    // maxDist 1 için asal kapasite
    private static final int SEEN_LARGE = 200003;  // maxDist 2 için asal kapasite

    private final Dictionary dictionary;

    private int lastGeneratedCount;  // görülen farklı string sayısı (girilen kelime dahil)
    private int lastLookupCount;     // yapılan lookup sayısı
    private long lastLookupNanos;    // lookup'larda geçen süre

    public CandidateGenerator(Dictionary dictionary){
        this.dictionary = dictionary;
    }

    public Candidate[] generate(String word, int maxDist){
        HashTable seen;
        Queue open = new Queue();
        CandidateBuffer known = new CandidateBuffer();
        Queue.Item item;
        String x;
        int d;
        int frequency;
        long start;

        word = word.toLowerCase();  // her şey küçük harfe çevriliyor (grup kararı)

        if(maxDist <= 1){
            seen = new HashTable(SEEN_SMALL);
        }
        else{
            seen = new HashTable(SEEN_LARGE);
        }

        lastLookupCount = 0;
        lastLookupNanos = 0;

        seen.add(word);
        open.enqueue(word, 0);

        while(!open.isEmpty()){
            item = open.dequeue();
            x = item.getWord();
            d = item.getDistance();

            start = System.nanoTime();
            frequency = dictionary.getFrequency(x);  // tek çağrı yetiyor, frekans 0 ise kelime sözlükte yok
            lastLookupNanos = lastLookupNanos + (System.nanoTime() - start);
            lastLookupCount = lastLookupCount + 1;

            if(frequency > 0){  // bilinen kelime, distance'ı ile birlikte listeye ekliyorum
                known.add(new Candidate(x, d, frequency));
            }

            if(d < maxDist){  
                expand(x, d + 1, seen, open);
            }
        }

        lastGeneratedCount = seen.size();
        return known.toArray();
    }

    private void expand(String x, int newDistance, HashTable seen, Queue open){
        int n = x.length();
        int i;
        char c;

        for(i = 0; i < n; i++){
            visit(x.substring(0, i) + x.substring(i + 1), newDistance, seen, open);
        }

        for(i = 0; i + 1 < n; i++){
            visit(x.substring(0, i) + x.charAt(i + 1) + x.charAt(i) + x.substring(i + 2), newDistance, seen, open);
        }

        for(i = 0; i < n; i++){
            for(c = 'a'; c <= 'z'; c++){
                visit(x.substring(0, i) + c + x.substring(i + 1), newDistance, seen, open);
            }
        }

        for(i = 0; i <= n; i++){
            for(c = 'a'; c <= 'z'; c++){
                visit(x.substring(0, i) + c + x.substring(i), newDistance, seen, open);
            }
        }
    }

    private void visit(String edit, int distance, HashTable seen, Queue open){
        if(seen.add(edit)){  // add true dönerse string yeni, hem Seen'e girdi hem kuyruğa atıyorum
            open.enqueue(edit, distance);
        }
    }

    public int getLastGeneratedCount(){
        return lastGeneratedCount;
    }

    public int getLastLookupCount(){
        return lastLookupCount;
    }

    public long getLastLookupNanos(){
        return lastLookupNanos;
    }

    // ArrayList yasak olduğu için kendi büyüyen dizim. Dışarıya sadece Candidate[] veriyorum. 
    private static class CandidateBuffer{
        private Candidate[] items = new Candidate[16];
        private int size = 0;

        void add(Candidate c){
            Candidate[] bigger;
            int i;

            if(size == items.length){  // dizi doldu, iki katı büyüklükte yenisini açıp kopyalıyorum
                bigger = new Candidate[items.length * 2];
                for(i = 0; i < size; i++){
                    bigger[i] = items[i];
                }
                items = bigger;
            }
            items[size] = c;
            size = size + 1;
        }

        Candidate[] toArray(){
            Candidate[] result = new Candidate[size];
            int i;

            for(i = 0; i < size; i++){
                result[i] = items[i];
            }
            return result;
        }
    }
}
